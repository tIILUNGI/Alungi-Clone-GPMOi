package com.example.portal.question.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * DTO para resposta de busca de questões
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class QuestionSearchResponse {
    private List<QuestionSummaryResponse> content;
    private int pageNumber;
    private int pageSize;
    private long totalElements;
    private int totalPages;
    private boolean last;
}