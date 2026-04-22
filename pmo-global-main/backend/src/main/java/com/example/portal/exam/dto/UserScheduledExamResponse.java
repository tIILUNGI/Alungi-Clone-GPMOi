package com.example.portal.exam.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.OffsetDateTime;

/**
 * DTO para resposta de exame agendado do usuário
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserScheduledExamResponse {
    private String assignmentId;
    private String applicationCode;
    
    // Informações da certificação
    private String certificationId;
    private String certificationCode;
    private String certificationTitle;
    private String certificationLevel;
    
    // Informações da sessão
    private String sessionId;
    private OffsetDateTime scheduledDateTime;
    private Integer durationMinutes;
    private Integer startWindowMinutes;
    
    // Status
    private String status;
    private boolean canStart; // Se pode iniciar o exame agora
    private boolean isUpcoming; // Se é um exame futuro
    
    // Tempo até o exame
    private Long hoursUntilExam;
    private Long minutesUntilExam;
}
