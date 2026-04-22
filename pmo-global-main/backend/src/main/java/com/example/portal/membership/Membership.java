package com.example.portal.membership;

import com.example.portal.user.User;
import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.Instant;

/**
 * Entidade que representa o membership de um usuário no GPMOi.
 * Cada usuário pode ter no máximo um membership ativo ou pendente por vez.
 */
@Entity
@Table(name = "memberships", indexes = {
    @Index(name = "idx_membership_user", columnList = "user_id"),
    @Index(name = "idx_membership_status", columnList = "status"),
    @Index(name = "idx_membership_type", columnList = "membership_type"),
    @Index(name = "idx_membership_end_date", columnList = "end_date"),
    @Index(name = "idx_membership_created_at", columnList = "created_at")
})
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Membership {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, name = "membership_type")
    private MembershipType type;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private MembershipStatus status;
    
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal price;
    
    @Column(length = 3, nullable = false)
    @Builder.Default
    private String currency = "USD";
    
    // Datas do membership
    @Column(name = "start_date")
    private Instant startDate;
    
    @Column(name = "end_date")
    private Instant endDate;
    
    // Dados corporativos (apenas para CORPORATE)
    @Column(name = "company_name", length = 200)
    private String companyName;
    
    @Column(name = "company_logo_url", length = 500)
    private String companyLogoUrl;
    
    // Notas administrativas
    @Column(columnDefinition = "TEXT")
    private String notes;
    
    // Motivo de rejeição (quando aplicável)
    @Column(name = "rejection_reason", columnDefinition = "TEXT")
    private String rejectionReason;
    
    // Auditoria
    @Column(name = "approved_by")
    private String approvedBy;
    
    @Column(name = "approved_at")
    private Instant approvedAt;
    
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
     * Verifica se o membership está ativo e dentro do período de validade
     */
    public boolean isCurrentlyActive() {
        return status == MembershipStatus.ACTIVE 
            && endDate != null 
            && Instant.now().isBefore(endDate);
    }
}
