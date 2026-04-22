package com.example.portal.user.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

/**
 * DTO para prazo de certificação
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Prazo importante relacionado a certificação")
public class CertificationDeadline {
    
    @Schema(description = "ID da certificação")
    private String certificationId;
    
    @Schema(description = "Nome da certificação", example = "Project Management Professional (PMP)")
    private String certificationName;
    
    @Schema(description = "Tipo do prazo", example = "REGISTRATION_DEADLINE")
    private String deadlineType;
    
    @Schema(description = "Descrição do prazo", example = "Prazo para inscrição no exame")
    private String description;
    
    @Schema(description = "Data do prazo")
    private LocalDate dueDate;
    
    @Schema(description = "Dias restantes", example = "10")
    private Integer daysRemaining;
    
    @Schema(description = "Nível de urgência", example = "HIGH")
    private String urgencyLevel;
}