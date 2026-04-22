package com.example.portal.question.dto;

import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * DTO para requisição de desativação em massa de questões
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class QuestionBulkDeactivateRequest {
    @NotEmpty(message = "Informe ao menos uma questão para desativar")
    private List<String> ids;
}
