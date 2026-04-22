package com.example.portal.user.service;

import com.example.portal.security.JwtService;
import com.example.portal.user.User;
import com.example.portal.user.UserRole;
import com.example.portal.user.RefreshToken;
import com.example.portal.user.EmailVerificationToken;
import com.example.portal.user.PasswordResetToken;
import com.example.portal.user.dto.AuthDtos.*;
import com.example.portal.user.repository.EmailVerificationTokenRepository;
import com.example.portal.user.repository.PasswordResetTokenRepository;
import com.example.portal.user.repository.RefreshTokenRepository;
import com.example.portal.user.repository.UserRepository;
import com.example.portal.mail.MailService;
import com.example.portal.exception.BadRequestException;
import io.micrometer.core.instrument.MeterRegistry;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import com.example.portal.config.AppProperties;

import java.time.Instant;
import org.springframework.context.i18n.LocaleContextHolder;
import java.util.Locale;
import org.slf4j.MDC;

@Service
@RequiredArgsConstructor
@Slf4j
public class AuthService {
    private final UserRepository users;
    private final RefreshTokenRepository refreshTokens;
    private final EmailVerificationTokenRepository emailTokens;
    private final PasswordResetTokenRepository resetTokens;
    private final JwtService jwt;
    private final MailService mail;
    private final MeterRegistry meterRegistry;
    private final AppProperties appProps;
    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    public AuthResponse register(RegisterRequest req) {
        // Check if email already exists
        if (users.findByEmail(req.email()).isPresent()) {
            throw new BadRequestException("user.email.already_exists");
        }
        
        User user = User.builder()
                .name(req.name())
                .email(req.email())
                .password(encoder.encode(req.password()))
                .role(UserRole.USER)
                .locale("en")
                .timezone("UTC")
                .build();
        
        try {
            users.save(user);
        } catch (org.springframework.dao.DataIntegrityViolationException e) {
            // Handle race condition where email was inserted between check and save
            if (e.getMessage().contains("email")) {
                throw new BadRequestException("user.email.already_exists");
            }
            throw e;
        }
        
        // Send email verification automatically after registration
        try {
            requestEmailVerification(user.getEmail());
        } catch (Exception e) {
            log.warn("Failed to send verification email for user: {}", maskEmail(user.getEmail()));
        }
        
        return tokenResponseAndRotate(user, null);
    }

    public AuthResponse login(LoginRequest req) {
        // basic timing & counters; success/failure instrumentation
        long start = System.nanoTime();
        // rate limit by IP/email composite key (email-only risks enumeration, IP adds coarse control)
        // NOTE: Request-scoped IP not directly available here; could be passed in from controller layer if needed.
        // Rate limiting temporarily disabled
        
        try {
            String masked = maskEmail(req.email());
            log.info("auth.login.attempt email={} correlationId={}", masked, org.slf4j.MDC.get("correlationId"));
            User user = users.findByEmail(req.email()).orElseThrow(() -> new BadRequestException("invalid_credentials"));
            if(user.isLocked()) {
                meterRegistry.counter("auth.login.locked").increment();
                log.warn("auth.login.locked userId={} email={} correlationId={}", user.getId(), maskEmail(user.getEmail()), org.slf4j.MDC.get("correlationId"));
                throw new BadRequestException("user_locked");
            }
            if (!encoder.matches(req.password(), user.getPassword())) throw new BadRequestException("invalid_credentials");
            
            // Check if email is verified - required for security
            if (!user.isEmailVerified()) {
                log.warn("auth.login.email_not_verified userId={} email={} correlationId={}", user.getId(), maskEmail(user.getEmail()), org.slf4j.MDC.get("correlationId"));
                throw new BadRequestException("email_not_verified");
            }
            
            // Set request locale context from user preference for downstream message resolution in same thread
            try {
                if(user.getLocale()!=null){
                    LocaleContextHolder.setLocale(Locale.forLanguageTag(user.getLocale()));
                }
            } catch(Exception ignored) {}
            meterRegistry.counter("auth.login.success").increment();
            MDC.put("userId", user.getId());
            log.info("auth.login.success userId={} email={} role={} emailVerified={} correlationId={}", user.getId(), maskEmail(user.getEmail()), user.getRole(), user.isEmailVerified(), org.slf4j.MDC.get("correlationId"));
            return tokenResponseAndRotate(user, null);
        } catch (BadRequestException e){
            if("invalid_credentials".equals(e.getMessage())){
                meterRegistry.counter("auth.login.failure").increment();
                    String maskedAttempt = maskEmail(req.email());
                    log.warn("auth.login.failure email={} reason=invalid_credentials correlationId={}", maskedAttempt, org.slf4j.MDC.get("correlationId"));
            } else if("user_locked".equals(e.getMessage())) {
                // already logged above; count as failure for generic stats if desired
                meterRegistry.counter("auth.login.failure").increment();
            }
            throw e;
        } finally {
            meterRegistry.timer("auth.login.timer").record(System.nanoTime()-start, java.util.concurrent.TimeUnit.NANOSECONDS);
        }
    }
    private AuthResponse tokenResponseAndRotate(User user, RefreshToken oldToken) {
        if(oldToken!=null){ oldToken.setRevoked(true); refreshTokens.save(oldToken); }
        var now = java.time.Instant.now();
        refreshTokens.deleteByExpiresAtBefore(now);
        long refreshTtlSeconds = 60L*60*24*7; // 7 days default
        RefreshToken rt = RefreshToken.builder()
                .user(user)
                .expiresAt(now.plusSeconds(refreshTtlSeconds))
                .revoked(false)
                .build();
        refreshTokens.save(rt);
        String token = jwt.generate(user.getId(), java.util.Map.of("role", user.getRole().name()));
    UserDto dto = new UserDto(user.getId(), user.getName(), user.getEmail(), user.getRole().name(), user.getLocale(), user.getTimezone(), user.getAvatarUrl(), user.isEmailVerified(), user.getMembershipType() != null ? user.getMembershipType().name() : "NONE");
        return new AuthResponse(dto, token, rt.getId());
    }

