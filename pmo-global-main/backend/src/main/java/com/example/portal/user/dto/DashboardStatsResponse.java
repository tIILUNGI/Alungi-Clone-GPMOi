package com.example.portal.user.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO para resposta das estatísticas do dashboard do usuário
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Estatísticas detalhadas do usuário baseadas em dados reais")
public class DashboardStatsResponse {

    @Schema(description = "Total de tentativas realizadas pelo usuário", example = "18")
    private Integer totalAttempts;

    @Schema(description = "Tentativas de exame oficiais concluídas", example = "6")
    private Integer officialAttempts;

    @Schema(description = "Tentativas de simulação realizadas", example = "12")
    private Integer simulationAttempts;

    @Schema(description = "Taxa geral de aprovação em porcentagem", example = "72.5")
    private Double passRate;

    @Schema(description = "Pontuação média considerando todas as tentativas", example = "78.4")
    private Double averageScore;

    @Schema(description = "Melhor pontuação já registrada em qualquer tentativa", example = "92.0")
    private Double bestScore;

    @Schema(description = "Nome da certificação em que o usuário alcançou a melhor pontuação", example = "PMP Foundation")
    private String bestScoreCertification;

    @Schema(description = "Resumo da tentativa mais recente realizada pelo usuário")
    private LastAttemptSummary lastAttempt;
}