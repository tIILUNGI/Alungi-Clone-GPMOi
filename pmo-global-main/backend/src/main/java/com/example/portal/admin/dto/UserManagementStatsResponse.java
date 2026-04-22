package com.example.portal.admin.dto;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * Estatísticas para gestão de usuários
 */
@Schema(description = "Estatísticas para gestão de usuários")
public record UserManagementStatsResponse(
        @Schema(description = "Total de usuários", example = "1250")
        long totalUsers,
        
        @Schema(description = "Usuários ativos (não bloqueados)", example = "1200")
        long activeUsers,
        
        @Schema(description = "Usuários administradores", example = "5")
        long adminUsers,
        
        @Schema(description = "Usuários bloqueados", example = "50")
        long lockedUsers
) {}