    public AuthResponse refresh(RefreshRequest request){
        // Rate limiting temporarily disabled
        
        RefreshToken rt = refreshTokens.findByIdAndRevokedFalse(request.refreshToken()).orElseThrow(() -> new BadRequestException("refresh_token_invalid"));
        if(rt.getExpiresAt().isBefore(java.time.Instant.now())) throw new BadRequestException("refresh_token_expired");
        User user = users.findById(rt.getUser().getId()).orElseThrow();
        return tokenResponseAndRotate(user, rt);
    }

    public void logout(LogoutRequest req){
    refreshTokens.findByIdAndRevokedFalse(req.refreshToken()).ifPresent(rt -> { rt.setRevoked(true); refreshTokens.save(rt); });
    }

    // EMAIL VERIFICATION
    public RequestEmailVerificationResponse requestEmailVerification(String email){
        log.info(">>> AuthService.requestEmailVerification STARTED for email={}", maskEmail(email));
        
        try {
            var userOpt = users.findByEmail(email);
            
            // For security reasons, always return true regardless of whether user exists
            // This prevents email enumeration attacks
            if(userOpt.isEmpty()) {
                log.info(">>> User NOT FOUND for email={} - returning success for security", maskEmail(email));
                log.info("auth.email.verification.request.unknown_email email={} correlationId={}", maskEmail(email), org.slf4j.MDC.get("correlationId"));
                return new RequestEmailVerificationResponse(true);
            }
            
            var user = userOpt.get();
            log.info(">>> User FOUND: userId={} email={} emailVerified={}", user.getId(), maskEmail(user.getEmail()), user.isEmailVerified());
            
            if(user.isEmailVerified()) {
                log.info(">>> Email ALREADY VERIFIED for userId={} - returning success", user.getId());
                log.info("auth.email.verification.request.already_verified userId={} email={} correlationId={}", user.getId(), maskEmail(user.getEmail()), org.slf4j.MDC.get("correlationId"));
                return new RequestEmailVerificationResponse(true);
            }
            
            log.info(">>> Deleting expired tokens...");
            emailTokens.deleteByExpiresAtBefore(Instant.now());
            
            log.info(">>> Creating new verification token for userId={}", user.getId());
            var tokenValue = java.util.UUID.randomUUID().toString();
            EmailVerificationToken token = EmailVerificationToken.builder()
                    .user(user)
                    .token(tokenValue)
                    .expiresAt(Instant.now().plusSeconds(60L*60*24))
                    .used(false)
                    .build();
            emailTokens.save(token);
            log.info(">>> Token SAVED: tokenId={} expiresAt={}", token.getId(), token.getExpiresAt());
            
            // Create verification link using configured frontend URL
            String verificationLink = appProps.getFrontend().getUrl() + "/auth/verify/" + tokenValue;
            String emailSubject = "Verify Your Email - Global PMO Institute";
            log.info(">>> Verification link created: {}", verificationLink);
            
            // Extract first name from user's full name for more personal email
            String firstName = extractFirstName(user.getName());
            log.info(">>> Extracted firstName={} from fullName={}", firstName, user.getName());
            
            // Create professional HTML email template
            log.info(">>> Creating HTML email template...");
            String htmlBody = createEmailVerificationTemplate(firstName, verificationLink);
            log.info(">>> HTML template created, length={} chars", htmlBody.length());
            
            log.info(">>> Calling MailService.sendHtml to={} subject={}", maskEmail(user.getEmail()), emailSubject);
            mail.sendHtml(user.getEmail(), emailSubject, htmlBody);
            log.info(">>> MailService.sendHtml call COMPLETED (async - check mail service logs for actual sending)");
            
            log.info("auth.email.verification.request userId={} email={} correlationId={}", user.getId(), maskEmail(user.getEmail()), org.slf4j.MDC.get("correlationId"));
            log.info(">>> AuthService.requestEmailVerification FINISHED SUCCESSFULLY for userId={}", user.getId());
            return new RequestEmailVerificationResponse(true);
            
        } catch (Exception e) {
            log.error(">>> AuthService.requestEmailVerification EXCEPTION CAUGHT: email={} errorType={} errorMessage={}", 
                maskEmail(email), e.getClass().getSimpleName(), e.getMessage());
            log.error(">>> Full stack trace:", e);
            throw e;
        }
    }

