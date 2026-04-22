package com.example.portal.certification.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO para estatísticas de certificações
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CertificationStatsResponse {
    private long totalCertifications;
    private long activeCertifications;
    private long totalCertifiedUsers;
    private long certificationsByLevel;
    private long totalExamSessions;
    private double averagePassRate;
}