package com.example.portal.exam.dto;

import com.example.portal.question.QuestionDifficulty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;

/**
 * DTO para resposta com informações de template de exame
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ExamTemplateResponse {
    private String id;
    private String certificationId;
    private String certificationTitle;
    private String name;
    private String description;
    private String versionNumber;
    private Integer totalQuestions;
    private Integer durationMinutes;
    private Map<String, Integer> domainDistribution;
    private Map<QuestionDifficulty, Integer> difficultyDistribution;
    private Boolean randomizeQuestions;
    private Boolean randomizeOptions;
    private Boolean allowReview;
    private Boolean allowFlagging;
    private Integer maxAttempts;
    private Boolean active;
}