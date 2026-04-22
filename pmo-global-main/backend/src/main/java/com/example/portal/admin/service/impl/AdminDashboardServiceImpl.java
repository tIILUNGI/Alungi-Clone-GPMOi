package com.example.portal.admin.service.impl;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.portal.admin.dto.CertificateStatsResponse;
import com.example.portal.admin.dto.ChartDataResponse;
import com.example.portal.admin.dto.DashboardFilterRequest;
import com.example.portal.admin.dto.ExamStatsResponse;
import com.example.portal.admin.dto.FilterPresetRequest;
import com.example.portal.admin.dto.FilterPresetResponse;
import com.example.portal.admin.dto.FinancialStatsResponse;
import com.example.portal.admin.dto.ReportRequest;
import com.example.portal.admin.dto.ReportResponse;
import com.example.portal.admin.dto.SystemStatsResponse;
import com.example.portal.admin.dto.UserStatsResponse;
import com.example.portal.admin.entity.FilterPreset;
import com.example.portal.admin.entity.Report;
import com.example.portal.admin.repository.FilterPresetRepository;
import com.example.portal.admin.repository.ReportRepository;
import com.example.portal.admin.service.AdminDashboardService;
import com.example.portal.certificate.repository.CertificateRepository;
import com.example.portal.certification.repository.CertificationRepository;
import com.example.portal.exam.repository.AttemptRepository;
import com.example.portal.exam.repository.ExamAssignmentRepository;
import com.example.portal.exam.repository.ExamSessionRepository;
import com.example.portal.exception.ResourceNotFoundException;
import com.example.portal.user.repository.UserRepository;
import com.fasterxml.jackson.databind.ObjectMapper;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * Implementação do serviço administrativo de dashboard
 */
@Service
@Slf4j
@RequiredArgsConstructor
@Transactional
public class AdminDashboardServiceImpl implements AdminDashboardService {

    private final UserRepository userRepository;
    private final CertificationRepository certificationRepository;
    private final ExamSessionRepository examSessionRepository;
    private final ExamAssignmentRepository examAssignmentRepository;
    private final AttemptRepository attemptRepository;
    private final CertificateRepository certificateRepository;
    private final FilterPresetRepository filterPresetRepository;
    private final ReportRepository reportRepository;
    private final ObjectMapper objectMapper;

    /**
     * Filtra um Map removendo chaves e valores nulos para evitar problemas de serialização JSON
     */
    private <K, V> Map<K, V> filterNullKeysAndValues(Map<K, V> map) {
        return map.entrySet().stream()
            .filter(entry -> entry.getKey() != null && entry.getValue() != null)
            .collect(java.util.stream.Collectors.toMap(
                java.util.Map.Entry::getKey, 
                java.util.Map.Entry::getValue
            ));
    }

    @Override
    public SystemStatsResponse getSystemStats(DashboardFilterRequest filter) {
        LocalDate start = filter.getStartDate() != null ? filter.getStartDate() : LocalDate.now().minusMonths(1);
        LocalDate end = filter.getEndDate() != null ? filter.getEndDate() : LocalDate.now();
        
        long totalUsers = userRepository.count();
        long activeUsers = userRepository.countActiveUsers();
        long totalCertifications = certificationRepository.count();
        long totalExams = examSessionRepository.countByDateBetween(start, end);
        long passedExams = attemptRepository.countPassedAttemptsByDateBetween(start, end);
        long failedExams = attemptRepository.countFailedAttemptsByDateBetween(start, end);
        double passRate = totalExams > 0 ? (double) passedExams / totalExams * 100 : 0;
        long certificatesIssued = certificateRepository.countByIssueDateBetween(start, end);
        long pendingApplications = examAssignmentRepository.countPendingApplications();
        BigDecimal revenueThisMonth = examAssignmentRepository.calculateRevenueByDateBetween(
                LocalDate.now().withDayOfMonth(1), 
                LocalDate.now().plusMonths(1).withDayOfMonth(1).minusDays(1));
        BigDecimal revenueTotal = examAssignmentRepository.calculateTotalRevenue();
        
        return SystemStatsResponse.builder()
                .totalUsers(totalUsers)
                .activeUsers(activeUsers)
                .totalCertifications(totalCertifications)
                .totalExams(totalExams)
                .passedExams(passedExams)
                .failedExams(failedExams)
                .passRate(passRate)
                .certificatesIssued(certificatesIssued)
                .pendingApplications(pendingApplications)
                .revenueThisMonth(revenueThisMonth)
                .revenueTotal(revenueTotal)
                .build();
    }

