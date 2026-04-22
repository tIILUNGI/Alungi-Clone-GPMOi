package com.example.portal.user.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * DTO para item de atividade recente
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Item de atividade recente do usuário")
public class RecentActivityItem {
    
    @Schema(description = "Tipo da atividade", example = "EXAM_ATTEMPT")
    private String type;
    
    @Schema(description = "Título da atividade", example = "Tentativa de exame concluída")
    private String title;
    
    @Schema(description = "Descrição da atividade", example = "Pontuação: 85.5 - Aprovado")
    private String description;
    
    @Schema(description = "Data e hora da atividade")
    private LocalDateTime timestamp;
    
    @Schema(description = "Ícone da atividade", example = "exam")
    private String icon;
    
    @Schema(description = "Cor de status", example = "success")
    private String statusColor;

    @Schema(description = "URL de ação sugerida para a atividade", example = "/app/certificates")
    private String actionUrl;
}