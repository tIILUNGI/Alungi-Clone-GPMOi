package com.example.portal.exam.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * DTO para resposta de pesquisa de tentativas
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AttemptSearchResponse {
    private List<AttemptSummaryResponse> content;
    private int pageNumber;
    private int pageSize;
    private long totalElements;
    private int totalPages;
    private boolean last;
}