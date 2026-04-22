package com.example.portal.admin.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

/**
 * Request para criar usuário admin
 */
@Schema(description = "Request para criar novo usuário administrador")
public record CreateAdminRequest(
        @NotBlank(message = "O nome é obrigatório")
        @Schema(description = "Nome completo do administrador", example = "Maria Administradora")
        String name,
        
        @NotBlank(message = "O email é obrigatório")
        @Email(message = "Email deve ter formato válido")
        @Schema(description = "Email do administrador", example = "maria.admin@example.com")
        String email
) {}