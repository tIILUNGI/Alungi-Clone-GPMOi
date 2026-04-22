package com.example.portal.question.dto;

import com.example.portal.question.QuestionDifficulty;
import com.example.portal.question.QuestionType;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Set;

/**
 * DTO para criação/atualização de uma questão
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class QuestionRequest {
    @NotBlank(message = "O ID da certificação é obrigatório")
    private String certificationId;
    
    @NotBlank(message = "O conteúdo da questão é obrigatório")
    @Size(min = 10, max = 5000, message = "O conteúdo deve ter entre 10 e 5000 caracteres")
    private String content;
    
    @Size(max = 5000, message = "A explicação deve ter no máximo 5000 caracteres")
    private String explanation;
    
    @NotNull(message = "O tipo de questão é obrigatório")
    private QuestionType type;
    
    @NotBlank(message = "O domínio da questão é obrigatório")
    private String domain;
    
    @NotNull(message = "A dificuldade da questão é obrigatória")
    private QuestionDifficulty difficulty;
    
    @NotEmpty(message = "A questão deve ter pelo menos uma opção")
    @Valid
    private List<QuestionOptionDto> options;
    
    private Set<String> tags;
}