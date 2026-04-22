package com.example.portal.payment.service.impl;

import com.example.portal.exception.BadRequestException;
import com.example.portal.exception.ResourceNotFoundException;
import com.example.portal.notification.NotificationService;
import com.example.portal.notification.NotificationType;
import com.example.portal.payment.Payment;
import com.example.portal.payment.repository.PaymentRepository;
import com.example.portal.payment.PaymentStatus;
import com.example.portal.payment.dto.PaymentCreateRequest;
import com.example.portal.payment.dto.PaymentResponse;
import com.example.portal.payment.dto.PaymentSessionResponse;
import com.example.portal.payment.dto.PaymentUpdateRequest;
import com.example.portal.payment.provider.PaymentProvider;
import com.example.portal.payment.service.PaymentService;
import com.example.portal.user.User;
import com.example.portal.user.repository.UserRepository;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * Implementação do serviço de gerenciamento de pagamentos
 * NOTA: Temporariamente pode falhar se StripePaymentProvider estiver desabilitado
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class PaymentServiceImpl implements PaymentService {

    private final PaymentRepository paymentRepository;
    private final UserRepository userRepository;
    private final NotificationService notificationService;
    private final List<PaymentProvider> paymentProviders;
    
    // Mapeia os provedores de pagamento por nome para fácil acesso
    private Map<String, PaymentProvider> providerMap;
    
    /**
     * Inicializa o mapa de provedores
     */
    @PostConstruct
    public void init() {
        this.providerMap = paymentProviders.stream()
            .collect(Collectors.toMap(PaymentProvider::getProviderName, Function.identity()));
    }
    
    @Override
    @Transactional
    public PaymentSessionResponse createPaymentSession(PaymentCreateRequest request) {
        log.info("Criando sessão de pagamento para usuário {} no valor de {}", 
                request.getUserId(), request.getAmount());
        
        // Verifica se o usuário existe
        User user = userRepository.findById(request.getUserId())
            .orElseThrow(() -> new ResourceNotFoundException("Usuário não encontrado"));
            
        // Obtém o provedor de pagamento baseado no tipo
        String providerName = getProviderName(request.getPaymentType());
        PaymentProvider provider = getProvider(providerName);
        
        // Cria o pagamento no banco de dados
        Payment payment = Payment.builder()
            .user(user)
            .amount(request.getAmount())
            .currency(request.getCurrency())
            .status(PaymentStatus.PENDING)
            .paymentType(request.getPaymentType())
            .referenceType(request.getReferenceType())
            .referenceId(request.getReferenceId())
            .metadata(request.getMetadata())
            .build();
            
        Payment savedPayment = paymentRepository.save(payment);
        
        // Cria a sessão de pagamento no provedor
        PaymentSessionResponse sessionResponse = 
            provider.createPaymentSession(request, savedPayment.getId());
            
        // Atualiza o pagamento com os dados da sessão
        savedPayment.setSessionId(sessionResponse.getSessionId());
        savedPayment.setExternalId(sessionResponse.getExternalPaymentId());
        paymentRepository.save(savedPayment);
        
        return sessionResponse;
    }
    
    @Override
    @Transactional
    public PaymentResponse updatePaymentStatus(String paymentId, PaymentUpdateRequest request) {
        log.info("Atualizando status do pagamento {} para {}", paymentId, request.getStatus());
        
        Payment payment = paymentRepository.findById(paymentId)
            .orElseThrow(() -> new ResourceNotFoundException("Pagamento não encontrado"));
            
        // Atualiza o status e outras informações
        payment.setStatus(request.getStatus());
        
        if (request.getExternalId() != null) {
            payment.setExternalId(request.getExternalId());
        }
        
        if (request.getReceiptUrl() != null) {
            payment.setReceiptUrl(request.getReceiptUrl());
        }
        
        if (request.getReceiptNumber() != null) {
            payment.setReceiptNumber(request.getReceiptNumber());
        }
        
        // Marca como concluído se for o caso
        if (request.getStatus() == PaymentStatus.COMPLETED) {
            payment.markAsCompleted();
            
            // Envia notificação de pagamento recebido
            notificationService.sendNotification(
                payment.getUser().getId(),
                "Payment Confirmed",
                "Your payment of " + payment.getAmount() + " " + payment.getCurrency() + " has been confirmed.",
                NotificationType.PAYMENT_RECEIVED,
                "/app/payments/" + payment.getId(),
                "View Details",
                payment.getReferenceType(),
                payment.getReferenceId()
            );
        }
        
        Payment updatedPayment = paymentRepository.save(payment);
        
        return mapToResponse(updatedPayment);
    }
    
    @Override
    @Transactional
    public String processPaymentWebhook(String providerName, String payload) {
        log.info("Processando webhook de pagamento do provedor {}", providerName);
        
        PaymentProvider provider = getProvider(providerName);
        
        // Processa o webhook e obtém o ID externo do pagamento
        String externalPaymentId = provider.processWebhook(payload);
        
        if (externalPaymentId == null) {
            log.warn("Webhook não contém ID de pagamento");
            return null;
        }
        
        // Busca o pagamento pelo ID externo
        Optional<Payment> paymentOpt = paymentRepository.findByExternalId(externalPaymentId);
        
        if (!paymentOpt.isPresent()) {
            log.warn("Pagamento não encontrado para o ID externo: {}", externalPaymentId);
            return null;
        }
        
        Payment payment = paymentOpt.get();
        
        // Verifica o status atual do pagamento no provedor
        PaymentUpdateRequest updateRequest = provider.checkPaymentStatus(externalPaymentId);
        
        // Atualiza o pagamento
        updatePaymentStatus(payment.getId(), updateRequest);
        
        return payment.getId();
    }
    
    @Override
    public PaymentResponse getPaymentById(String paymentId) {
        log.info("Buscando pagamento {}", paymentId);
        
        Payment payment = paymentRepository.findById(paymentId)
            .orElseThrow(() -> new ResourceNotFoundException("Pagamento não encontrado"));
            
        return mapToResponse(payment);
    }
    
    @Override
    public Page<PaymentResponse> getUserPayments(String userId, Pageable pageable) {
        log.info("Listando pagamentos do usuário {}", userId);
        
        if (!userRepository.existsById(userId)) {
            throw new ResourceNotFoundException("Usuário não encontrado");
        }
        
        Page<Payment> payments = paymentRepository.findByUserId(userId, pageable);
        
        return payments.map(this::mapToResponse);
    }
    
    @Override
    public Page<PaymentResponse> getAllPayments(Pageable pageable) {
        log.info("Listando todos os pagamentos (paginado)");
        
        Page<Payment> payments = paymentRepository.findAll(pageable);
        
        return payments.map(this::mapToResponse);
    }
    
    @Override
    @Transactional
    public PaymentResponse checkPaymentStatus(String paymentId) {
        log.info("Verificando status do pagamento {} no provedor", paymentId);
        
        Payment payment = paymentRepository.findById(paymentId)
            .orElseThrow(() -> new ResourceNotFoundException("Pagamento não encontrado"));
            
        if (payment.getExternalId() == null) {
            throw new BadRequestException("Pagamento não possui ID externo");
        }
        
        // Obtém o provedor baseado no tipo de pagamento
        String providerName = getProviderName(payment.getPaymentType());
        PaymentProvider provider = getProvider(providerName);
        
        // Verifica o status no provedor
        PaymentUpdateRequest updateRequest = provider.checkPaymentStatus(payment.getExternalId());
        
        // Atualiza o pagamento
        return updatePaymentStatus(payment.getId(), updateRequest);
    }
    
    @Override
    public boolean hasCompletedPayment(String referenceType, String referenceId) {
        return paymentRepository.existsByReferenceTypeAndReferenceIdAndStatus(
            referenceType, referenceId, PaymentStatus.COMPLETED);
    }
    
    // Métodos auxiliares
    
    /**
     * Obtém o nome do provedor baseado no tipo de pagamento
     */
    private String getProviderName(com.example.portal.payment.PaymentType paymentType) {
        switch (paymentType) {
            case CREDIT_CARD:
            case DEBIT_CARD:
                return "stripe";
            case PAYPAL:
                return "paypal";
            case PIX:
            case BOLETO:
                return "mercadopago";
            case BANK_TRANSFER:
                return "manual";
            default:
                return "stripe"; // Padrão
        }
    }
    
    /**
     * Obtém o provedor pelo nome
     */
    private PaymentProvider getProvider(String providerName) {
        if (providerMap == null) {
            init();
        }
        
        PaymentProvider provider = providerMap.get(providerName);
        if (provider == null) {
            throw new BadRequestException("Provedor de pagamento não encontrado: " + providerName);
        }
        
        return provider;
    }
    
    /**
     * Mapeia um Payment para PaymentResponse
     */
    private PaymentResponse mapToResponse(Payment payment) {
        return PaymentResponse.builder()
            .id(payment.getId())
            .userId(payment.getUser().getId())
            .userName(payment.getUser().getName())
            .amount(payment.getAmount())
            .currency(payment.getCurrency())
            .status(payment.getStatus())
            .paymentType(payment.getPaymentType())
            .referenceType(payment.getReferenceType())
            .referenceId(payment.getReferenceId())
            .referenceDescription(getReferenceDescription(payment.getReferenceType(), payment.getReferenceId()))
            .externalId(payment.getExternalId())
            .sessionId(payment.getSessionId())
            .receiptUrl(payment.getReceiptUrl())
            .receiptNumber(payment.getReceiptNumber())
            .metadata(payment.getMetadata())
            .createdAt(payment.getCreatedAt())
            .updatedAt(payment.getUpdatedAt())
            .completedAt(payment.getCompletedAt())
            .build();
    }
    
    /**
     * Obtém uma descrição legível para a referência
     * Em uma implementação real, buscaria dados da entidade referenciada
     */
    private String getReferenceDescription(String referenceType, String referenceId) {
        // Em uma implementação completa, aqui seria feita uma consulta
        // à entidade referenciada para obter uma descrição legível
        return referenceType + " #" + referenceId.substring(0, 8);
    }
}