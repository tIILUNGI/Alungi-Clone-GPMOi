package com.example.portal.exam.dto;

import com.example.portal.question.QuestionDifficulty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;

/**
 * DTO para validação de distribuição de questões
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TemplateValidationResponse {
    private boolean valid;
    private String message;
    private Map<String, Integer> availableQuestions;
    private Map<String, Integer> requestedQuestions;
    private Map<QuestionDifficulty, Integer> availableDifficulties;
    private Map<QuestionDifficulty, Integer> requestedDifficulties;
}