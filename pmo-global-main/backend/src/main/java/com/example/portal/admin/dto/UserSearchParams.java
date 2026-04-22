package com.example.portal.admin.dto;

import com.example.portal.user.UserRole;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.Instant;

/**
 * Parâmetros de filtro para busca de usuários
 */
@Schema(description = "Parâmetros para filtrar usuários")
public record UserSearchParams(
        @Schema(description = "Busca por nome ou email", example = "joão")
        String query,
        
        @Schema(description = "Filtrar por role", example = "USER")
        UserRole role,
        
        @Schema(description = "Data inicial para filtro por data de criação")
        Instant from,
        
        @Schema(description = "Data final para filtro por data de criação")
        Instant to,
        
        @Schema(description = "Incluir usuários excluídos", example = "false")
        Boolean includeDeleted
) {}