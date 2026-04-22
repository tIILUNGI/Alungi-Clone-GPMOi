package com.example.portal.admin.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;

/**
 * Request para bloquear/desbloquear usuário
 */
@Schema(description = "Request para alterar status de bloqueio do usuário")
public record LockUserRequest(
        @NotNull(message = "O status de bloqueio é obrigatório")
        @Schema(description = "True para bloquear, false para desbloquear", example = "true")
        Boolean locked
) {}