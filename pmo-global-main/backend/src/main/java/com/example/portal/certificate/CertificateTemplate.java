package com.example.portal.certificate;

import com.example.portal.certification.Certification;
import jakarta.persistence.*;
import lombok.*;
import java.time.Instant;

/**
 * Modelo de certificado que define o layout e conteúdo dos certificados
 * emitidos para uma certificação específica
 */
@Entity
@Table(name = "certificate_templates", indexes = {
    @Index(name = "idx_template_certification", columnList = "certification_id"),
    @Index(name = "idx_template_active", columnList = "active")
})
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class CertificateTemplate {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "certification_id", nullable = false)
    private Certification certification;
    
    @Column(nullable = false, length = 100)
    private String name;
    
    @Column(length = 500)
    private String description;
    
    // Status do template
    @Column(nullable = false)
    @Builder.Default
    private Boolean active = true;

    @Column(name = "original_filename", length = 255)
    private String originalFilename;

    @Column(name = "pptx_path")
    private String pptxPath;

    @Column(name = "preview_path")
    private String previewPath;

    @Column(name = "template_version")
    private Long templateVersion;
    
    // Informações de criação/atualização
    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;
    
    @Column(name = "updated_at")
    private Instant updatedAt;
    
    @Version
    @Column(name = "version")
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