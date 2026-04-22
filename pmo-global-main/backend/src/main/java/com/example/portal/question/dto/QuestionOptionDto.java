package com.example.portal.question.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO para opções de questão
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class QuestionOptionDto {
    @NotBlank(message = "O texto da opção é obrigatório")
    @Size(min = 1, max = 2000, message = "O texto deve ter entre 1 e 2000 caracteres")
    private String text;
    
    @NotNull(message = "O indicador de resposta correta é obrigatório")
    private Boolean correct;
    
    private Integer displayOrder;
    
    @Size(max = 1000, message = "A explicação deve ter no máximo 1000 caracteres")
    private String explanation;
}