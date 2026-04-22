package com.example.portal.certificate.dto;

import com.example.portal.certificate.CertificateStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

/**
 * DTO para resposta com informações de certificado
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CertificateResponse {
    private String id;
    private String userId;
    private String userName;
    private String certificationId;
    private String certificationTitle;
    private String certificationLevel;
    private String serialNumber;
    private String verificationCode;
    private String verificationUrl;
    private LocalDate issueDate;
    private LocalDate expireDate;
    private CertificateStatus status;
    private String revocationReason;
    private String pdfUrl;
    private String imageUrl;
    private String metadata;
}