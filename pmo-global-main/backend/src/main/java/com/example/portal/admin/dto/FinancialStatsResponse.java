package com.example.portal.admin.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Map;

/**
 * DTO para estatísticas financeiras
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FinancialStatsResponse {
    private BigDecimal revenueTotal;
    private BigDecimal revenueThisMonth;
    private BigDecimal revenueLastMonth;
    private double growthRate;
    private Map<LocalDate, BigDecimal> revenueByDate;
    private Map<String, BigDecimal> revenueByCertification;
    private Map<String, BigDecimal> revenueByPaymentMethod;
    private long pendingPayments;
    private BigDecimal pendingAmount;
}