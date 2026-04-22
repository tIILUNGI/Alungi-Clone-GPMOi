package com.example.portal.admin.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO para solicitação de relatório
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ReportRequest {
    @NotEmpty(message = "O nome do relatório não pode estar vazio")
    private String name;
    
    @NotNull(message = "O tipo de relatório não pode estar vazio")
    private String reportType;
    
    @NotNull(message = "Os parâmetros do filtro não podem estar vazios")
    private DashboardFilterRequest filter;
    
    @Pattern(regexp = "PDF|EXCEL|CSV", message = "O formato deve ser PDF, EXCEL ou CSV")
    private String format;
    
    private boolean scheduleRecurring;
    private String schedule; // Cron expression
}