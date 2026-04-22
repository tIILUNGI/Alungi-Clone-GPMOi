package com.example.portal.exam;

import com.example.portal.certification.Certification;
import jakarta.persistence.*;
import lombok.*;
import java.time.Instant;
import java.time.OffsetDateTime;

/**
 * Representa uma sessão de exame agendada que pode ser
 * para um grupo específico de usuários ou on-demand.
 */
@Entity
@Table(name = "exam_sessions", indexes = {
    @Index(name = "idx_session_certification", columnList = "certification_id"),
    @Index(name = "idx_session_template", columnList = "template_id"),
    @Index(name = "idx_session_status", columnList = "status"),
    @Index(name = "idx_session_scheduled_date", columnList = "scheduled_date"),
    @Index(name = "idx_session_on_demand", columnList = "on_demand")
})
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class ExamSession {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "certification_id", nullable = false)
    private Certification certification;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "template_id", nullable = false)
    private ExamTemplate template;
    
    @Column(nullable = false, length = 100)
    private String name;
    
    @Column(length = 1000)
    private String description;
    
    // Data e hora do exame (para sessões agendadas)
    @Column(name = "scheduled_date")
    private OffsetDateTime scheduledDate;
    
    // Duração disponível para a sessão
    private Integer durationMinutes;
    
    // Janela de tempo para iniciar o exame (em minutos)
    private Integer startWindowMinutes;
    
    // Indica se é uma sessão on-demand (pode ser iniciada a qualquer momento)
    @Column(nullable = false, name = "on_demand")
    @Builder.Default
    private Boolean onDemand = false;
    
    // Status da sessão
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ExamSessionStatus status;
    
    // Capacidade máxima (opcional)
    private Integer maxCapacity;
    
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
    
    private java.math.BigDecimal price;
    private String cancellationReason;
    
    @OneToMany(mappedBy = "session", fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    private java.util.List<ExamAssignment> examAssignments;
    
    /**
     * Obtém o preço da sessão de exame
     */
    public java.math.BigDecimal getPrice() {
        return this.price;
    }
    
    /**
     * Define o motivo de cancelamento da sessão
     */
    public void setCancellationReason(String reason) {
        this.cancellationReason = reason;
    }
    
    /**
     * Obtém a atribuição de exame associada a esta sessão
     * Retorna a primeira atribuição associada à sessão ou null se não existir
     */
    public ExamAssignment getExamAssignment() {
        if (examAssignments == null || examAssignments.isEmpty()) {
            return null;
        }
        return examAssignments.get(0);
    }
    
    /**
     * Retorna um stream das atribuições de exame
     * Método necessário para operações stream() em ExamAssignmentServiceImpl
     */
    public java.util.stream.Stream<ExamAssignment> stream() {
        if (examAssignments == null) {
            return java.util.stream.Stream.empty();
        }
        return examAssignments.stream();
    }
}