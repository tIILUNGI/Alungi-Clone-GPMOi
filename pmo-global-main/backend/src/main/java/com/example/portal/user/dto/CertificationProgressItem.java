package com.example.portal.user.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * DTO para item de progresso em certificação
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Item de progresso em certificação específica")
public class CertificationProgressItem {
    
    @Schema(description = "ID da certificação")
    private String certificationId;
    
    @Schema(description = "Nome da certificação", example = "Project Management Professional (PMP)")
    private String name;
    
    @Schema(description = "Código da certificação", example = "PMP")
    private String code;
    
    @Schema(description = "Número de tentativas realizadas", example = "3")
    private Integer attemptsCount;
    
    @Schema(description = "Melhor pontuação obtida", example = "85.5")
    private Double bestScore;

    @Schema(description = "Pontuação da tentativa mais recente", example = "78.0")
    private Double lastScore;
    
    @Schema(description = "Se já foi aprovado", example = "false")
    private Boolean passed;
    
    @Schema(description = "Data da última atividade")
    private LocalDateTime lastActivity;
}