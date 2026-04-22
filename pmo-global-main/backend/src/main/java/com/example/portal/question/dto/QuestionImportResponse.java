package com.example.portal.question.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * DTO para resposta de importação de questões
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class QuestionImportResponse {
    @Builder.Default
    private long totalRows = 0L;

    @Builder.Default
    private long importedRows = 0L;

    @Builder.Default
    private long skippedRows = 0L;

    @Builder.Default
    private boolean dryRun = false;

    @Builder.Default
    private OffsetDateTime finishedAt = OffsetDateTime.now();

    @Builder.Default
    private List<QuestionImportError> errors = new ArrayList<>();
}