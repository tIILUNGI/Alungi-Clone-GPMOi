package com.example.portal.exam.dto;

import com.example.portal.question.QuestionDifficulty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;

/**
 * DTO para resposta de geração de exame
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ExamGenerationResponse {
    private String examId;
    private String templateId;
    private String certificationId;
    private String certificationCode;
    private String certificationTitle;
    private Integer questionCount;
    private Integer durationMinutes;
    private Boolean allowReview;
    private Boolean allowFlagging;
    private Map<String, Integer> domainDistribution;
    private Map<QuestionDifficulty, Integer> difficultyDistribution;
}