    public VerifyEmailResponse verifyEmail(String tokenValue){
        var token = emailTokens.findByTokenAndUsedFalse(tokenValue).orElseThrow(() -> new BadRequestException("verification_token.invalid"));
        if(token.getExpiresAt().isBefore(Instant.now())) throw new BadRequestException("verification_token.expired");
        User user = users.findById(token.getUser().getId()).orElseThrow();
        user.setEmailVerified(true); users.save(user);
        token.setUsed(true); emailTokens.save(token);
        return new VerifyEmailResponse(true);
    }

    // PASSWORD RESET
    public ForgotPasswordResponse forgotPassword(String email){
        // Rate limiting temporarily disabled
        
        var user = users.findByEmail(email).orElseThrow(() -> new BadRequestException("invalid_credentials"));
        resetTokens.deleteByExpiresAtBefore(Instant.now());
        var tokenValue = java.util.UUID.randomUUID().toString();
        PasswordResetToken token = PasswordResetToken.builder()
                .user(user)
                .token(tokenValue)
                .expiresAt(Instant.now().plusSeconds(60L*60))
                .used(false)
                .build();
        resetTokens.save(token);
    
    // Send HTML email with reset link using configured frontend URL
    String resetLink = appProps.getFrontend().getUrl() + "/auth/reset-password?token=" + tokenValue;
    String htmlContent = createPasswordResetTemplate(user.getEmail(), resetLink);
    mail.sendHtml(user.getEmail(), "Reset Your Password - Global PMO Institute", htmlContent);
    
    log.info("auth.password.forgot.request userId={} email={} correlationId={}", user.getId(), maskEmail(user.getEmail()), org.slf4j.MDC.get("correlationId"));
    return new ForgotPasswordResponse(true);
    }

    public ResetPasswordResponse resetPassword(String tokenValue, String newPassword){
        var token = resetTokens.findByTokenAndUsedFalse(tokenValue).orElseThrow(() -> new BadRequestException("reset_token.invalid"));
        if(token.getExpiresAt().isBefore(Instant.now())) throw new BadRequestException("reset_token.expired");
        User user = users.findById(token.getUser().getId()).orElseThrow();
    user.setPassword(encoder.encode(newPassword)); users.save(user);
        token.setUsed(true); resetTokens.save(token);
    log.info("auth.password.reset.success userId={} email={} correlationId={}", user.getId(), maskEmail(user.getEmail()), org.slf4j.MDC.get("correlationId"));
    return new ResetPasswordResponse(true);
    }