    @Override
    public UserStatsResponse getUserStats(DashboardFilterRequest filter) {
        LocalDate start = filter.getStartDate() != null ? filter.getStartDate() : LocalDate.now().minusMonths(1);
        LocalDate end = filter.getEndDate() != null ? filter.getEndDate() : LocalDate.now();
        
        // Converter LocalDate para Instant para uso nas queries
        Instant startInstant = start.atStartOfDay().atZone(java.time.ZoneId.systemDefault()).toInstant();
        Instant endInstant = end.plusDays(1).atStartOfDay().atZone(java.time.ZoneId.systemDefault()).toInstant();
        
        long totalUsers = userRepository.count();
        long activeUsers = userRepository.countActiveUsers();
        long newUsersThisMonth = userRepository.countByRegistrationDateBetween(startInstant, endInstant);
        Map<String, Long> usersByCountry = convertUsersByCountry(userRepository.countUsersByCountry());
        Map<LocalDate, Long> registrationsByDate = convertRegistrationsByDate(userRepository.findRegistrationsByDateBetween(startInstant, endInstant));
            
        long verifiedUsers = userRepository.countVerifiedUsers();
        long unverifiedUsers = totalUsers - verifiedUsers;
        double verificationRate = totalUsers > 0 ? (double) verifiedUsers / totalUsers * 100 : 0;
        long totalAdmins = userRepository.countAdminUsers();
        
        return new UserStatsResponse(
                totalUsers,
                activeUsers,
                newUsersThisMonth,
                usersByCountry,
                registrationsByDate,
                verifiedUsers,
                unverifiedUsers,
                verificationRate,
                totalAdmins
        );
    }

    @Override
    public ExamStatsResponse getExamStats(DashboardFilterRequest filter) {
        LocalDate start = filter.getStartDate() != null ? filter.getStartDate() : LocalDate.now().minusMonths(1);
        LocalDate end = filter.getEndDate() != null ? filter.getEndDate() : LocalDate.now();
        
        long totalExams = examSessionRepository.countByDateBetween(start, end);
        long passedExams = attemptRepository.countPassedAttemptsByDateBetween(start, end);
        long failedExams = attemptRepository.countFailedAttemptsByDateBetween(start, end);
        double passRate = totalExams > 0 ? (double) passedExams / totalExams * 100 : 0;
        Map<LocalDate, Long> examsByDate = filterNullKeysAndValues(examSessionRepository.countExamsByDateBetween(start, end));
        Map<String, Long> examsByCertification = filterNullKeysAndValues(examSessionRepository.countExamsByCertification());
        double averageScore = attemptRepository.calculateAverageScoreByDateBetween(start, end);
        Map<String, Double> passRateByDomain = filterNullKeysAndValues(attemptRepository.calculatePassRateByDomain());
        long pendingApplications = examAssignmentRepository.countPendingApplications();
        
        return ExamStatsResponse.builder()
                .totalExams(totalExams)
                .passedExams(passedExams)
                .failedExams(failedExams)
                .passRate(passRate)
                .examsByDate(examsByDate)
                .examsByCertification(examsByCertification)
                .averageScore(averageScore)
                .passRateByDomain(passRateByDomain)
                .pendingApplications(pendingApplications)
                .build();
    }

    @Override
    public CertificateStatsResponse getCertificateStats(DashboardFilterRequest filter) {
        LocalDate start = filter.getStartDate() != null ? filter.getStartDate() : LocalDate.now().minusMonths(1);
        LocalDate end = filter.getEndDate() != null ? filter.getEndDate() : LocalDate.now();
        
        long certificatesIssued = certificateRepository.countByIssueDateBetween(start, end);
        long certificatesActive = certificateRepository.countActiveCertificates();
        long certificatesExpired = certificateRepository.countExpiredCertificates();
        long certificatesRevoked = certificateRepository.countRevokedCertificates();
        Map<LocalDate, Long> certificatesByDate = filterNullKeysAndValues(certificateRepository.countCertificatesByIssueDateBetween(start, end));
        Map<String, Long> certificatesByCertification = filterNullKeysAndValues(certificateRepository.countCertificatesByCertification());
        Map<String, Long> certificatesByLevel = filterNullKeysAndValues(certificateRepository.countCertificatesByLevel());
        
        return CertificateStatsResponse.builder()
                .certificatesIssued(certificatesIssued)
                .certificatesActive(certificatesActive)
                .certificatesExpired(certificatesExpired)
                .certificatesRevoked(certificatesRevoked)
                .certificatesByDate(certificatesByDate)
                .certificatesByCertification(certificatesByCertification)
                .certificatesByLevel(certificatesByLevel)
                .build();
    }

