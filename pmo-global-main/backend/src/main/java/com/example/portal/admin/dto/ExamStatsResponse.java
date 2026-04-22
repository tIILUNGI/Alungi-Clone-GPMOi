package com.example.portal.admin.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.Map;

/**
 * DTO para estatísticas de exames
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ExamStatsResponse {
    private long totalExams;
    private long passedExams;
    private long failedExams;
    private double passRate;
    private Map<LocalDate, Long> examsByDate;
    private Map<String, Long> examsByCertification;
    private double averageScore;
    private Map<String, Double> passRateByDomain;
    private long pendingApplications;
}