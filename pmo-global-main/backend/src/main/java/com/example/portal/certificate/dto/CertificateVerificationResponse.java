package com.example.portal.certificate.dto;

import com.example.portal.certificate.CertificateStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.time.LocalDate;

/**
 * DTO para verificação pública de certificado
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CertificateVerificationResponse {
    private boolean valid;
    private String message;
    private String holderName;
    private String holderEmail;
    private String certificationTitle;
    private String certificationLevel;
    private String certificationCode;
    private String certificationId;
    private String serialNumber;
    private String verificationCode;
    private LocalDate issueDate;
    private LocalDate expireDate;
    private CertificateStatus status;
    private String revocationReason;
    private Instant revokedAt;
}