    @Override
    public FinancialStatsResponse getFinancialStats(DashboardFilterRequest filter) {
        LocalDate start = filter.getStartDate() != null ? filter.getStartDate() : LocalDate.now().minusMonths(1);
        LocalDate end = filter.getEndDate() != null ? filter.getEndDate() : LocalDate.now();
        LocalDate firstDayThisMonth = LocalDate.now().withDayOfMonth(1);
        LocalDate lastDayThisMonth = LocalDate.now().plusMonths(1).withDayOfMonth(1).minusDays(1);
        LocalDate firstDayLastMonth = LocalDate.now().minusMonths(1).withDayOfMonth(1);
        LocalDate lastDayLastMonth = LocalDate.now().withDayOfMonth(1).minusDays(1);
        
        BigDecimal revenueTotal = examAssignmentRepository.calculateTotalRevenue();
        BigDecimal revenueThisMonth = examAssignmentRepository.calculateRevenueByDateBetween(
                firstDayThisMonth, lastDayThisMonth);
        BigDecimal revenueLastMonth = examAssignmentRepository.calculateRevenueByDateBetween(
                firstDayLastMonth, lastDayLastMonth);
        double growthRate = revenueLastMonth.doubleValue() > 0 ? 
                (revenueThisMonth.subtract(revenueLastMonth).doubleValue() / revenueLastMonth.doubleValue() * 100) : 
                (revenueThisMonth.compareTo(BigDecimal.ZERO) > 0 ? 100 : 0);
        
        Map<LocalDate, BigDecimal> revenueByDate = filterNullKeysAndValues(examAssignmentRepository.calculateRevenueByDateMap(start, end));
        Map<String, BigDecimal> revenueByCertification = filterNullKeysAndValues(examAssignmentRepository.calculateRevenueByCertification());
        Map<String, BigDecimal> revenueByPaymentMethod = filterNullKeysAndValues(examAssignmentRepository.calculateRevenueByPaymentMethod());
        long pendingPayments = examAssignmentRepository.countPendingPayments();
        BigDecimal pendingAmount = examAssignmentRepository.calculatePendingPaymentsAmount();
        
        return FinancialStatsResponse.builder()
                .revenueTotal(revenueTotal)
                .revenueThisMonth(revenueThisMonth)
                .revenueLastMonth(revenueLastMonth)
                .growthRate(growthRate)
                .revenueByDate(revenueByDate)
                .revenueByCertification(revenueByCertification)
                .revenueByPaymentMethod(revenueByPaymentMethod)
                .pendingPayments(pendingPayments)
                .pendingAmount(pendingAmount)
                .build();
    }

    @Override
    public ChartDataResponse getCertificatesByMonthChart(DashboardFilterRequest filter) {
        LocalDate start = filter.getStartDate() != null ? filter.getStartDate() : LocalDate.now().minusMonths(12);
        LocalDate end = filter.getEndDate() != null ? filter.getEndDate() : LocalDate.now();
        
        Map<String, Long> certificatesByMonth = filterNullKeysAndValues(certificateRepository.countCertificatesByMonthBetween(start, end));
        List<String> labels = new ArrayList<>(certificatesByMonth.keySet());
        List<BigDecimal> values = certificatesByMonth.values().stream()
                .map(val -> BigDecimal.valueOf(val))
                .collect(Collectors.toList());
        
        return ChartDataResponse.builder()
                .labels(labels)
                .values(values)
                .title("Certificados Emitidos por Mês")
                .unit("certificados")
                .build();
    }

    @Override
    public ChartDataResponse getRevenueByMonthChart(DashboardFilterRequest filter) {
        LocalDate start = filter.getStartDate() != null ? filter.getStartDate() : LocalDate.now().minusMonths(12);
        LocalDate end = filter.getEndDate() != null ? filter.getEndDate() : LocalDate.now();
        
        Map<String, BigDecimal> revenueByMonth = filterNullKeysAndValues(examAssignmentRepository.calculateRevenueByMonthBetween(start, end));
        List<String> labels = new ArrayList<>(revenueByMonth.keySet());
        List<BigDecimal> values = new ArrayList<>(revenueByMonth.values());
        
        return ChartDataResponse.builder()
                .labels(labels)
                .values(values)
                .title("Receita por Mês")
                .unit("$")
                .build();
    }

