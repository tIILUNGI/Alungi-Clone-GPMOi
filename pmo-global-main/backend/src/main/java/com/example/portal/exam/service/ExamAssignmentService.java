package com.example.portal.exam.service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

import com.example.portal.exam.ApplicationType;
import com.example.portal.exam.ExamAssignmentStatus;
import com.example.portal.exam.PaymentStatus;
import com.example.portal.exam.dto.ExamApplicationRequest;
import com.example.portal.exam.dto.ExamApplicationResponse;
import com.example.portal.exam.dto.ExamApplicationSearchRequest;
import com.example.portal.exam.dto.ExamApplicationSearchResponse;
import com.example.portal.exam.dto.ExamApplicationSummaryResponse;
import com.example.portal.exam.dto.ScheduleExamRequest;
import com.example.portal.exam.dto.ScheduleExamResponse;

/**
 * Interface para o serviço de gerenciamento de atribuições de exame
 */
public interface ExamAssignmentService {

    /**
     * Processa uma solicitação de exame feita por um usuário
     * @param request DTO com dados da solicitação
     * @param userId ID do usuário solicitante
     * @return DTO com dados da solicitação processada
     */
    ExamApplicationResponse applyForExam(ExamApplicationRequest request, String userId);
    
    /**
     * Cancela uma solicitação de exame
     * @param assignmentId ID da atribuição
     * @param reason Motivo do cancelamento
     */
    void cancelApplication(String assignmentId, String reason);
    
    /**
     * Atualiza o status de pagamento de uma solicitação
     * @param assignmentId ID da atribuição
     * @param paymentStatus Novo status de pagamento
     * @param paymentReference Referência do pagamento
     * @param amount Valor pago
     * @return DTO com dados atualizados
     */
    ExamApplicationResponse updatePaymentStatus(String assignmentId, 
                                               PaymentStatus paymentStatus,
                                               String paymentReference, 
                                               BigDecimal amount);
    
    /**
     * Aprova uma solicitação de exame
     * @param assignmentId ID da atribuição
     * @param comments Comentários da aprovação (opcional)
     * @param approvedBy ID do usuário que aprovou
     * @return DTO com dados atualizados
     */
    ExamApplicationResponse approveApplication(String assignmentId, String comments, String approvedBy);
    
    /**
     * Rejeita uma solicitação de exame
     * @param assignmentId ID da atribuição
     * @param reason Motivo da rejeição
     * @param rejectedBy ID do usuário que rejeitou
     * @return DTO com dados atualizados
     */
    ExamApplicationResponse rejectApplication(String assignmentId, String reason, String rejectedBy);
    
    /**
     * Confirma o pagamento e concede acesso final ao usuário
     * Move status para PAYMENT_CONFIRMED e permite agendamento de exame
     * @param assignmentId ID da atribuição
     * @param grantedBy ID do admin que concedeu
     * @param comments Comentários sobre a concessão (opcional)
     * @return DTO com dados atualizados
     */
    ExamApplicationResponse grantAccess(String assignmentId, String grantedBy, String comments);
    
    /**
     * Agenda um exame para uma candidatura aprovada e paga
     * Cria ou associa uma sessão de exame na data especificada
     * @param request DTO com dados do agendamento
     * @param userId ID do usuário solicitante
     * @return DTO com dados da sessão agendada
     */
    ScheduleExamResponse scheduleExam(ScheduleExamRequest request, String userId);
    
    /**
     * Cancela a sessão agendada de uma candidatura
     * Apenas o candidato pode cancelar sua própria sessão e apenas se estiver no status SCHEDULED
     * @param applicationId ID da candidatura
     * @param reason Motivo do cancelamento (opcional)
     * @param userId ID do usuário solicitante
     */
    void cancelScheduledSession(String applicationId, String reason, String userId);
    
    /**
     * Busca uma solicitação por ID
     * @param assignmentId ID da atribuição
     * @return DTO com dados completos da solicitação
     */
    ExamApplicationResponse getApplicationById(String assignmentId);
    
