package com.example.portal.user.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * DTO para próxima sessão de exame
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Próxima sessão de exame disponível")
public class UpcomingExamSession {
    
    @Schema(description = "ID da sessão de exame")
    private String sessionId;
    
    @Schema(description = "Nome da certificação", example = "Project Management Professional (PMP)")
    private String certificationName;

    @Schema(description = "Nome da sessão agendada", example = "PMP March Cohort Morning")
    private String sessionName;
    
    @Schema(description = "Data e hora da sessão")
    private LocalDateTime sessionDate;
    
    @Schema(description = "Tipo da sessão", example = "SCHEDULED")
    private String sessionType;

    @Schema(description = "Duração planejada em minutos", example = "120")
    private Integer durationMinutes;

    @Schema(description = "Indica se a sessão é on-demand", example = "false")
    private Boolean onDemand;
    
    @Schema(description = "Status da inscrição", example = "AVAILABLE")
    private String enrollmentStatus;
    
    @Schema(description = "Dias até a sessão", example = "15")
    private Integer daysUntil;
}