    @Override
    public ChartDataResponse getPassRateByDomainChart(DashboardFilterRequest filter) {
        Map<String, Double> passRateByDomain = filterNullKeysAndValues(attemptRepository.calculatePassRateByDomain());
        List<String> labels = new ArrayList<>(passRateByDomain.keySet());
        List<BigDecimal> values = passRateByDomain.values().stream()
                .map(val -> BigDecimal.valueOf(val))
                .collect(Collectors.toList());
        
        return ChartDataResponse.builder()
                .labels(labels)
                .values(values)
                .title("Taxa de Aprovação por Domínio")
                .unit("%")
                .build();
    }

    @Override
    public FilterPresetResponse createFilterPreset(FilterPresetRequest presetRequest) {
        FilterPreset preset = new FilterPreset();
        preset.setName(presetRequest.getName());
        preset.setDescription(presetRequest.getDescription());
        try {
            preset.setFilterParams(objectMapper.writeValueAsString(presetRequest.getFilter()));
        } catch (Exception e) {
            log.error("Error serializing filter params", e);
            preset.setFilterParams("{}");
        }
        preset.setDefault(presetRequest.isDefault());
        preset.setCreatedAt(LocalDateTime.now());
        preset.setUpdatedAt(LocalDateTime.now());
        
        // If this preset is default, unset other defaults
        if (presetRequest.isDefault()) {
            filterPresetRepository.unsetAllDefaultPresets();
        }
        
        FilterPreset savedPreset = filterPresetRepository.save(preset);
        return mapToFilterPresetResponse(savedPreset);
    }

    @Override
    public List<FilterPresetResponse> getAllFilterPresets() {
        return filterPresetRepository.findAll().stream()
                .map(this::mapToFilterPresetResponse)
                .collect(Collectors.toList());
    }

    @Override
    public FilterPresetResponse getFilterPreset(String presetId) {
        FilterPreset preset = filterPresetRepository.findById(presetId)
                .orElseThrow(() -> new ResourceNotFoundException("Preset não encontrado com ID: " + presetId));
        return mapToFilterPresetResponse(preset);
    }

    @Override
    public FilterPresetResponse updateFilterPreset(String presetId, FilterPresetRequest presetRequest) {
        FilterPreset preset = filterPresetRepository.findById(presetId)
                .orElseThrow(() -> new ResourceNotFoundException("Preset não encontrado com ID: " + presetId));
        
        preset.setName(presetRequest.getName());
        preset.setDescription(presetRequest.getDescription());
        try {
            preset.setFilterParams(objectMapper.writeValueAsString(presetRequest.getFilter()));
        } catch (Exception e) {
            log.error("Error serializing filter params", e);
        }
        preset.setDefault(presetRequest.isDefault());
        preset.setUpdatedAt(LocalDateTime.now());
        
        // If this preset is default, unset other defaults
        if (presetRequest.isDefault()) {
            filterPresetRepository.unsetAllDefaultPresets();
            preset.setDefault(true);
        }
        
        FilterPreset savedPreset = filterPresetRepository.save(preset);
        return mapToFilterPresetResponse(savedPreset);
    }

    @Override
    public void deleteFilterPreset(String presetId) {
        FilterPreset preset = filterPresetRepository.findById(presetId)
                .orElseThrow(() -> new ResourceNotFoundException("Preset não encontrado com ID: " + presetId));
        filterPresetRepository.delete(preset);
    }

    @Override
    @Async
    public ReportResponse generateReport(ReportRequest reportRequest) {
        Report report = new Report();
        report.setName(reportRequest.getName());
        report.setReportType(reportRequest.getReportType());
        report.setFormat(reportRequest.getFormat());
        report.setStatus("PENDING");
        try {
            report.setFilterParams(objectMapper.writeValueAsString(reportRequest.getFilter()));
        } catch (Exception e) {
            log.error("Error serializing filter params", e);
            report.setFilterParams("{}");
        }
        report.setScheduleRecurring(reportRequest.isScheduleRecurring());
        report.setSchedule(reportRequest.getSchedule());
        report.setCreatedAt(LocalDateTime.now());
        
        Report savedReport = reportRepository.save(report);
        
        // Simulate report generation in a separate thread
        new Thread(() -> {
            try {
                // Simulate report generation time
                Thread.sleep(5000);
                
                savedReport.setStatus("COMPLETED");
                savedReport.setCompletedAt(LocalDateTime.now());
                savedReport.setDownloadUrl("/api/admin/reports/" + savedReport.getId() + "/download");
                reportRepository.save(savedReport);
            } catch (InterruptedException e) {
                log.error("Error generating report", e);
                savedReport.setStatus("FAILED");
                reportRepository.save(savedReport);
            }
        }).start();
        
        return mapToReportResponse(savedReport);
    }

