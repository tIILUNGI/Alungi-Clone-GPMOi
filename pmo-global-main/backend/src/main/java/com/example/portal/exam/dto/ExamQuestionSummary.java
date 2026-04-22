package com.example.portal.exam.dto;

import com.example.portal.question.QuestionDifficulty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO para resumo de questão no exame
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ExamQuestionSummary {
    private String questionId;
    private Integer questionNumber;
    private String domain;
    private QuestionDifficulty difficulty;
    private Boolean flagged;
    private Boolean answered;
    private String selectedOption;
}