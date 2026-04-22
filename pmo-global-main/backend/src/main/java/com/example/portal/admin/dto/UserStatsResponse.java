package com.example.portal.admin.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;

import java.time.LocalDate;
import java.util.Map;

/**
 * Estatísticas dos usuários para dashboard
 */
@Builder
@Schema(description = "Estatísticas dos usuários para dashboard")
public record UserStatsResponse(
        @Schema(description = "Total de usuários", example = "1250")
        long totalUsers,
        
        @Schema(description = "Usuários ativos (não bloqueados)", example = "1200")
        long activeUsers,
        
        @Schema(description = "Novos usuários este mês", example = "45")
        long newUsersThisMonth,
        
        @Schema(description = "Usuários por país")
        Map<String, Long> usersByCountry,
        
        @Schema(description = "Registros por data")
        Map<LocalDate, Long> registrationsByDate,
        
        @Schema(description = "Usuários com email verificado", example = "1100")
        long verifiedUsers,
        
        @Schema(description = "Usuários com email não verificado", example = "150")
        long unverifiedUsers,
        
        @Schema(description = "Taxa de verificação", example = "88.0")
        double verificationRate,
        
        @Schema(description = "Total de administradores", example = "5")
        long totalAdmins
) {}
