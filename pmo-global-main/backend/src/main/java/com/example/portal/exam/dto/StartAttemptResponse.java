package com.example.portal.exam.dto;

import com.example.portal.exam.AttemptType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.OffsetDateTime;
import java.util.List;

/**
 * DTO para resposta de início de tentativa
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class StartAttemptResponse {
    private String attemptId;
    private String certificationId;
    private String certificationTitle;
    private AttemptType attemptType;
    private OffsetDateTime startTime;
    private OffsetDateTime expiryTime;
    private Integer durationMinutes;
    private Integer questionCount;
    private List<AttemptQuestionDto> questions;
    private String timerToken;
    private Boolean randomizeQuestions;
    private Boolean randomizeOptions;
    private Boolean allowReview;
    private Boolean allowFlagging;
}