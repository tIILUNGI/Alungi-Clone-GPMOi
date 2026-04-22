package com.example.portal.user.api;

import com.example.portal.user.dto.AuthDtos.*;
import com.example.portal.user.service.AuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import com.example.portal.common.error.ApiError;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Auth", description = "Authentication & token lifecycle")
public class AuthController {
    private final AuthService auth;

    @PostMapping("/register")
    @Operation(summary = "Register new user", description = "Creates a new user with USER role and returns JWT + refresh token")
    @ApiResponse(responseCode = "200", description = "Registered", content = @Content(schema = @Schema(implementation = AuthResponse.class)))
    @ApiResponse(responseCode = "400", description = "Validation / bad request", content = @Content(schema = @Schema(implementation = ApiError.class)))
    public ResponseEntity<AuthResponse> register(@Valid @RequestBody RegisterRequest request) {
        return ResponseEntity.ok(auth.register(request));
    }

    @PostMapping("/login")
    @Operation(summary = "Login", description = "Authenticates user and issues new access + refresh token (rotation)")
    @ApiResponse(responseCode = "200", description = "Authenticated", content = @Content(schema = @Schema(implementation = AuthResponse.class)))
    @ApiResponse(responseCode = "400", description = "Invalid credentials", content = @Content(schema = @Schema(implementation = ApiError.class)))
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest request) {
        return ResponseEntity.ok(auth.login(request));
    }

    @PostMapping("/refresh")
    @Operation(summary = "Refresh access token", description = "Rotates refresh token and returns new access + refresh pair.")
    @ApiResponse(responseCode = "200", description = "Refreshed", content = @Content(schema = @Schema(implementation = AuthResponse.class)))
    @ApiResponse(responseCode = "400", description = "Invalid / expired refresh token", content = @Content(schema = @Schema(implementation = ApiError.class)))
    public ResponseEntity<AuthResponse> refresh(@Valid @RequestBody RefreshRequest request) {
        return ResponseEntity.ok(auth.refresh(request));
    }

    @PostMapping("/logout")
    @Operation(summary = "Logout", description = "Revokes current refresh token")
    @ApiResponse(responseCode = "204", description = "Logged out")
    @ApiResponse(responseCode = "400", description = "Invalid refresh token", content = @Content(schema = @Schema(implementation = ApiError.class)))
    public ResponseEntity<Void> logout(@Valid @RequestBody LogoutRequest req){
        auth.logout(req);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/request-email-verification")
    @Operation(summary = "Request email verification token")
    public RequestEmailVerificationResponse requestEmailVerification(@RequestParam String email){
        log.info("=== RESEND EMAIL VERIFICATION START === email={}", email);
        try {
            RequestEmailVerificationResponse response = auth.requestEmailVerification(email);
            log.info("=== RESEND EMAIL VERIFICATION SUCCESS === email={} response={}", email, response);
            return response;
        } catch (Exception e) {
            log.error("=== RESEND EMAIL VERIFICATION FAILED IN CONTROLLER === email={} error={}", email, e.getMessage(), e);
            throw e;
        }
    }

    @PostMapping("/verify-email")
    @Operation(summary = "Verify email using token")
    public VerifyEmailResponse verifyEmail(@Valid @RequestBody VerifyEmailRequest req){
        return auth.verifyEmail(req.token());
    }

    @PostMapping("/forgot-password")
    @Operation(summary = "Request password reset token")
    public ForgotPasswordResponse forgotPassword(@Valid @RequestBody ForgotPasswordRequest req){
        return auth.forgotPassword(req.email());
    }

    @PostMapping("/reset-password")
    @Operation(summary = "Reset password using token")
    public ResetPasswordResponse resetPassword(@Valid @RequestBody ResetPasswordRequest req){
        return auth.resetPassword(req.token(), req.newPassword());
    }
}
