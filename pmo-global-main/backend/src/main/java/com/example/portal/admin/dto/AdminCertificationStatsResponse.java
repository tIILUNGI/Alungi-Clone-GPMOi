package com.example.portal.admin.dto;

import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO para estatísticas administrativas de certificações
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AdminCertificationStatsResponse {
    private long totalCertifications;
    private long activeCertifications;
    private long inactiveCertifications;
    private BigDecimal averagePassingScore;
}