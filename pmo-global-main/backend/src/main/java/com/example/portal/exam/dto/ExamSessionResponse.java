package com.example.portal.exam.dto;

import com.example.portal.exam.ExamSessionStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.OffsetDateTime;

/**
 * DTO para resposta com informações de sessão de exame
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ExamSessionResponse {
    private String id;
    private String certificationId;
    private String certificationCode;
    private String certificationTitle;
    private String templateId;
    private String templateName;
    private String name;
    private String description;
    private OffsetDateTime scheduledDate;
    private Integer durationMinutes;
    private Integer startWindowMinutes;
    private Boolean onDemand;
    private ExamSessionStatus status;
    private Integer maxCapacity;
    private Long currentRegistrations;
    private Long completedExams;
}