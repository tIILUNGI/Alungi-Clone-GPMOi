package com.example.portal.user.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO para resposta da visão geral do dashboard do usuário
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Visão geral do dashboard do usuário")
public class DashboardOverviewResponse {
    
    @Schema(description = "Nome de exibição do usuário", example = "João Silva")
    private String displayName;
    
    @Schema(description = "URL do avatar do usuário")
    private String avatarUrl;
    
    @Schema(description = "Número de notificações não lidas", example = "5")
    private Long unreadNotifications;
    
    @Schema(description = "Número de certificações ativas", example = "3")
    private Integer activeCertifications;
    
    @Schema(description = "Número de certificados obtidos", example = "2")
    private Integer earnedCertificates;
    
    @Schema(description = "Informações do próximo evento importante")
    private NextEventInfo nextEvent;
}