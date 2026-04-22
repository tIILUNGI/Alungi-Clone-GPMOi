package com.example.portal.exam.dto;

import com.example.portal.question.QuestionDifficulty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO para resumo de resultado de questão
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class QuestionResultSummary {
    private String questionId;
    private Integer questionNumber;
    private String domain;
    private QuestionDifficulty difficulty;
    private String selectedOption;
    private String correctOption;
    private Boolean correct;
    private String explanation;
}