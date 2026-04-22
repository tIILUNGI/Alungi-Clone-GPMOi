package com.example.portal.certification;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

/**
 * Entidade principal para certificações disponíveis no sistema
 */
@Entity
@Table(name = "certifications", indexes = {
    @Index(name = "idx_cert_code", columnList = "code", unique = true),
    @Index(name = "idx_cert_title", columnList = "title"),
    @Index(name = "idx_cert_level", columnList = "level"),
    @Index(name = "idx_cert_active", columnList = "active"),
    @Index(name = "idx_cert_featured", columnList = "featured")
})
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Certification {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;
    
    @Column(nullable = false, unique = true, length = 20)
    private String code; // Ex: "GPMOI-BASIC"
    
    @Column(nullable = false, length = 100)
    private String title;
    
    @Column(columnDefinition = "TEXT")
    private String shortDescription;
    
    @Column(columnDefinition = "TEXT")
    private String description;
    
    @Column(columnDefinition = "TEXT")
    private String prerequisites;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private CertificationLevel level;
    
    @Column(nullable = false)
    private Integer validityYears; // Validade em anos
    
    @Column(nullable = false, precision = 5, scale = 2)
    @Builder.Default
    private BigDecimal passingScore = new BigDecimal("70.0"); // Pontuação para passar, padrão 70%
    
    @ElementCollection
    @CollectionTable(
        name = "certification_domains", 
        joinColumns = @JoinColumn(name = "certification_id")
    )
    @Builder.Default
    private Set<CertificationDomain> domains = new HashSet<>();
    
    @Column(nullable = false)
    @Builder.Default
    private Boolean active = true;
    
    @Column(nullable = false)
    @Builder.Default
    private Boolean featured = false;
    
    @Column(nullable = false)
    @Builder.Default
    private Boolean publiclyVisible = true;
    
    // Preços para diferentes modalidades (não-membros)
    @Column(precision = 10, scale = 2)
    private BigDecimal examOnlyPrice;
    
    @Column(precision = 10, scale = 2)
    private BigDecimal examWithTrainingPrice;
    
    // Preços para membros
    @Column(name = "member_exam_only_price", precision = 10, scale = 2)
    private BigDecimal memberExamOnlyPrice;
    
    @Column(name = "member_exam_with_training_price", precision = 10, scale = 2)
    private BigDecimal memberExamWithTrainingPrice;
    
    // Datas importantes
    private LocalDate launchDate;
    private LocalDate retirementDate;
    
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
     * Retorna o nome/título da certificação
     */
    public String getName() {
        return this.title;
    }
}