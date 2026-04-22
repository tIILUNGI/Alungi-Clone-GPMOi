package com.example.portal.user.service;

import com.example.portal.user.dto.*;

/**
 * Interface para o serviço de dashboard do usuário candidato
 */
public interface UserDashboardService {

    /**
     * Obtém visão geral rápida do dashboard
     * 
     * @param userId ID do usuário
     * @return dados de visão geral do dashboard
     */
    DashboardOverviewResponse getDashboardOverview(String userId);

    /**
     * Obtém estatísticas detalhadas do usuário
     * 
     * @param userId ID do usuário
     * @return estatísticas do usuário
     */
    DashboardStatsResponse getUserStats(String userId);

    /**
     * Obtém progresso em certificações ativas
     * 
     * @param userId ID do usuário
     * @param limit número máximo de certificações a retornar
     * @return progresso em certificações
     */
    DashboardCertificationProgressResponse getCertificationsProgress(String userId, int limit);

    /**
     * Obtém atividades recentes do usuário
     * 
     * @param userId ID do usuário
     * @param limit número máximo de atividades a retornar
     * @return atividades recentes
     */
    DashboardRecentActivityResponse getRecentActivities(String userId, int limit);

    /**
     * Obtém próximos eventos e lembretes
     * 
     * @param userId ID do usuário
     * @param limit número máximo de eventos a retornar
     * @return próximos eventos
     */
    DashboardUpcomingResponse getUpcomingEvents(String userId, int limit);
}