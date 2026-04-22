package com.example.portal.certification.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * DTO para resposta de pesquisa de certificações
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CertificationSearchResponse {
    private List<CertificationSummaryResponse> content;
    private int pageNumber;
    private int pageSize;
    private long totalElements;
    private int totalPages;
    private boolean last;
}