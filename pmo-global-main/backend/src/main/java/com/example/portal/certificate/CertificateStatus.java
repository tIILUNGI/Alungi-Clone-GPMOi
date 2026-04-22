package com.example.portal.certificate;

/**
 * Status possíveis para um certificado
 */
public enum CertificateStatus {
    ACTIVE,     // Certificado ativo e válido
    EXPIRED,    // Certificado expirado
    REVOKED,    // Certificado revogado
    SUSPENDED   // Certificado temporariamente suspenso
}