package com.example.portal.exam.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Map;

/**
 * DTO para resposta de resultado de exame
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ExamResultResponse {
    private String examId;
    private String certificationTitle;
    private Double scorePercentage;
    private Boolean passed;
    private String certificationCode;
    private String resultSummary;
    private Map<String, Double> domainScores;
    private List<QuestionResultSummary> questions;
}