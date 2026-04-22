package com.example.portal.user.dto;

import com.example.portal.exam.AttemptType;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * DTO que resume a tentativa mais recente do usuário no dashboard
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Resumo da tentativa mais recente realizada pelo usuário")
public class LastAttemptSummary {

    @Schema(description = "ID da tentativa", example = "att-123")
    private String attemptId;

    @Schema(description = "Nome da certificação relacionada", example = "PMP Professional")
    private String certificationName;

    @Schema(description = "Tipo da tentativa (SIMULATION ou OFFICIAL)", example = "OFFICIAL")
    private AttemptType attemptType;

    @Schema(description = "Pontuação obtida na tentativa", example = "88.0")
    private Double score;

    @Schema(description = "Indicador se a tentativa foi aprovada", example = "true")
    private Boolean passed;

    @Schema(description = "Data e hora em que a tentativa foi concluída")
    private LocalDateTime completedAt;
}
