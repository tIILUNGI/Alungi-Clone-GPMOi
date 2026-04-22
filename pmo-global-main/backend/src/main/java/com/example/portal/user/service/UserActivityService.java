package com.example.portal.user.service;

import com.example.portal.user.UserActivityLog;
import com.example.portal.user.dto.UserActivityLogResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.time.Instant;
import java.util.List;

/**
 * Interface para serviço de logs de atividade
 */
public interface UserActivityService {

    /**
     * Registra uma atividade do usuário
     * 
     * @param userId ID do usuário
     * @param activityType Tipo de atividade
     * @param description Descrição da atividade
     * @param ipAddress Endereço IP
     * @param details Detalhes adicionais (opcional)
     * @return Log de atividade criado
     */
    UserActivityLogResponse logActivity(
        String userId,
        UserActivityLog.ActivityType activityType,
        String description,
        String ipAddress,
        String details
    );
    
    /**
     * Busca logs de atividade por usuário
     * 
     * @param userId ID do usuário
     * @param pageable Configurações de paginação
     * @return Página de logs
     */
    Page<UserActivityLogResponse> getUserActivityLogs(String userId, Pageable pageable);
    
    /**
     * Busca logs de atividade por tipo
     * 
     * @param activityType Tipo de atividade
     * @param pageable Configurações de paginação
     * @return Página de logs
     */
    Page<UserActivityLogResponse> getActivityLogsByType(UserActivityLog.ActivityType activityType, Pageable pageable);
    
    /**
     * Busca logs de atividade por período
     * 
     * @param startDate Data inicial
     * @param endDate Data final
     * @param pageable Configurações de paginação
     * @return Página de logs
     */
    Page<UserActivityLogResponse> getActivityLogsByDateRange(Instant startDate, Instant endDate, Pageable pageable);
    
    /**
     * Busca últimas atividades de um usuário
     * 
     * @param userId ID do usuário
     * @param limit Número máximo de registros
     * @return Lista de logs
     */
    List<UserActivityLogResponse> getRecentUserActivity(String userId, int limit);
}