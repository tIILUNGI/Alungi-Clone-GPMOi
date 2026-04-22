package com.example.portal.exam;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;

import com.example.portal.user.User;
import com.example.portal.certification.Certification;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import jakarta.persistence.Version;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Representa a atribuição de um exame a um usuário,
 * seja por solicitação do usuário ou designação do admin
 */
@Entity
@Table(name = "exam_assignments", indexes = {
    @Index(name = "idx_assignment_user", columnList = "user_id"),
    @Index(name = "idx_assignment_session", columnList = "session_id"),
    @Index(name = "idx_assignment_certification", columnList = "certification_id"),
    @Index(name = "idx_assignment_status", columnList = "status"),
    @Index(name = "idx_assignment_application_type", columnList = "application_type"),
    @Index(name = "idx_assignment_payment_status", columnList = "payment_status"),
    @Index(name = "idx_assignment_expire_date", columnList = "expire_date")
})
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class ExamAssignment {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;
    
    // Certificação para a qual o usuário se candidatou
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "certification_id", nullable = false)
    private Certification certification;
    
    // Session opcional - será atribuída após aprovação e agendamento
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "session_id", nullable = true)
    private ExamSession session;
    
    // Tipo de solicitação/aplicação
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, name = "application_type")
    private ApplicationType applicationType;
    
    // Status da atribuição/designação
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ExamAssignmentStatus status;
    
    // Status de pagamento
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, name = "payment_status")
    private PaymentStatus paymentStatus;
    
    // Data de expiração da atribuição
    @Column(name = "expire_date")
    private LocalDateTime expireDate;
    
    // Informações para atribuições pagas
    @Column(precision = 10, scale = 2)
    private BigDecimal paidAmount;
    
    @Column(precision = 10, scale = 2)
    private BigDecimal price;

    @Column(name = "member_pricing_applied")
    private Boolean memberPricingApplied = false;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "payment_method")
    private PaymentMethod paymentMethod;
    
    @Column(name = "payment_reference")
    private String paymentReference;
    
    // Data do pagamento (quando foi concluído)
    @Column(name = "payment_date")
    private LocalDate paymentDate;
    
    // Metadados
    @Column(columnDefinition = "TEXT")
    private String notes; // Notas administrativas
    
    // Código único da candidatura (ex: APP-2025-001234)
    @Column(name = "application_code", unique = true, length = 20)
    private String applicationCode;
    
    // Motivo de rejeição (quando aplicável)
    @Column(columnDefinition = "TEXT")
    private String rejectionReason;
    
    // Timestamp da última notificação de expiração enviada
    @Column(name = "last_notification_sent")
    private LocalDateTime lastNotificationSent;
    
    // Campos de auditoria
    @Column(name = "created_by")
    private String createdBy;
    
    @Column(name = "approved_by")
    private String approvedBy;
    
    @Column(name = "approved_at")
    private Instant approvedAt;
    
    // Informações de criação/atualização
    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;
    
    @Column(name = "updated_at")
    private Instant updatedAt;
    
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
     * Builder para facilitar a criação de instâncias de ExamAssignment
     */
    public static class ExamAssignmentBuilder {
        private ExamSession session;
        
        /**
         * Define a sessão de exame para esta atribuição
         */
        public ExamAssignmentBuilder examSession(ExamSession examSession) {
            this.session = examSession;
            return this;
        }
    }
}