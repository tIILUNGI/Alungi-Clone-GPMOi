package com.example.portal.exam.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO para requisição de submissão de resposta
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AnswerSubmissionRequest {
    @NotBlank(message = "O ID da questão é obrigatório")
    private String questionId;
    
    private String selectedOption;
    private Boolean flagged;
}