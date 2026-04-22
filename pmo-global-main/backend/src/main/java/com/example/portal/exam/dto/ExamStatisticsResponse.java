package com.example.portal.exam.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;

/**
 * DTO para resposta com estatísticas de exame
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ExamStatisticsResponse {
    private String examId;
    private String certificationTitle;
    private Integer totalQuestions;
    private Integer answeredQuestions;
    private Integer correctQuestions;
    private Double scorePercentage;
    private Boolean passed;
    private Integer timeSpentMinutes;
    private Map<String, Double> domainScores;
}