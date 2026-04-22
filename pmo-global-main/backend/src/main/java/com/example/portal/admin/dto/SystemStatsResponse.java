package com.example.portal.admin.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

/**
 * DTO para estatísticas gerais do sistema
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class SystemStatsResponse {
    private long totalUsers;
    private long activeUsers;
    private long totalCertifications;
    private long totalExams;
    private long passedExams;
    private long failedExams;
    private double passRate;
    private long certificatesIssued;
    private long pendingApplications;
    private BigDecimal revenueThisMonth;
    private BigDecimal revenueTotal;
    
    public static SystemStatsResponseBuilder builder() {
        return new SystemStatsResponseBuilder();
    }
    
    public static class SystemStatsResponseBuilder {
        private long totalUsers;
        private long activeUsers;
        private long totalCertifications;
        private long totalExams;
        private long passedExams;
        private long failedExams;
        private double passRate;
        private long certificatesIssued;
        private long pendingApplications;
        private BigDecimal revenueThisMonth;
        private BigDecimal revenueTotal;
        
        SystemStatsResponseBuilder() {}
        
        public SystemStatsResponseBuilder totalUsers(long totalUsers) {
            this.totalUsers = totalUsers;
            return this;
        }
        
        public SystemStatsResponseBuilder activeUsers(long activeUsers) {
            this.activeUsers = activeUsers;
            return this;
        }
        
        public SystemStatsResponseBuilder totalCertifications(long totalCertifications) {
            this.totalCertifications = totalCertifications;
            return this;
        }
        
        public SystemStatsResponseBuilder totalExams(long totalExams) {
            this.totalExams = totalExams;
            return this;
        }
        
        public SystemStatsResponseBuilder passedExams(long passedExams) {
            this.passedExams = passedExams;
            return this;
        }
        
        public SystemStatsResponseBuilder failedExams(long failedExams) {
            this.failedExams = failedExams;
            return this;
        }
        
        public SystemStatsResponseBuilder passRate(double passRate) {
            this.passRate = passRate;
            return this;
        }
        
        public SystemStatsResponseBuilder certificatesIssued(long certificatesIssued) {
            this.certificatesIssued = certificatesIssued;
            return this;
        }
        
        public SystemStatsResponseBuilder pendingApplications(long pendingApplications) {
            this.pendingApplications = pendingApplications;
            return this;
        }
        
        public SystemStatsResponseBuilder revenueThisMonth(BigDecimal revenueThisMonth) {
            this.revenueThisMonth = revenueThisMonth;
            return this;
        }
        
        public SystemStatsResponseBuilder revenueTotal(BigDecimal revenueTotal) {
            this.revenueTotal = revenueTotal;
            return this;
        }
        
        public SystemStatsResponse build() {
            return new SystemStatsResponse(totalUsers, activeUsers, totalCertifications, totalExams, passedExams,
                failedExams, passRate, certificatesIssued, pendingApplications, revenueThisMonth, revenueTotal);
        }
    }
    
    // Getters and setters gerados pelo Lombok com a anotação @Data
}