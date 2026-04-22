package com.example.portal.question.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Erro detalhado ao importar uma linha de questão a partir do CSV.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class QuestionImportError {
    private long rowNumber;
    private String message;
}
