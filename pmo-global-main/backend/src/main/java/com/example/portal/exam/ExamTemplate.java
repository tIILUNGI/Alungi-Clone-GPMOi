package com.example.portal.exam;

import com.example.portal.certification.Certification;
import com.example.portal.question.QuestionDifficulty;
import jakarta.persistence.*;
import lombok.*;
import java.time.Instant;
import java.util.HashMap;
import java.util.Map;

/**
 * Modelo de exame que define regras, duração e estrutura
 * para exames de uma certificação específica.
 */
@Entity
@Table(name = "exam_templates", indexes = {
    @Index(name = "idx_template_certification", columnList = "certification_id"),
    @Index(name = "idx_template_active", columnList = "active"),
    @Index(name = "idx_template_version", columnList = "version_number")
})
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class ExamTemplate {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "certification_id", nullable = false)
    private Certification certification;
    
    @Column(nullable = false, length = 100)
    private String name;
    
    @Column(length = 1000)
    private String description;
    
    // Versionamento do template
    @Column(nullable = false, name = "version_number")
    private String versionNumber;
    
    // Configurações do exame
    @Column(nullable = false)
    private Integer totalQuestions;
    
    @Column(nullable = false)
    private Integer durationMinutes;
    
    // Definição da quantidade de questões por domínio
    @ElementCollection
    @CollectionTable(
        name = "template_domain_distribution", 
        joinColumns = @JoinColumn(name = "template_id")
    )
    @MapKeyColumn(name = "domain_name")
    @Column(name = "question_count")
    @Builder.Default
    private Map<String, Integer> domainDistribution = new HashMap<>();
    
    // Definição da quantidade de questões por dificuldade
    @ElementCollection
    @CollectionTable(
        name = "template_difficulty_distribution", 
        joinColumns = @JoinColumn(name = "template_id")
    )
    @MapKeyColumn(name = "difficulty")
    @MapKeyEnumerated(EnumType.STRING)
    @Column(name = "question_count")
    @Builder.Default
    private Map<QuestionDifficulty, Integer> difficultyDistribution = new HashMap<>();
    
    // Regras do exame
    @Column(nullable = false)
    @Builder.Default
    private Boolean randomizeQuestions = true;
    
    @Column(nullable = false)
    @Builder.Default
    private Boolean randomizeOptions = true;
    
    @Column(nullable = false)
    @Builder.Default
    private Boolean allowReview = true;
    
    @Column(nullable = false)
    @Builder.Default
    private Boolean allowFlagging = true;
    
    @Column(nullable = false)
    @Builder.Default
    private Integer maxAttempts = 3; // Número máximo de tentativas
    
    @Column(nullable = false)
    @Builder.Default
    private Boolean active = true;
    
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
}