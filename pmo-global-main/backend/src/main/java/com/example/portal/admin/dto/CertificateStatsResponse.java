package com.example.portal.admin.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.Map;

/**
 * DTO para estatísticas de certificados
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CertificateStatsResponse {
    private long certificatesIssued;
    private long certificatesActive;
    private long certificatesExpired;
    private long certificatesRevoked;
    private Map<LocalDate, Long> certificatesByDate;
    private Map<String, Long> certificatesByCertification;
    private Map<String, Long> certificatesByLevel;
}