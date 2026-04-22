package com.example.portal.admin.service.impl;

import com.example.portal.admin.dto.*;
import com.example.portal.admin.service.AdminUserService;
import com.example.portal.common.dto.PageResponse;
import com.example.portal.config.AppProperties;
import com.example.portal.exception.BusinessException;
import com.example.portal.mail.MailService;
import com.example.portal.user.User;
import com.example.portal.user.UserRole;
import com.example.portal.user.repository.RefreshTokenRepository;
import com.example.portal.user.repository.UserRepository;
import com.example.portal.user.service.AuthService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;
import java.util.concurrent.CompletableFuture;

/**
 * Implementação do service para gerenciamento administrativo de usuários
 */
@Service
@RequiredArgsConstructor
@Slf4j
@Transactional(readOnly = true)
public class AdminUserServiceImpl implements AdminUserService {

    private final UserRepository userRepository;
    private final RefreshTokenRepository refreshTokenRepository;
    private final AuthService authService;
    private final MailService mailService;
    private final AppProperties appProperties;

    @Override
    public PageResponse<UserResponse> getUsersPaged(String query, UserRole role, Instant from, Instant to, Pageable pageable) {
        log.debug("Buscando usuários com paginação - query: {}, role: {}, from: {}, to: {}, page: {}", 
                  query, role, from, to, pageable.getPageNumber());
        
        Page<User> userPage = userRepository.search(query, role, from, to, pageable);
        
        List<UserResponse> users = userPage.getContent().stream()
                .map(this::mapToUserResponse)
                .toList();

        return PageResponse.<UserResponse>builder()
                .content(users)
                .number(userPage.getNumber())
                .size(userPage.getSize())
                .totalElements(userPage.getTotalElements())
                .totalPages(userPage.getTotalPages())
                .isFirst(userPage.isFirst())
                .isLast(userPage.isLast())
                .build();
    }

    @Override
    public List<UserResponse> getAllUsers() {
        log.debug("Listando todos os usuários");
        
        return userRepository.findAll().stream()
                .map(this::mapToUserResponse)
                .toList();
    }

    @Override
    @Transactional
    public UserResponse lockUser(String userId, Boolean locked) {
        log.info("Alterando status de bloqueio do usuário {} para {}", userId, locked);
        
        User user = findUserById(userId);
        
        // Não permitir que admin se bloqueie
        if (user.getRole() == UserRole.ADMIN && locked) {
            log.warn("Tentativa de bloquear usuário admin {} foi negada", userId);
            throw new BusinessException("admin.user.cannot_lock_admin", "Não é possível bloquear um usuário administrador");
        }
        
        user.setLocked(locked.booleanValue());
        user.setUpdatedAt(Instant.now());
        
        User savedUser = userRepository.save(user);
        
        // Se o usuário está sendo bloqueado, revogar todos os seus tokens de refresh
        if (locked) {
            int revokedTokens = refreshTokenRepository.revokeAllByUserId(userId);
            log.info("Usuário {} bloqueado. {} tokens de refresh revogados", userId, revokedTokens);
        }
        
        log.info("Status de bloqueio do usuário {} alterado com sucesso para {}", userId, locked);
        return mapToUserResponse(savedUser);
    }

    @Override
    @Transactional
    public UserResponse createAdmin(CreateAdminRequest request) {
        log.info("Criando novo usuário admin com email: {}", request.email());
        
        // Verificar se email já existe
        if (userRepository.existsByEmailIncludingDeleted(request.email())) {
            log.warn("Tentativa de criar admin com email já existente: {}", request.email());
            throw new BusinessException("user.email.already_exists", "Já existe um usuário com este email");
        }
        
        // Gerar senha temporária
        String temporaryPassword = generateTemporaryPassword();
        
        // Criar usuário
        User newUser = User.builder()
                .name(request.name())
                .email(request.email())
                .password(authService.encodePassword(temporaryPassword))
                .role(UserRole.ADMIN)
                .emailVerified(true) // Admin já criado como verificado
                .locked(false)
                .deleted(false)
                .build();
        
        User savedUser = userRepository.save(newUser);
        
        log.info("Usuário admin criado com sucesso: {}", savedUser.getId());
        
        // Enviar email APÓS a transação (usando método não-transacional)
        sendAdminCredentialsEmailAfterCommit(savedUser, temporaryPassword);
        
        return mapToUserResponse(savedUser);
    }

