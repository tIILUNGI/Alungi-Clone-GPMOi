package com.example.portal.question;

import com.example.portal.certification.Certification;
import jakarta.persistence.*;
import lombok.*;
import java.time.Instant;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Representa uma questão no banco de questões.
 * Pode ser de vários tipos (múltipla escolha, verdadeiro/falso, etc)
 */
@Entity
@Table(name = "questions", indexes = {
    @Index(name = "idx_question_certification", columnList = "certification_id"),
    @Index(name = "idx_question_domain", columnList = "domain"),
    @Index(name = "idx_question_difficulty", columnList = "difficulty"),
    @Index(name = "idx_question_active", columnList = "active"),
    @Index(name = "idx_question_type", columnList = "question_type")
})
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Question {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "certification_id", nullable = false)
    private Certification certification;
    
    @Column(nullable = false, length = 5000)
    private String content; // Texto da pergunta
    
    @Column(length = 5000)
    private String explanation; // Explicação da resposta correta
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, name = "question_type")
    private QuestionType type;
    
    @Column(nullable = false, length = 100)
    private String domain; // Domínio de conhecimento dentro da certificação
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private QuestionDifficulty difficulty;
    
    @Column(nullable = false)
    @Builder.Default
    private Boolean active = true;
    
    // Opções de resposta
    @OneToMany(mappedBy = "question", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<QuestionOption> options = new ArrayList<>();
    
    // Tags para classificação e pesquisa
    @ElementCollection
    @CollectionTable(
        name = "question_tags", 
        joinColumns = @JoinColumn(name = "question_id")
    )
    @Builder.Default
    private Set<String> tags = new HashSet<>();
    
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