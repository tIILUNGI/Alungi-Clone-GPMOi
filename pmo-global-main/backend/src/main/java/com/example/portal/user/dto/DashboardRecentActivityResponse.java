package com.example.portal.user.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * DTO para resposta das atividades recentes do usuário
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Atividades recentes do usuário")
public class DashboardRecentActivityResponse {
    
    @Schema(description = "Lista de atividades recentes")
    private List<RecentActivityItem> activities;
    
    @Schema(description = "Resumo de atividades da semana")
    private WeeklyActivitySummary weeklySummary;
}