    @Override
    public UserManagementStatsResponse getUserStats() {
        log.debug("Coletando estatísticas dos usuários");
        
        return new UserManagementStatsResponse(
                userRepository.countByDeletedFalse(),
                userRepository.countActiveUsers(),
                userRepository.countAdminUsers(),
                userRepository.countByLockedTrue()
        );
    }

    @Override
    @Transactional
    public void deleteUser(String userId) {
        log.info("Excluindo usuário: {}", userId);
        
        User user = findUserById(userId);
        
        // Não permitir excluir admin
        if (user.getRole() == UserRole.ADMIN) {
            log.warn("Tentativa de excluir usuário admin {} foi negada", userId);
            throw new BusinessException("admin.user.cannot_delete_admin", "Não é possível excluir um usuário administrador");
        }
        
        // Revogar todos os tokens de refresh antes de deletar
        int revokedTokens = refreshTokenRepository.revokeAllByUserId(userId);
        log.info("Usuário {} sendo deletado. {} tokens de refresh revogados", userId, revokedTokens);
        
        int result = userRepository.softDeleteById(userId, Instant.now());
        
        if (result == 0) {
            throw new BusinessException("admin.user.delete_failed", "Falha ao excluir usuário");
        }
        
        log.info("Usuário {} excluído com sucesso", userId);
    }

    @Override
    @Transactional
    public UserResponse restoreUser(String userId) {
        log.info("Restaurando usuário: {}", userId);
        
        int result = userRepository.restoreById(userId);
        
        if (result == 0) {
            throw new BusinessException("admin.user.restore_failed", "Falha ao restaurar usuário");
        }
        
        User restoredUser = userRepository.findById(userId)
                .orElseThrow(() -> new BusinessException("admin.user.not_found", "Usuário não encontrado"));
        
        log.info("Usuário {} restaurado com sucesso", userId);
        return mapToUserResponse(restoredUser);
    }

    @Override
    public UserResponse getUserDetails(String userId) {
        log.debug("Obtendo detalhes do usuário: {}", userId);
        
        User user = findUserById(userId);
        return mapToUserResponse(user);
    }

    /**
     * Busca usuário por ID ou lança exceção
     */
    private User findUserById(String userId) {
        return userRepository.findById(userId)
                .orElseThrow(() -> new BusinessException("admin.user.not_found", "Usuário não encontrado"));
    }

    /**
     * Mapeia User para UserResponse
     */
    private UserResponse mapToUserResponse(User user) {
        return new UserResponse(
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getRole(),
                user.isLocked(),
                user.isEmailVerified(),
                user.getCreatedAt(),
                user.getProfile() != null ? user.getProfile().getCountry() : null,
                user.isDeleted()
        );
    }

    /**
     * Gera senha temporária para novos admins
     */
    private String generateTemporaryPassword() {
        // Gerar senha temporária de 12 caracteres
        String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789!@#$%";
        StringBuilder password = new StringBuilder();
        
        for (int i = 0; i < 12; i++) {
            password.append(chars.charAt((int) (Math.random() * chars.length())));
        }
        
        return password.toString();
    }



    /**
     * Agenda o envio de email para APÓS o commit da transação
     * Usa o mesmo MailService que funciona perfeitamente no AuthService
     */
    private void sendAdminCredentialsEmailAfterCommit(User admin, String temporaryPassword) {
        // Executar em nova thread para estar fora do contexto transacional
        // Seguindo o mesmo padrão que funciona no AuthService
        CompletableFuture.runAsync(() -> {
            try {
                String loginUrl = appProperties.getFrontend().getUrl() + "/auth/sign-in";
                String firstName = extractFirstName(admin.getName());
                String emailSubject = "Administrator Access - Global PMO Institute";
                String htmlContent = createAdminCredentialsTemplate(firstName, admin.getEmail(), temporaryPassword, loginUrl);
                
                // Usar o mesmo método que funciona no AuthService
                mailService.sendHtml(admin.getEmail(), emailSubject, htmlContent);
                log.info("Admin credentials email sent successfully to: {}", admin.getEmail());
            } catch (Exception e) {
                log.error("Failed to send admin credentials email to: {}", admin.getEmail(), e);
            }
        });
    }

