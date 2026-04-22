package com.example.portal.admin.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

/**
 * DTO para filtros de dashboard
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DashboardFilterRequest {
    private LocalDate startDate;
    private LocalDate endDate;
    private List<String> certificationIds;
    private List<String> countries;
    private String groupBy;
}