package com.example.portal.exam.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO para requisição de finalização de exame
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ExamSubmissionRequest {
    @NotBlank(message = "O ID do exame é obrigatório")
    private String examId;
    
    @Size(max = 1000, message = "O feedback deve ter no máximo 1000 caracteres")
    private String feedback;
    
    @Min(value = 1, message = "A avaliação deve ser pelo menos 1")
    @Max(value = 5, message = "A avaliação não pode exceder 5")
    private Integer rating;
}