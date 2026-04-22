package com.example.portal.question.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO para requisição de importação de questões por CSV
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class QuestionImportRequest {
    @NotBlank(message = "O ID da certificação é obrigatório")
    private String certificationId;
    
    @NotNull(message = "O indicador de substituição é obrigatório")
    private Boolean replaceExisting;
}