package com.example.portal.admin.dto;

import com.example.portal.user.UserRole;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.Instant;

/**
 * Resposta com dados do usuário para administração
 */
@Schema(description = "Dados do usuário para administração")
public record UserResponse(
        @Schema(description = "ID único do usuário", example = "123e4567-e89b-12d3-a456-426614174000")
        String id,
        
        @Schema(description = "Nome completo do usuário", example = "João Silva")
        String name,
        
        @Schema(description = "Email do usuário", example = "joao.silva@example.com")
        String email,
        
        @Schema(description = "Role do usuário no sistema", example = "USER")
        UserRole role,
        
        @Schema(description = "Indica se o usuário está bloqueado", example = "false")
        Boolean locked,
        
        @Schema(description = "Indica se o email foi verificado", example = "true")
        Boolean emailVerified,
        
        @Schema(description = "Data de criação da conta")
        Instant createdAt,
        
        @Schema(description = "País do usuário", example = "Brasil")
        String country,
        
        @Schema(description = "Indica se o usuário foi excluído", example = "false")
        Boolean deleted
) {}