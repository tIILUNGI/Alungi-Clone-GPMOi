package com.example.portal.admin.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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
import com.example.portal.admin.service.AdminDashboardService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

/**
 * Controller para operações administrativas de dashboard
 */
@RestController
@RequestMapping("/api/admin/dashboard")
@PreAuthorize("hasRole('ADMIN')")
@RequiredArgsConstructor
@Tag(name = "Admin - Dashboard", description = "Operações administrativas de dashboard")
public class AdminDashboardController {

    private final AdminDashboardService adminDashboardService;

    @Operation(summary = "Obtém estatísticas gerais do sistema")
    @PostMapping("/stats/system")
    public ResponseEntity<SystemStatsResponse> getSystemStats(@RequestBody(required = false) DashboardFilterRequest filter) {
        if (filter == null) {
            filter = new DashboardFilterRequest();
        }
        return ResponseEntity.ok(adminDashboardService.getSystemStats(filter));
    }

    @Operation(summary = "Obtém estatísticas de usuários")
    @PostMapping("/stats/users")
    public ResponseEntity<UserStatsResponse> getUserStats(@RequestBody(required = false) DashboardFilterRequest filter) {
        if (filter == null) {
            filter = new DashboardFilterRequest();
        }
        return ResponseEntity.ok(adminDashboardService.getUserStats(filter));
    }

    @Operation(summary = "Obtém estatísticas de exames")
    @PostMapping("/stats/exams")
    public ResponseEntity<ExamStatsResponse> getExamStats(@RequestBody(required = false) DashboardFilterRequest filter) {
        if (filter == null) {
            filter = new DashboardFilterRequest();
        }
        return ResponseEntity.ok(adminDashboardService.getExamStats(filter));
    }

    @Operation(summary = "Obtém estatísticas de certificados")
    @PostMapping("/stats/certificates")
    public ResponseEntity<CertificateStatsResponse> getCertificateStats(@RequestBody(required = false) DashboardFilterRequest filter) {
        if (filter == null) {
            filter = new DashboardFilterRequest();
        }
        return ResponseEntity.ok(adminDashboardService.getCertificateStats(filter));
    }

    @Operation(summary = "Obtém estatísticas financeiras")
    @PostMapping("/stats/financial")
    public ResponseEntity<FinancialStatsResponse> getFinancialStats(@RequestBody(required = false) DashboardFilterRequest filter) {
        if (filter == null) {
            filter = new DashboardFilterRequest();
        }
        return ResponseEntity.ok(adminDashboardService.getFinancialStats(filter));
    }

    @Operation(summary = "Obtém dados para gráfico de certificados por mês")
    @PostMapping("/charts/certificates-by-month")
    public ResponseEntity<ChartDataResponse> getCertificatesByMonthChart(@RequestBody(required = false) DashboardFilterRequest filter) {
        if (filter == null) {
            filter = new DashboardFilterRequest();
        }
        return ResponseEntity.ok(adminDashboardService.getCertificatesByMonthChart(filter));
    }

    @Operation(summary = "Obtém dados para gráfico de receita por mês")
    @PostMapping("/charts/revenue-by-month")
    public ResponseEntity<ChartDataResponse> getRevenueByMonthChart(@RequestBody(required = false) DashboardFilterRequest filter) {
        if (filter == null) {
            filter = new DashboardFilterRequest();
        }
        return ResponseEntity.ok(adminDashboardService.getRevenueByMonthChart(filter));
    }

    @Operation(summary = "Obtém dados para gráfico de taxa de aprovação por domínio")
    @PostMapping("/charts/pass-rate-by-domain")
    public ResponseEntity<ChartDataResponse> getPassRateByDomainChart(@RequestBody(required = false) DashboardFilterRequest filter) {
        if (filter == null) {
            filter = new DashboardFilterRequest();
        }
        return ResponseEntity.ok(adminDashboardService.getPassRateByDomainChart(filter));
    }

    @Operation(summary = "Cria um preset de filtro")
    @PostMapping("/filter-presets")
    public ResponseEntity<FilterPresetResponse> createFilterPreset(@Valid @RequestBody FilterPresetRequest presetRequest) {
        return ResponseEntity.status(HttpStatus.CREATED).body(adminDashboardService.createFilterPreset(presetRequest));
    }

    @Operation(summary = "Obtém todos os presets de filtro")
    @GetMapping("/filter-presets")
    public ResponseEntity<List<FilterPresetResponse>> getAllFilterPresets() {
        return ResponseEntity.ok(adminDashboardService.getAllFilterPresets());
    }

    @Operation(summary = "Obtém um preset de filtro por ID")
    @GetMapping("/filter-presets/{presetId}")
    public ResponseEntity<FilterPresetResponse> getFilterPreset(@PathVariable String presetId) {
        return ResponseEntity.ok(adminDashboardService.getFilterPreset(presetId));
    }

    @Operation(summary = "Atualiza um preset de filtro")
    @PutMapping("/filter-presets/{presetId}")
    public ResponseEntity<FilterPresetResponse> updateFilterPreset(
            @PathVariable String presetId,
            @Valid @RequestBody FilterPresetRequest presetRequest) {
        return ResponseEntity.ok(adminDashboardService.updateFilterPreset(presetId, presetRequest));
    }

    @Operation(summary = "Remove um preset de filtro")
    @DeleteMapping("/filter-presets/{presetId}")
    public ResponseEntity<Void> deleteFilterPreset(@PathVariable String presetId) {
        adminDashboardService.deleteFilterPreset(presetId);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Gera um relatório")
    @PostMapping("/reports")
    public ResponseEntity<ReportResponse> generateReport(@Valid @RequestBody ReportRequest reportRequest) {
        return ResponseEntity.status(HttpStatus.CREATED).body(adminDashboardService.generateReport(reportRequest));
    }

    @Operation(summary = "Obtém todos os relatórios")
    @GetMapping("/reports")
    public ResponseEntity<List<ReportResponse>> getAllReports() {
        return ResponseEntity.ok(adminDashboardService.getAllReports());
    }

    @Operation(summary = "Obtém um relatório por ID")
    @GetMapping("/reports/{reportId}")
    public ResponseEntity<ReportResponse> getReport(@PathVariable String reportId) {
        return ResponseEntity.ok(adminDashboardService.getReport(reportId));
    }

    @Operation(summary = "Cancela um relatório")
    @DeleteMapping("/reports/{reportId}/cancel")
    public ResponseEntity<Void> cancelReport(@PathVariable String reportId) {
        adminDashboardService.cancelReport(reportId);
        return ResponseEntity.noContent().build();
    }
}