    private String createEmailVerificationTemplate(String name, String verificationLink) {
        return String.format("""
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Verify Your Email - Global PMO Institute</title>
</head>
<body style="margin: 0; padding: 20px; font-family: -apple-system, BlinkMacSystemFont, 'Segoe UI', Roboto, sans-serif; background-color: #f5f5f5; color: #333;">
    <table width="100%%" cellpadding="0" cellspacing="0" style="max-width: 600px; margin: 0 auto; background-color: #ffffff; border-radius: 8px; overflow: hidden; box-shadow: 0 2px 4px rgba(0,0,0,0.1);">
        <!-- Header -->
        <tr>
            <td style="background-color: #667eea; padding: 30px; text-align: center;">
                <h1 style="color: #ffffff; margin: 0; font-size: 24px; font-weight: 600;">Global PMO Institute</h1>
                <p style="color: rgba(255,255,255,0.9); margin: 8px 0 0 0; font-size: 14px;">Project Management Certification Platform</p>
            </td>
        </tr>
        
        <!-- Content -->
        <tr>
            <td style="padding: 40px 30px;">
                <p style="font-size: 16px; margin: 0 0 20px 0; color: #2c3e50;">Hello, %s!</p>
                
                <p style="font-size: 14px; line-height: 1.6; margin: 0 0 20px 0; color: #555;">
                    Welcome to <strong>Global PMO Institute</strong>! To complete your registration and start your certification journey, please verify your email address.
                </p>
                
                <!-- Button -->
                <table width="100%%" cellpadding="0" cellspacing="0" style="margin: 30px 0;">
                    <tr>
                        <td style="text-align: center;">
                            <a href="%s" style="display: inline-block; padding: 14px 28px; background-color: #667eea; color: #ffffff; text-decoration: none; border-radius: 6px; font-weight: 600; font-size: 14px;">Verify My Email</a>
                        </td>
                    </tr>
                </table>
                
                <!-- Alternative Link -->
                <table width="100%%" cellpadding="0" cellspacing="0" style="margin: 20px 0;">
                    <tr>
                        <td style="background-color: #f8f9fa; padding: 15px; border-radius: 6px; border-left: 4px solid #667eea;">
                            <p style="margin: 0 0 8px 0; font-size: 12px; font-weight: 600; color: #2c3e50;">Can't click the button?</p>
                            <p style="margin: 0; font-size: 11px; color: #555;">Copy and paste this link into your browser:</p>
                            <p style="margin: 8px 0 0 0; font-size: 11px; word-break: break-all; color: #667eea;">%s</p>
                        </td>
                    </tr>
                </table>
                
                <!-- Security Note -->
                <table width="100%%" cellpadding="0" cellspacing="0" style="margin: 20px 0;">
                    <tr>
                        <td style="background-color: #fff3cd; padding: 15px; border-radius: 6px; border: 1px solid #ffeaa7;">
                            <p style="margin: 0; font-size: 12px; color: #856404;">
                                <strong>Security Notice:</strong> This link expires in 24 hours. If you didn't create this account, you can safely ignore this email.
                            </p>
                        </td>
                    </tr>
                </table>
            </td>
        </tr>
        
        <!-- Footer -->
        <tr>
            <td style="background-color: #f8f9fa; padding: 20px 30px; text-align: center; border-top: 1px solid #e9ecef;">
                <p style="margin: 0 0 8px 0; font-size: 12px; color: #6c757d;">This email was sent automatically. Please do not reply.</p>
                <p style="margin: 0; font-size: 11px; color: #6c757d;">© 2025 Global PMO Institute (GPMOi) - Project Management Certification Platform</p>
            </td>
        </tr>
    </table>
</body>
</html>
""", name, verificationLink, verificationLink);
    }

