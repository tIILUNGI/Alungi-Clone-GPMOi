package com.example.portal.payment.provider;

import com.example.portal.payment.dto.PaymentCreateRequest;
import com.example.portal.payment.dto.PaymentSessionResponse;
import com.example.portal.payment.dto.PaymentUpdateRequest;

/**
 * Interface para provedores de pagamento
 * Implementações concretas para cada gateway (Stripe, PayPal, etc.)
 */
public interface PaymentProvider {

    /**
     * Nome único do provedor
     */
    String getProviderName();
    
    /**
     * Cria uma sessão de pagamento no provedor
     * 
     * @param request Dados do pagamento
     * @param paymentId ID interno do pagamento
     * @return Resposta com dados da sessão
     */
    PaymentSessionResponse createPaymentSession(PaymentCreateRequest request, String paymentId);
    
    /**
     * Verifica o status de um pagamento no provedor
     * 
     * @param externalPaymentId ID do pagamento no provedor
     * @return Dados atualizados do pagamento
     */
    PaymentUpdateRequest checkPaymentStatus(String externalPaymentId);
    
    /**
     * Processa um webhook recebido do provedor
     * 
     * @param payload Payload do webhook
     * @return ID externo do pagamento
     */
    String processWebhook(String payload);
    
    /**
     * Cancela um pagamento no provedor
     * 
     * @param externalPaymentId ID do pagamento no provedor
     * @return true se cancelado com sucesso
     */
    boolean cancelPayment(String externalPaymentId);
    
    /**
     * Reembolsa um pagamento no provedor
     * 
     * @param externalPaymentId ID do pagamento no provedor
     * @return true se reembolsado com sucesso
     */
    boolean refundPayment(String externalPaymentId);
}