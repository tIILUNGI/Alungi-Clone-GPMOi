package com.example.portal.exam;

import java.util.HashSet;
import java.util.Set;

import com.example.portal.question.Question;
import com.example.portal.question.QuestionOption;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Representa uma questão dentro de uma tentativa de exame,
 * incluindo as respostas selecionadas pelo usuário
 */
@Entity
@Table(name = "attempt_questions", indexes = {
    @Index(name = "idx_attempt_question_attempt", columnList = "attempt_id"),
    @Index(name = "idx_attempt_question_question", columnList = "question_id"),
    @Index(name = "idx_attempt_question_order", columnList = "display_order"),
    @Index(name = "idx_attempt_question_answered", columnList = "answered"),
    @Index(name = "idx_attempt_question_flagged", columnList = "flagged")
})
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class AttemptQuestion {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "attempt_id", nullable = false)
    private Attempt attempt;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "question_id", nullable = false)
    private Question question;
    
    // Ordem de exibição na tentativa
    @Column(name = "display_order", nullable = false)
    private Integer displayOrder;
    
        // Status da questão
    @Column(nullable = false)
    @Builder.Default
    private Boolean answered = false;
    
    @Column(nullable = false)
    @Builder.Default
    private Boolean flagged = false;
    
    // Respostas selecionadas pelo usuário
    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
        name = "attempt_question_answers",
        joinColumns = @JoinColumn(name = "attempt_question_id"),
        inverseJoinColumns = @JoinColumn(name = "option_id")
    )
    @Builder.Default
    private Set<QuestionOption> selectedOptions = new HashSet<>();
    
    // Resultado da questão
    private Boolean correct;
    
    // Tempo gasto na questão (em segundos)
    private Integer timeSpent;
}