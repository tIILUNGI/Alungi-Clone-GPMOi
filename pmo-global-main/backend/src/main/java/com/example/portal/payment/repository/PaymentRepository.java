package com.example.portal.payment.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.portal.payment.Payment;
import com.example.portal.payment.PaymentStatus;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.Optional;

/**
 * Repositório para gerenciar pagamentos no banco de dados
 */
@Repository
public interface PaymentRepository extends JpaRepository<Payment, String> {

    /**
     * Busca um pagamento pelo ID externo do provedor
     */
    Optional<Payment> findByExternalId(String externalId);
    
    /**
     * Busca um pagamento pelo ID da sessão
     */
    Optional<Payment> findBySessionId(String sessionId);
    
    /**
     * Busca pagamentos por status
     */
    Page<Payment> findByStatus(PaymentStatus status, Pageable pageable);
    
    /**
     * Busca pagamentos de um usuário específico
     */
    Page<Payment> findByUserId(String userId, Pageable pageable);
    
    /**
     * Busca pagamentos de um usuário com filtro por status
     */
    Page<Payment> findByUserIdAndStatus(String userId, PaymentStatus status, Pageable pageable);
    
    /**
     * Busca pagamentos por tipo de referência e ID de referência
     */
    List<Payment> findByReferenceTypeAndReferenceId(String referenceType, String referenceId);
    
    /**
     * Busca pagamento completado por tipo de referência e ID de referência
     */
    Optional<Payment> findFirstByReferenceTypeAndReferenceIdAndStatusOrderByCreatedAtDesc(
        String referenceType, String referenceId, PaymentStatus status);
        
    /**
     * Verifica se existe pagamento completado para uma referência
     */
    boolean existsByReferenceTypeAndReferenceIdAndStatus(
        String referenceType, String referenceId, PaymentStatus status);
    
    /**
     * Calcula o total de pagamentos por período e status
     */
    @Query("SELECT SUM(p.amount) FROM Payment p WHERE p.status = :status " +
           "AND p.createdAt BETWEEN :startDate AND :endDate")
    BigDecimal sumAmountByStatusAndDateRange(
        @Param("status") PaymentStatus status,
        @Param("startDate") Instant startDate,
        @Param("endDate") Instant endDate);
}