    /**
     * Busca solicitações por usuário
     * @param userId ID do usuário
     * @param page Número da página
     * @param size Tamanho da página
     * @return Resultado paginado com solicitações do usuário
     */
    ExamApplicationSearchResponse getUserApplications(String userId, int page, int size);
    
    /**
     * Busca solicitações por status
     * @param status Status da solicitação
     * @param page Número da página
     * @param size Tamanho da página
     * @return Resultado paginado com solicitações no status especificado
     */
    ExamApplicationSearchResponse getApplicationsByStatus(ExamAssignmentStatus status, int page, int size);
    
    /**
     * Busca solicitações por status de pagamento
     * @param paymentStatus Status de pagamento
     * @param page Número da página
     * @param size Tamanho da página
     * @return Resultado paginado com solicitações no status de pagamento especificado
     */
    ExamApplicationSearchResponse getApplicationsByPaymentStatus(PaymentStatus paymentStatus, int page, int size);
    
    /**
     * Busca solicitações por sessão de exame
     * @param sessionId ID da sessão
     * @param page Número da página
     * @param size Tamanho da página
     * @return Resultado paginado com solicitações para a sessão especificada
     */
    ExamApplicationSearchResponse getApplicationsBySession(String sessionId, int page, int size);
    
    /**
     * Busca todas as solicitações do usuário atual
     * @param userId ID do usuário
     * @return Lista de solicitações do usuário
     */
    List<ExamApplicationSummaryResponse> getCurrentUserApplications(String userId);
    
    /**
     * Pesquisa solicitações com filtros e paginação
     * @param request DTO com filtros para a pesquisa
     * @return Resultado paginado com solicitações
     */
    ExamApplicationSearchResponse searchApplications(ExamApplicationSearchRequest request);
    
    /**
     * Verifica se o usuário tem permissão para realizar um exame
     * @param userId ID do usuário
     * @param certificationId ID da certificação
     * @return true se o usuário tem permissão, false caso contrário
     */
    boolean canUserTakeExam(String userId, String certificationId);
    
    /**
     * Atualiza o status de solicitações expiradas
     * Método para ser executado por um job agendado
     * @return Número de solicitações atualizadas
     */
    int processExpiredApplications();
    
    /**
     * Obtém estatísticas de receita entre datas
     * @param startDate Data inicial
     * @param endDate Data final
     * @return Mapa com estatísticas de receita por data
     */
    Map<LocalDate, BigDecimal> getRevenueStatsByDateBetween(LocalDate startDate, LocalDate endDate);
    
    /**
     * Obtém estatísticas de receita por mês
     * @param year Ano para análise
     * @return Mapa com estatísticas de receita por mês
     */
    Map<String, BigDecimal> getRevenueStatsByMonth(int year);
    
    /**
     * Obtém estatísticas de receita por certificação
     * @return Mapa com estatísticas de receita por certificação
     */
    Map<String, BigDecimal> getRevenueStatsByCertification();
    
    /**
     * Obtém estatísticas de receita por tipo de aplicação
     * @return Mapa com estatísticas de receita por tipo de aplicação
     */
    Map<ApplicationType, BigDecimal> getRevenueStatsByApplicationType();
    
        /**
     * Obtém resumo financeiro atual
     * @return Mapa com resumo financeiro
     */
    Map<String, Object> getFinancialSummary();
    
    /**
     * Obtém certificações em progresso do usuário
     * @param userId ID do usuário
     * @return Lista de certificações em progresso
     */
    List<com.example.portal.exam.dto.UserCertificationProgressResponse> getUserCertificationsInProgress(String userId);
    
    /**
     * Obtém exames agendados do usuário
     * @param userId ID do usuário
     * @return Lista de exames agendados
     */
    List<com.example.portal.exam.dto.UserScheduledExamResponse> getUserScheduledExams(String userId);
    
    /**
     * Obtém candidaturas disponíveis para agendamento
     * @param userId ID do usuário
     * @return Lista de candidaturas com pagamento confirmado
     */
    List<com.example.portal.exam.dto.UserCertificationProgressResponse> getUserApplicationsReadyToSchedule(String userId);
}