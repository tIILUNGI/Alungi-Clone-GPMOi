package com.example.portal.exam.dto;

import com.example.portal.exam.ExamSessionStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.OffsetDateTime;

/**
 * DTO para resposta resumida de sessão de exame
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ExamSessionSummaryResponse {
    private String id;
    private String certificationTitle;
    private String name;
    private OffsetDateTime scheduledDate;
    private Integer durationMinutes;
    private Boolean onDemand;
    private ExamSessionStatus status;
    private Long currentRegistrations;
    private Integer maxCapacity;
}