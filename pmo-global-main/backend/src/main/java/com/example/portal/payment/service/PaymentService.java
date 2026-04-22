package com.example.portal.payment.service;

import com.example.portal.payment.dto.PaymentCreateRequest;
import com.example.portal.payment.dto.PaymentResponse;
import com.example.portal.payment.dto.PaymentSessionResponse;
import com.example.portal.payment.dto.PaymentUpdateRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Interface para o serviço de gerenciamento de pagamentos
 */
public interface PaymentService {

    /**
     * Cria uma nova sessão de pagamento
     * 
     * @param request Dados do pagamento
     * @return Resposta com dados da sessão de pagamento
     */
    PaymentSessionResponse createPaymentSession(PaymentCreateRequest request);
    
    /**
     * Atualiza o status de um pagamento
     * 
     * @param paymentId ID do pagamento
     * @param request Dados de atualização
     * @return Pagamento atualizado
     */
    PaymentResponse updatePaymentStatus(String paymentId, PaymentUpdateRequest request);
    
    /**
     * Processa um callback de pagamento do provedor
     * 
     * @param providerName Nome do provedor (stripe, paypal, etc.)
     * @param payload Payload do webhook
     * @return ID do pagamento processado
     */
    String processPaymentWebhook(String providerName, String payload);
    
    /**
     * Busca um pagamento pelo ID
     * 
     * @param paymentId ID do pagamento
     * @return Detalhes do pagamento
     */
    PaymentResponse getPaymentById(String paymentId);
    
    /**
     * Lista pagamentos de um usuário
     * 
     * @param userId ID do usuário
     * @param pageable Configurações de paginação
     * @return Página de pagamentos
     */
    Page<PaymentResponse> getUserPayments(String userId, Pageable pageable);
    
    /**
     * Lista todos os pagamentos (paginados)
     * 
     * @param pageable Configurações de paginação
     * @return Página de pagamentos
     */
    Page<PaymentResponse> getAllPayments(Pageable pageable);
    
    /**
     * Verifica o status de um pagamento no provedor
     * 
     * @param paymentId ID do pagamento
     * @return Pagamento atualizado
     */
    PaymentResponse checkPaymentStatus(String paymentId);
    
    /**
     * Verifica se existe um pagamento concluído para um item
     * 
     * @param referenceType Tipo de referência (ex: EXAM_ASSIGNMENT)
     * @param referenceId ID do item
     * @return true se existir pagamento concluído
     */
    boolean hasCompletedPayment(String referenceType, String referenceId);
}