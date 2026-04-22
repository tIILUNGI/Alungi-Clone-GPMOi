package com.example.portal.exam.dto;

import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO para resposta de pesquisa de solicitações de exame
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ExamApplicationSearchResponse {
    private List<ExamApplicationSummaryResponse> content;
    private int pageNumber;
    private int pageSize;
    private long totalElements;
    private int totalPages;
    private boolean last;
}