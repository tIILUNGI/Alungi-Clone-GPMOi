package com.example.portal.certificate.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

/**
 * DTO para resposta contendo informações do template de certificado
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CertificateTemplateResponse {
    private String id;
    private String certificationId;
    private String certificationName;
    private String name;
    private String description;
    private Boolean active;
    private String originalFilename;
    private String pptxUrl;
    private String previewUrl;
    private Long templateVersion;
    private Long optimisticLockVersion;
    private Instant createdAt;
    private Instant updatedAt;
}