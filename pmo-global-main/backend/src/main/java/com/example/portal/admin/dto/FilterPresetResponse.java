package com.example.portal.admin.dto;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO para resposta de preset de filtro
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FilterPresetResponse {
    private String id;
    private String name;
    private String description;
    private DashboardFilterRequest filter;
    private boolean isDefault;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}