    private String createPasswordResetTemplate(String email, String resetLink) {
        return String.format("""
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Reset Your Password - Global PMO Institute</title>
</head>
<body style="margin: 0; padding: 20px; font-family: -apple-system, BlinkMacSystemFont, 'Segoe UI', Roboto, sans-serif; background-color: #f5f5f5; color: #333;">
    <table width="100%%" cellpadding="0" cellspacing="0" style="max-width: 600px; margin: 0 auto; background-color: #ffffff; border-radius: 8px; overflow: hidden; box-shadow: 0 2px 4px rgba(0,0,0,0.1);">
        <!-- Header -->
        <tr>
            <td style="background-color: #dc3545; padding: 30px; text-align: center;">
                <h1 style="color: #ffffff; margin: 0; font-size: 24px; font-weight: 600;">Global PMO Institute</h1>
                <p style="color: rgba(255,255,255,0.9); margin: 8px 0 0 0; font-size: 14px;">Password Reset Request</p>
            </td>
        </tr>
        
        <!-- Content -->
        <tr>
            <td style="padding: 40px 30px;">
                <p style="font-size: 16px; margin: 0 0 20px 0; color: #2c3e50;">Hello,</p>
                
                <p style="font-size: 14px; line-height: 1.6; margin: 0 0 20px 0; color: #555;">
                    We received a request to reset the password for your <strong>Global PMO Institute</strong> account. If you made this request, click the button below to reset your password.
                </p>
                
                <!-- Button -->
                <table width="100%%" cellpadding="0" cellspacing="0" style="margin: 30px 0;">
                    <tr>
                        <td style="text-align: center;">
                            <a href="%s" style="display: inline-block; padding: 14px 28px; background-color: #dc3545; color: #ffffff; text-decoration: none; border-radius: 6px; font-weight: 600; font-size: 14px;">Reset My Password</a>
                        </td>
                    </tr>
                </table>
                
                <!-- Alternative Link -->
                <table width="100%%" cellpadding="0" cellspacing="0" style="margin: 20px 0;">
                    <tr>
                        <td style="background-color: #f8f9fa; padding: 15px; border-radius: 6px; border-left: 4px solid #dc3545;">
                            <p style="margin: 0 0 8px 0; font-size: 12px; font-weight: 600; color: #2c3e50;">Can't click the button?</p>
                            <p style="margin: 0; font-size: 11px; color: #555;">Copy and paste this link into your browser:</p>
                            <p style="margin: 8px 0 0 0; font-size: 11px; word-break: break-all; color: #dc3545;">%s</p>
                        </td>
                    </tr>
                </table>
                
                <!-- Security Note -->
                <table width="100%%" cellpadding="0" cellspacing="0" style="margin: 20px 0;">
                    <tr>
                        <td style="background-color: #fff3cd; padding: 15px; border-radius: 6px; border: 1px solid #ffeaa7;">
                            <p style="margin: 0; font-size: 12px; color: #856404;">
                                <strong>Security Notice:</strong> This link expires in 1 hour. After you reset your password, this link will become invalid.
                            </p>
                        </td>
                    </tr>
                </table>
                
                <!-- Warning Note -->
                <table width="100%%" cellpadding="0" cellspacing="0" style="margin: 20px 0;">
                    <tr>
                        <td style="background-color: #f8d7da; padding: 15px; border-radius: 6px; border: 1px solid #f5c6cb;">
                            <p style="margin: 0; font-size: 12px; color: #721c24;">
                                <strong>Important:</strong> If you didn't request a password reset, you can safely ignore this email. Your account remains secure and no action is needed.
                            </p>
                        </td>
                    </tr>
                </table>
            </td>
        </tr>
        
        <!-- Footer -->
        <tr>
            <td style="background-color: #f8f9fa; padding: 20px 30px; text-align: center; border-top: 1px solid #e9ecef;">
                <p style="margin: 0 0 8px 0; font-size: 12px; color: #6c757d;">This email was sent automatically. Please do not reply.</p>
                <p style="margin: 0; font-size: 11px; color: #6c757d;">© 2025 Global PMO Institute (GPMOi) - Project Management Certification Platform</p>
            </td>
        </tr>
    </table>
</body>
</html>
""", resetLink, resetLink);
    }

    /**
     * Extracts the first name from a full name string.
     * Examples: "João Silva" -> "João", "Maria" -> "Maria", null -> "Usuário"
     */
    private String extractFirstName(String fullName) {
        if (fullName == null || fullName.trim().isEmpty()) {
            return "Usuário";
        }
        
        String trimmed = fullName.trim();
        int spaceIndex = trimmed.indexOf(' ');
        
        if (spaceIndex == -1) {
            // No space found, return the whole name
            return trimmed;
        } else {
            // Return only the first part (before first space)
            return trimmed.substring(0, spaceIndex);
        }
    }

        private String maskEmail(String email){
            if(email==null) return null;
            int at = email.indexOf('@');
            if(at<=1) return "***" + email.substring(Math.max(0,at));
            String local = email.substring(0, at);
            String domain = email.substring(at);
            return local.charAt(0) + "***" + local.charAt(local.length()-1) + domain;
        }

    /**
     * Codifica uma senha usando BCrypt
     * 
     * @param rawPassword Senha em texto plano
     * @return Senha codificada
     */
    public String encodePassword(String rawPassword) {
        return encoder.encode(rawPassword);
    }
}
