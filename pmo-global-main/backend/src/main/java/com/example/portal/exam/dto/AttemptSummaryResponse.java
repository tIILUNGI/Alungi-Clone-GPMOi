package com.example.portal.exam.dto;

import com.example.portal.exam.AttemptStatus;
import com.example.portal.exam.AttemptType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.OffsetDateTime;

/**
 * DTO para resposta de listagem de tentativas
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AttemptSummaryResponse {
    private String id;
    private String certificationId;
    private String certificationTitle;
    private AttemptType attemptType;
    private AttemptStatus status;
    private OffsetDateTime startTime;
    private OffsetDateTime endTime;
    private Integer questionCount;
    private Integer timeLimit; // em minutos
    private Integer durationMinutes; // tempo decorrido
    private Double score;
    private Boolean passed;
}