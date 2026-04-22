package com.example.portal.user.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

/**
 * DTO para item de lembrete
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Lembrete configurado pelo usuário ou sistema")
public class ReminderItem {
    
    @Schema(description = "Tipo do lembrete", example = "STUDY_REMINDER")
    private String type;
    
    @Schema(description = "Título do lembrete", example = "Lembrete de estudo")
    private String title;
    
    @Schema(description = "Mensagem do lembrete", example = "Continue seus estudos para manter o progresso")
    private String message;
    
    @Schema(description = "Data de vencimento do lembrete")
    private LocalDate dueDate;
    
    @Schema(description = "Prioridade do lembrete", example = "MEDIUM")
    private String priority;
    
    @Schema(description = "Se o lembrete pode ser dispensado", example = "true")
    private Boolean dismissible;
}