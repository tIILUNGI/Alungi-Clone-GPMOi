package com.example.portal.admin.dto;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO para resposta de relatório
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ReportResponse {
    private String id;
    private String name;
    private String reportType;
    private String format;
    private String status;
    private String downloadUrl;
    private LocalDateTime createdAt;
    private LocalDateTime completedAt;
}