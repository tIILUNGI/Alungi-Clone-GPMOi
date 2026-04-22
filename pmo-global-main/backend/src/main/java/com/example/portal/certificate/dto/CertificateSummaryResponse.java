package com.example.portal.certificate.dto;

import com.example.portal.certificate.CertificateStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.Instant;

/**
 * DTO para resposta contendo informações resumidas de um certificado
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CertificateSummaryResponse {
    private String id;
    private String serialNumber;
    private String verificationCode;
    private LocalDate issueDate;
    private LocalDate expireDate;
    private CertificateStatus status;
    
    // Informações relacionadas
    private String userId;
    private String userName;
    private String userEmail;
    private String certificationId;
    private String certificationName;
    private String certificationCode;
    
    // URLs
    private String pdfUrl;
    private String imageUrl;
    private String previewUrl;

    private String issuedBy;
    private String revokedBy;
    private Instant revokedAt;
    private Long assetVersion;
}