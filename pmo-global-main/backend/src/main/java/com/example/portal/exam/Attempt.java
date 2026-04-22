package com.example.portal.exam;

import com.example.portal.certification.Certification;
import com.example.portal.user.User;
import jakarta.persistence.*;
import lombok.*;
import java.time.Instant;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Representa uma tentativa de exame por um usuário.
 * Contém informações sobre o estado da tentativa, questões, respostas e pontuação.
 */
@Entity
@Table(name = "attempts", indexes = {
    @Index(name = "idx_attempt_user", columnList = "user_id"),
    @Index(name = "idx_attempt_certification", columnList = "certification_id"),
    @Index(name = "idx_attempt_assignment", columnList = "assignment_id"),
    @Index(name = "idx_attempt_status", columnList = "status"),
    @Index(name = "idx_attempt_type", columnList = "attempt_type"),
    @Index(name = "idx_attempt_start_time", columnList = "start_time"),
    @Index(name = "idx_attempt_end_time", columnList = "end_time")
})
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Attempt {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "certification_id", nullable = false)
    private Certification certification;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "assignment_id")
    private ExamAssignment assignment; // Pode ser nulo para simulações
    
    // Tipo de tentativa
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, name = "attempt_type")
    private AttemptType attemptType;
    
    // Status da tentativa
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private AttemptStatus status;
    
    // Controle de tempo
    @Column(name = "start_time", nullable = false)
    private LocalDateTime startTime;
    
    @Column(name = "end_time")
    private LocalDateTime endTime;
    
    @Column(name = "duration_minutes", nullable = false)
    private Integer durationMinutes;
    
    @Column(name = "expiry_time", nullable = false)
    private LocalDateTime expiryTime;
    
    // Configuração do exame
    @Column(name = "question_count", nullable = false)
    private Integer questionCount;
    
    @Column(name = "time_limit")
    private Integer timeLimit; // em minutos

    @Column(name = "randomize_questions")
    @Builder.Default
    private Boolean randomizeQuestions = true;

    @Column(name = "randomize_options")
    @Builder.Default
    private Boolean randomizeOptions = true;

    @Column(name = "allow_review")
    @Builder.Default
    private Boolean allowReview = true;

    @Column(name = "allow_flagging")
    @Builder.Default
    private Boolean allowFlagging = true;
    
    // Resultados
    private Double score;
    private Double passingScore;
    private Boolean passed;
    
    // Questões e respostas
    @OneToMany(mappedBy = "attempt", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<AttemptQuestion> questions = new ArrayList<>();
    
    // Estatísticas por domínio (armazenado como JSON)
    @Column(name = "domain_scores", length = 2000)
    private String domainScores;
    
    // Comentários e anotações
    @Column(length = 2000)
    private String notes;
    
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
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "exam_session_id")
    private ExamSession examSession;
    
    @Column(name = "completed_at")
    private LocalDateTime completedAt;
    
    /**
     * Retorna a sessão de exame associada a esta tentativa
     */
    public ExamSession getExamSession() {
        return this.examSession;
    }
    
    /**
     * Verifica se a tentativa foi aprovada
     */
    public boolean isPassed() {
        return this.passed != null && this.passed;
    }
    
    /**
     * Retorna a data/hora de conclusão da tentativa
     */
    public LocalDateTime getCompletedAt() {
        return this.completedAt != null ? this.completedAt : this.endTime;
    }
}