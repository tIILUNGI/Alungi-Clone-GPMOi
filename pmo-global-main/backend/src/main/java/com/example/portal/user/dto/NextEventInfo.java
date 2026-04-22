package com.example.portal.user.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * DTO para informações do próximo evento do usuário
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Informações do próximo evento importante")
public class NextEventInfo {
    
    @Schema(description = "Tipo do evento", example = "EXAM_SESSION")
    private String type;
    
    @Schema(description = "Título do evento", example = "PMP Certification Exam")
    private String title;
    
    @Schema(description = "Data e hora do evento")
    private LocalDateTime dateTime;
    
    @Schema(description = "Dias restantes até o evento", example = "7")
    private Integer daysRemaining;
}