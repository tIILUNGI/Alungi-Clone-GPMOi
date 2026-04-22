package com.example.portal.question;

import jakarta.persistence.*;
import lombok.*;

/**
 * Representa uma opção de resposta para uma questão
 */
@Entity
@Table(name = "question_options")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class QuestionOption {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "question_id", nullable = false)
    private Question question;
    
    @Column(nullable = false, length = 2000)
    private String text;
    
    @Column(nullable = false)
    private Boolean correct;
    
    // Ordem de exibição da opção
    private Integer displayOrder;
    
    // Explicação específica para esta opção (opcional)
    @Column(length = 1000)
    private String explanation;
}