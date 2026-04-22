package com.example.portal.certificate;

import com.example.portal.certification.Certification;
import com.example.portal.exam.Attempt;
import com.example.portal.user.User;
import jakarta.persistence.*;
import lombok.*;
import java.time.Instant;
import java.time.LocalDate;

/**
 * Representa um certificado emitido para um usuário após
 * aprovação em um exame de certificação
 */
@Entity
@Table(name = "certificates", indexes = {
    @Index(name = "idx_certificate_user", columnList = "user_id"),
    @Index(name = "idx_certificate_certification", columnList = "certification_id"),
    @Index(name = "idx_certificate_attempt", columnList = "attempt_id"),
    @Index(name = "idx_certificate_serial", columnList = "serial_number", unique = true),
    @Index(name = "idx_certificate_issue_date", columnList = "issue_date"),
    @Index(name = "idx_certificate_expire_date", columnList = "expire_date"),
    @Index(name = "idx_certificate_status", columnList = "status"),
    @Index(name = "idx_certificate_verification_code", columnList = "verification_code", unique = true)
})
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Certificate {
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
    @JoinColumn(name = "attempt_id")
    private Attempt attempt; // Pode ser nulo para certificados emitidos manualmente
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "template_id")
    private CertificateTemplate template;
    
    // Informações do certificado
    @Column(nullable = false, name = "serial_number", unique = true, length = 50)
    private String serialNumber;
    
    @Column(nullable = false, name = "verification_code", unique = true, length = 50)
    private String verificationCode;
    
    @Column(nullable = false, name = "issue_date")
    private LocalDate issueDate;
    
    @Column(nullable = false, name = "expire_date")
    private LocalDate expireDate;

    @Column(name = "issued_by", length = 64)
    private String issuedBy;
    
    // Status do certificado
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private CertificateStatus status;
    
    // Motivo da revogação (se aplicável)
    @Column(length = 500)
    private String revocationReason;
    
    @Column(name = "revoked_at")
    private Instant revokedAt;

    @Column(name = "revoked_by", length = 64)
    private String revokedBy;
    
    // URLs para arquivos do certificado
    private String pdfUrl;
    private String imageUrl;
    
    @Column(name = "pdf_path")
    private String pdfPath;

    @Column(name = "preview_path")
    private String previewPath;
    
    @Column(name = "asset_version")
    private Long assetVersion;
    
    // Metadados adicionais (como JSON)
    @Column(length = 2000)
    private String metadata;
    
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