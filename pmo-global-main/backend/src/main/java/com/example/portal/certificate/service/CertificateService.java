package com.example.portal.certificate.service;

import com.example.portal.certificate.dto.CertificateDetailResponse;
import com.example.portal.certificate.dto.CertificateStatsResponse;
import com.example.portal.certificate.dto.CertificateSummaryResponse;
import com.example.portal.certificate.dto.CertificateVerificationResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

/**
 * Interface para o serviço de gerenciamento de certificados
 */
public interface CertificateService {

    /**
     * Revoga um certificado existente
     * 
     * @param certificateId ID do certificado
     * @param reason Motivo da revogação
     * @return Detalhes do certificado revogado
     */
    CertificateDetailResponse revokeCertificate(String certificateId, String reason);
    
    /**
     * Busca detalhes de um certificado pelo ID
     * 
     * @param certificateId ID do certificado
     * @return Detalhes do certificado
     */
    CertificateDetailResponse getCertificateById(String certificateId);
    
    /**
     * Verifica a validade de um certificado pelo código de verificação ou número de série
     * 
     * @param code Código de verificação ou número de série
     * @return Detalhes do certificado, se válido
     */
    CertificateDetailResponse verifyCertificate(String code);

    /**
     * Verificação pública para exibir informações resumidas de um certificado sem links de ativos.
     *
     * @param code Código de verificação ou número de série
     * @return Informações de verificação públicas do certificado
     */
    CertificateVerificationResponse verifyCertificatePublic(String code);
    
    /**
     * Lista certificados de um usuário específico
     * 
     * @param userId ID do usuário
     * @param pageable Configurações de paginação
     * @param status Filtro de status (all, active, expiring, revoked)
     * @return Página de certificados
     */
    Page<CertificateSummaryResponse> getUserCertificates(String userId, Pageable pageable, String status);
    
    /**
     * Obtém estatísticas de certificados de um usuário
     * 
     * @param userId ID do usuário
     * @return Estatísticas de certificados
     */
    CertificateStatsResponse getUserCertificateStats(String userId);
    
    /**
     * Lista certificados de uma certificação específica
     * 
     * @param certificationId ID da certificação
     * @param pageable Configurações de paginação
     * @return Página de certificados
     */
    Page<CertificateSummaryResponse> getCertificationCertificates(
        String certificationId, Pageable pageable);
    
    /**
     * Lista todos os certificados (paginados)
     * 
     * @param pageable Configurações de paginação
     * @return Página de certificados
     */
    Page<CertificateSummaryResponse> getAllCertificates(Pageable pageable);
    
    /**
     * Gera o arquivo PDF do certificado
     * 
     * @param certificateId ID do certificado
     * @return URL do arquivo gerado
     */
    String generateCertificatePdf(String certificateId);

    /**
     * Regenera os artefatos (PDF e imagem) de um certificado existente.
     *
     * @param certificateId ID do certificado
     * @return Detalhes atualizados do certificado
     */
    CertificateDetailResponse regenerateCertificateAssets(String certificateId);
    
    /**
     * Verifica se há certificados prestes a expirar e envia notificações
     * Normalmente executado por um job agendado
     */
    void processExpiringCertificates();
    
    /**
     * Emite um certificado automaticamente com base em uma tentativa de exame aprovada
     * Normalmente chamado pelo serviço de exames
     * 
     * @param attemptId ID da tentativa de exame aprovada
     * @return Detalhes do certificado emitido, ou null se não puder emitir
     */
    CertificateDetailResponse autoIssueCertificateForAttempt(String attemptId);

    /**
     * Emite um certificado diretamente a partir de uma tentativa de exame aprovada,
     * extraindo automaticamente todos os dados necessários (usuário, certificação, template, etc.)
     * sem necessidade de parâmetros redundantes.
     *
     * @param attemptId ID da tentativa de exame aprovada (oficial)
     * @return Detalhes do certificado emitido
     */
    CertificateDetailResponse issueCertificateForApprovedAttempt(String attemptId);

    /**
     * Busca (sem emitir) o certificado associado a uma tentativa
     *
     * @param attemptId ID da tentativa de exame
     * @return Detalhes do certificado, se existir
     */
    Optional<CertificateDetailResponse> findCertificateByAttempt(String attemptId);
}