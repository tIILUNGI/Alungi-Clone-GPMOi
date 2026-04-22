package com.example.portal.certificate.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * DTO para resposta de pesquisa de certificados
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CertificateSearchResponse {
    private List<CertificateSummaryResponse> content;
    private int pageNumber;
    private int pageSize;
    private long totalElements;
    private int totalPages;
    private boolean last;
}