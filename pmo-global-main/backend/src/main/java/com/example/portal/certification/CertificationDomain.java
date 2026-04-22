package com.example.portal.certification;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.*;

/**
 * Domínios de conhecimento associados a uma certificação.
 * Usado para categorizar questões e mostrar desempenho por área.
 */
@Embeddable
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class CertificationDomain {
    @Column(nullable = false, length = 100)
    private String name;
    
    @Column(nullable = false)
    private Double weightPercentage; // Peso deste domínio na certificação
    
    @Column(length = 500)
    private String description;
}