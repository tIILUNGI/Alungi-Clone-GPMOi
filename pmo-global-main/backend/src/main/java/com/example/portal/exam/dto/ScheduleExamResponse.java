package com.example.portal.exam.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.OffsetDateTime;

/**
 * DTO para resposta de agendamento de exame
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ScheduleExamResponse {
    
    private String sessionId;
    private String sessionName;
    private OffsetDateTime scheduledDate;
    private String certificationTitle;
    private String applicationCode;
    private Integer durationMinutes;
    private String status;
    private String message;
}