    /**
     * Cria o template HTML para email de credenciais de admin em inglês
     */
    private String createAdminCredentialsTemplate(String firstName, String email, String password, String loginUrl) {
        return String.format("""
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Administrator Access - Global PMO Institute</title>
</head>
<body style="margin: 0; padding: 20px; font-family: -apple-system, BlinkMacSystemFont, 'Segoe UI', Roboto, sans-serif; background-color: #f5f5f5; color: #333;">
    <table width="100%%" cellpadding="0" cellspacing="0" style="max-width: 600px; margin: 0 auto; background-color: #ffffff; border-radius: 8px; overflow: hidden; box-shadow: 0 2px 4px rgba(0,0,0,0.1);">
        <!-- Header -->
        <tr>
            <td style="background-color: #dc3545; padding: 30px; text-align: center;">
                <h1 style="color: #ffffff; margin: 0; font-size: 24px; font-weight: 600;">Global PMO Institute</h1>
                <p style="color: rgba(255,255,255,0.9); margin: 8px 0 0 0; font-size: 14px;">Administrator Access</p>
            </td>
        </tr>
        
        <!-- Content -->
        <tr>
            <td style="padding: 40px 30px;">
                <p style="font-size: 16px; margin: 0 0 20px 0; color: #2c3e50;">Hello, %s!</p>
                
                <p style="font-size: 14px; line-height: 1.6; margin: 0 0 20px 0; color: #555;">
                    You have been granted <strong>Administrator access</strong> to the <strong>Global PMO Institute Platform</strong>. As an administrator, you have full access to manage users, certifications, and platform settings.
                </p>
                
                <!-- Credentials Box -->
                <table width="100%%" cellpadding="0" cellspacing="0" style="margin: 25px 0;">
                    <tr>
                        <td style="background-color: #f8f9fa; border: 2px solid #e9ecef; border-radius: 8px; padding: 20px;">
                            <p style="margin: 0 0 15px 0; font-size: 14px; font-weight: 600; color: #dc3545;">Your Administrator Credentials</p>
                            
                            <p style="margin: 0 0 8px 0; font-size: 12px; font-weight: 600; color: #495057;">Email:</p>
                            <p style="margin: 0 0 15px 0; padding: 8px 12px; background-color: #e9ecef; border-radius: 4px; font-family: monospace; font-size: 13px; border: 1px solid #dee2e6; word-break: break-all;">%s</p>
                            
                            <p style="margin: 0 0 8px 0; font-size: 12px; font-weight: 600; color: #495057;">Temporary Password:</p>
                            <p style="margin: 0; padding: 8px 12px; background-color: #e9ecef; border-radius: 4px; font-family: monospace; font-size: 13px; border: 1px solid #dee2e6; word-break: break-all;">%s</p>
                        </td>
                    </tr>
                </table>
                
                <!-- Button -->
                <table width="100%%" cellpadding="0" cellspacing="0" style="margin: 30px 0;">
                    <tr>
                        <td style="text-align: center;">
                            <a href="%s" style="display: inline-block; padding: 14px 28px; background-color: #dc3545; color: #ffffff; text-decoration: none; border-radius: 6px; font-weight: 600; font-size: 14px;">Access Platform</a>
                        </td>
                    </tr>
                </table>
                
                <!-- Security Note -->
                <table width="100%%" cellpadding="0" cellspacing="0" style="margin: 20px 0;">
                    <tr>
                        <td style="background-color: #fff3cd; padding: 15px; border-radius: 6px; border: 1px solid #ffeaa7;">
                            <p style="margin: 0; font-size: 12px; color: #856404; line-height: 1.6;">
                                <strong>Important Security Information:</strong><br>
                                • This is a temporary password - change it immediately after your first login<br>
                                • Keep your credentials secure and never share them<br>
                                • Your account has administrative privileges - use them responsibly<br>
                                • Contact the system administrator if you have any concerns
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
""", firstName, email, password, loginUrl);
    }

    /**
     * Extrai o primeiro nome de um nome completo
     * Exemplos: "João Silva" -> "João", "Maria" -> "Maria", null -> "Administrator"
     */
    private String extractFirstName(String fullName) {
        if (fullName == null || fullName.trim().isEmpty()) {
            return "Administrator";
        }
        
        String[] parts = fullName.trim().split("\\s+");
        return parts[0];
    }
}