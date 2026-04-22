package com.example.portal.user.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO para resumo de atividades semanais
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Resumo das atividades da semana")
public class WeeklyActivitySummary {
    
    @Schema(description = "Dias ativos na semana", example = "5")
    private Integer activeDays;

    @Schema(description = "Tentativas de exame na semana", example = "2")
    private Integer attemptsCount;

    @Schema(description = "Certificados emitidos na semana", example = "1")
    private Integer certificatesIssued;

    @Schema(description = "Certificados revogados na semana", example = "0")
    private Integer certificatesRevoked;
}