    @Override
    public List<ReportResponse> getAllReports() {
        return reportRepository.findAll().stream()
                .map(this::mapToReportResponse)
                .collect(Collectors.toList());
    }

    @Override
    public ReportResponse getReport(String reportId) {
        Report report = reportRepository.findById(reportId)
                .orElseThrow(() -> new ResourceNotFoundException("Relatório não encontrado com ID: " + reportId));
        return mapToReportResponse(report);
    }

    @Override
    public void cancelReport(String reportId) {
        Report report = reportRepository.findById(reportId)
                .orElseThrow(() -> new ResourceNotFoundException("Relatório não encontrado com ID: " + reportId));
        
        if ("PENDING".equals(report.getStatus())) {
            report.setStatus("CANCELED");
            reportRepository.save(report);
        } else {
            throw new IllegalStateException("Relatório não pode ser cancelado no status: " + report.getStatus());
        }
    }
    
    /**
     * Converte resultado da query de registros por data em Map<LocalDate, Long>
     * @param queryResults Lista de arrays com [Date, Count]
     * @return Mapa com LocalDate como chave e contagem como valor
     */
    private Map<LocalDate, Long> convertRegistrationsByDate(List<Object[]> queryResults) {
        if (queryResults == null || queryResults.isEmpty()) {
            return Map.of(); // Retorna mapa vazio
        }
        
        return queryResults.stream()
                .filter(result -> result != null && result.length >= 2 && result[0] != null && result[1] != null)
                .collect(Collectors.toMap(
                        result -> {
                            // Converter o primeiro elemento (data) para LocalDate
                            Object dateObj = result[0];
                            if (dateObj instanceof java.sql.Date) {
                                return ((java.sql.Date) dateObj).toLocalDate();
                            } else if (dateObj instanceof LocalDate) {
                                return (LocalDate) dateObj;
                            } else if (dateObj instanceof String) {
                                return LocalDate.parse((String) dateObj);
                            } else if (dateObj instanceof java.sql.Timestamp) {
                                return ((java.sql.Timestamp) dateObj).toLocalDateTime().toLocalDate();
                            } else {
                                // Log do erro e usar data padrão
                                log.warn("Tipo de data não suportado na conversão: {} - {}", dateObj.getClass(), dateObj);
                                return LocalDate.now();
                            }
                        },
                        result -> {
                            // Converter o segundo elemento (contagem) para Long
                            Object countObj = result[1];
                            if (countObj instanceof Number) {
                                return ((Number) countObj).longValue();
                            } else {
                                log.warn("Tipo de contagem não suportado na conversão: {} - {}", countObj.getClass(), countObj);
                                return 0L;
                            }
                        },
                        (existing, replacement) -> existing + replacement // Somar contagens duplicadas se houver
                ));
    }
    
    /**
     * Mapeia um FilterPreset para FilterPresetResponse
     * @param preset O preset para mapear
     * @return A resposta DTO
     */
    private FilterPresetResponse mapToFilterPresetResponse(FilterPreset preset) {
        DashboardFilterRequest filter;
        try {
            filter = objectMapper.readValue(preset.getFilterParams(), DashboardFilterRequest.class);
        } catch (Exception e) {
            log.error("Error deserializing filter params", e);
            filter = new DashboardFilterRequest();
        }
        
        return FilterPresetResponse.builder()
                .id(preset.getId())
                .name(preset.getName())
                .description(preset.getDescription())
                .filter(filter)
                .isDefault(preset.isDefault())
                .createdAt(preset.getCreatedAt())
                .updatedAt(preset.getUpdatedAt())
                .build();
    }
    
    /**
     * Converte uma lista de arrays de objetos em um mapa de países por contagem de usuários
     */
    private Map<String, Long> convertUsersByCountry(List<Object[]> results) {
        return results.stream()
            .filter(result -> result != null && result.length >= 2)
            .filter(result -> result[0] != null && result[1] != null)
            .collect(Collectors.toMap(
                result -> (String) result[0],
                result -> ((Number) result[1]).longValue()
            ));
    }
    
    /**
     * Mapeia um Report para ReportResponse
     * @param report O relatório para mapear
     * @return A resposta DTO
     */
    private ReportResponse mapToReportResponse(Report report) {
        return ReportResponse.builder()
                .id(report.getId())
                .name(report.getName())
                .reportType(report.getReportType())
                .format(report.getFormat())
                .status(report.getStatus())
                .downloadUrl(report.getDownloadUrl())
                .createdAt(report.getCreatedAt())
                .completedAt(report.getCompletedAt())
                .build();
    }
}