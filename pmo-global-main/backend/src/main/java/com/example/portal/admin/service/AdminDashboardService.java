package com.example.portal.admin.service;

import java.util.List;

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

/**
 * Serviço para operações administrativas de dashboard
 */
public interface AdminDashboardService {

    /**
     * Obtém estatísticas gerais do sistema
     * @param filter Filtro de dashboard
     * @return Estatísticas do sistema
     */
    SystemStatsResponse getSystemStats(DashboardFilterRequest filter);
    
    /**
     * Obtém estatísticas de usuários
     * @param filter Filtro de dashboard
     * @return Estatísticas de usuários
     */
    UserStatsResponse getUserStats(DashboardFilterRequest filter);
    
    /**
     * Obtém estatísticas de exames
     * @param filter Filtro de dashboard
     * @return Estatísticas de exames
     */
    ExamStatsResponse getExamStats(DashboardFilterRequest filter);
    
    /**
     * Obtém estatísticas de certificados
     * @param filter Filtro de dashboard
     * @return Estatísticas de certificados
     */
    CertificateStatsResponse getCertificateStats(DashboardFilterRequest filter);
    
    /**
     * Obtém estatísticas financeiras
     * @param filter Filtro de dashboard
     * @return Estatísticas financeiras
     */
    FinancialStatsResponse getFinancialStats(DashboardFilterRequest filter);
    
    /**
     * Obtém dados para gráfico de certificados emitidos por mês
     * @param filter Filtro de dashboard
     * @return Dados do gráfico
     */
    ChartDataResponse getCertificatesByMonthChart(DashboardFilterRequest filter);
    
    /**
     * Obtém dados para gráfico de receita por mês
     * @param filter Filtro de dashboard
     * @return Dados do gráfico
     */
    ChartDataResponse getRevenueByMonthChart(DashboardFilterRequest filter);
    
    /**
     * Obtém dados para gráfico de taxa de aprovação por domínio
     * @param filter Filtro de dashboard
     * @return Dados do gráfico
     */
    ChartDataResponse getPassRateByDomainChart(DashboardFilterRequest filter);
    
    /**
     * Cria um preset de filtro
     * @param presetRequest Requisição de preset
     * @return Preset criado
     */
    FilterPresetResponse createFilterPreset(FilterPresetRequest presetRequest);
    
    /**
     * Obtém todos os presets de filtro
     * @return Lista de presets
     */
    List<FilterPresetResponse> getAllFilterPresets();
    
    /**
     * Obtém um preset de filtro por ID
     * @param presetId ID do preset
     * @return Preset encontrado
     */
    FilterPresetResponse getFilterPreset(String presetId);
    
    /**
     * Atualiza um preset de filtro
     * @param presetId ID do preset
     * @param presetRequest Requisição de preset
     * @return Preset atualizado
     */
    FilterPresetResponse updateFilterPreset(String presetId, FilterPresetRequest presetRequest);
    
    /**
     * Remove um preset de filtro
     * @param presetId ID do preset
     */
    void deleteFilterPreset(String presetId);
    
    /**
     * Gera um relatório
     * @param reportRequest Requisição de relatório
     * @return Resposta de relatório
     */
    ReportResponse generateReport(ReportRequest reportRequest);
    
    /**
     * Obtém todos os relatórios
     * @return Lista de relatórios
     */
    List<ReportResponse> getAllReports();
    
    /**
     * Obtém um relatório por ID
     * @param reportId ID do relatório
     * @return Relatório encontrado
     */
    ReportResponse getReport(String reportId);
    
    /**
     * Cancela um relatório
     * @param reportId ID do relatório
     */
    void cancelReport(String reportId);
}