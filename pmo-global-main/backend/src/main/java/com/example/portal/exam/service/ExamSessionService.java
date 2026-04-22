package com.example.portal.exam.service;

import com.example.portal.common.dto.PageResponse;
import com.example.portal.exam.ExamSessionStatus;
import com.example.portal.exam.dto.ExamSessionRequest;
import com.example.portal.exam.dto.ExamSessionResponse;
import com.example.portal.exam.dto.ExamSessionSummaryResponse;
import com.example.portal.exam.dto.SessionAssignmentRequest;
import com.example.portal.exam.dto.SessionAssignmentResponse;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

/**
 * Interface para o serviço de gestão de sessões de exame
 */
public interface ExamSessionService {

    /**
     * Cria uma nova sessão de exame
     * @param request DTO com dados da sessão
     * @return DTO com dados da sessão criada
     */
    ExamSessionResponse createSession(ExamSessionRequest request);
    
    /**
     * Atualiza uma sessão de exame existente
     * @param id ID da sessão
     * @param request DTO com dados atualizados
     * @return DTO com dados da sessão atualizada
     */
    ExamSessionResponse updateSession(String id, ExamSessionRequest request);
    
    /**
     * Busca uma sessão por ID
     * @param id ID da sessão
     * @return DTO com dados completos da sessão
     */
    ExamSessionResponse getSessionById(String id);

    /**
     * Lista todas as sessões com filtros avançados
     * @param status Status da sessão (opcional)
     * @param certificationId ID da certificação (opcional)
     * @param search Termo de busca (opcional)
     * @param page Número da página
     * @param size Tamanho da página
     * @return Resultado paginado com sessões
     */
    PageResponse<ExamSessionSummaryResponse> getAllSessions(
        ExamSessionStatus status,
        String certificationId,
        String search,
        int page,
        int size,
        String sortBy,
        String sortDirection);
    
    /**
     * Lista sessões por certificação
     * @param certificationId ID da certificação
     * @param page Número da página
     * @param size Tamanho da página
     * @return Resultado paginado com sessões
     */
    PageResponse<ExamSessionSummaryResponse> getSessionsByCertification(String certificationId, int page, int size);
    
    /**
     * Lista sessões por status
     * @param status Status da sessão
     * @param page Número da página
     * @param size Tamanho da página
     * @return Resultado paginado com sessões
     */
    PageResponse<ExamSessionSummaryResponse> getSessionsByStatus(ExamSessionStatus status, int page, int size);
    
    /**
     * Lista sessões on-demand ativas
     * @return Lista de sessões on-demand ativas
     */
    List<ExamSessionSummaryResponse> getActiveOnDemandSessions();
    
    /**
     * Lista sessões on-demand ativas por certificação
     * @param certificationId ID da certificação
     * @return Lista de sessões on-demand ativas para a certificação
     */
    List<ExamSessionSummaryResponse> getActiveOnDemandSessionsByCertification(String certificationId);
    
    /**
     * Lista sessões futuras
     * @return Lista de sessões agendadas para o futuro
     */
    List<ExamSessionSummaryResponse> getFutureSessions();
    
    /**
     * Cancela uma sessão
     * @param id ID da sessão
     * @param reason Motivo do cancelamento
     */
    void cancelSession(String id, String reason);
    
    /**
     * Fecha uma sessão (finaliza)
     * @param id ID da sessão
     */
    void closeSession(String id);

    /**
     * Obtém overview das sessões para dashboard
     * @return Map com dados de overview das sessões
     */
    Map<String, Object> getSessionsOverview();

    /**
     * Obtém estatísticas de sessões por status
     * @return Map com contadores por status
     */
    Map<String, Long> getExamStatsByStatus();

    /**
     * Cancela múltiplas sessões em lote
     * @param sessionIds IDs das sessões a serem canceladas
     * @param reason Motivo do cancelamento
     */
    void bulkCancelSessions(List<String> sessionIds, String reason);

    /**
     * Duplica uma sessão existente
     * @param id ID da sessão a ser duplicada
     * @return DTO com dados da nova sessão criada
     */
    ExamSessionResponse duplicateSession(String id);
    
    /**
     * Atribui usuários a uma sessão
     * @param request DTO com dados da atribuição
     * @return DTO com resultado da atribuição
     */
    SessionAssignmentResponse assignUsersToSession(SessionAssignmentRequest request);
    
    /**
     * Atualiza status de sessões expiradas
     * Método para ser executado por um job agendado
     */
    void updateExpiredSessions();
    
    /**
     * Obtém estatísticas de exames entre datas
     * @param startDate Data inicial
     * @param endDate Data final
     * @return Mapa com estatísticas por data
     */
    Map<LocalDate, Long> getExamStatsByDateBetween(LocalDate startDate, LocalDate endDate);
    
    /**
     * Obtém estatísticas de exames por certificação
     * @return Mapa com estatísticas por certificação
     */
    Map<String, Long> getExamStatsByCertification();
}