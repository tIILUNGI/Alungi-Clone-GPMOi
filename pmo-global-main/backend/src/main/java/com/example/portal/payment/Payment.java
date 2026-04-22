package com.example.portal.payment;

import com.example.portal.user.User;
import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.Instant;

/**
 * Representa uma transação de pagamento no sistema
 */
@Entity
@Table(name = "payments", indexes = {
    @Index(name = "idx_payment_user", columnList = "user_id"),
    @Index(name = "idx_payment_status", columnList = "status"),
    @Index(name = "idx_payment_type", columnList = "payment_type"),
    @Index(name = "idx_payment_reference_type", columnList = "reference_type"),
    @Index(name = "idx_payment_reference_id", columnList = "reference_id"),
    @Index(name = "idx_payment_external_id", columnList = "external_id"),
    @Index(name = "idx_payment_created_at", columnList = "created_at")
})
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Payment {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;
    
    // Informações de pagamento
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal amount;
    
    @Column(length = 3, nullable = false)
    private String currency;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private PaymentStatus status;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, name = "payment_type")
    private PaymentType paymentType;
    
    // Referência ao item pago (ex: EXAM_ASSIGNMENT, CERTIFICATE, etc.)
    @Column(name = "reference_type", length = 50, nullable = false)
    private String referenceType;
    
    @Column(name = "reference_id", length = 50, nullable = false)
    private String referenceId;
    
    // ID externo do provedor de pagamento
    @Column(name = "external_id", length = 100)
    private String externalId;
    
    // ID da sessão de pagamento (para callbacks)
    @Column(name = "session_id", length = 100)
    private String sessionId;
    
    // Dados de recibo
    @Column(name = "receipt_url", length = 500)
    private String receiptUrl;
    
    @Column(name = "receipt_number", length = 50)
    private String receiptNumber;
    
    // Dados adicionais como JSON
    @Column(length = 2000)
    private String metadata;
    
    // Campos de auditoria
    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;
    
    @Column(name = "updated_at")
    private Instant updatedAt;
    
    @Column(name = "completed_at")
    private Instant completedAt;
    
    @Version
    private Long version;
    
    @PrePersist
    protected void onCreate() {
        createdAt = Instant.now();
        updatedAt = Instant.now();
    }
    
    @PreUpdate
    protected void onUpdate() {
        updatedAt = Instant.now();
    }
    
    /**
     * Marca o pagamento como concluído
     */
    public void markAsCompleted() {
        this.status = PaymentStatus.COMPLETED;
        this.completedAt = Instant.now();
    }
    
    /**
     * Marca o pagamento como falho
     */
    public void markAsFailed() {
        this.status = PaymentStatus.FAILED;
    }
    
    /**
     * Verifica se o pagamento foi concluído com sucesso
     */
    public boolean isCompleted() {
        return this.status == PaymentStatus.COMPLETED;
    }
}