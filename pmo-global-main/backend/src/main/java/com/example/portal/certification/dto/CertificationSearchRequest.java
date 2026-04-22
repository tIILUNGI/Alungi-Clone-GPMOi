package com.example.portal.certification.dto;

import com.example.portal.certification.CertificationLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO para requisição de pesquisa de certificações
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CertificationSearchRequest {
    private String query;
    private CertificationLevel difficulty;
    private String category;
    private String sortBy;
    private String sortDirection;
    private int page;
    private int size;
}