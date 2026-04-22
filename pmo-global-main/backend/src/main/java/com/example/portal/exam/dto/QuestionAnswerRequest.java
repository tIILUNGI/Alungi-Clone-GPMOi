package com.example.portal.exam.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Set;

/**
 * DTO para resposta de uma questão
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class QuestionAnswerRequest {
    @NotBlank(message = "O ID da questão da tentativa é obrigatório")
    private String attemptQuestionId;
    
    private Set<String> selectedOptionIds;
    private Boolean flagged;
    private Integer timeSpent; // Tempo gasto em segundos
}