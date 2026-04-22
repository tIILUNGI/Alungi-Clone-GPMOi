package com.example.portal.exam.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO para solicitação de geração de exame
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ExamGenerationRequest {
    @NotBlank(message = "O ID do template é obrigatório")
    private String templateId;
    
    private String userId;
    
    private Boolean randomizeQuestions;
    private Boolean randomizeOptions;
}