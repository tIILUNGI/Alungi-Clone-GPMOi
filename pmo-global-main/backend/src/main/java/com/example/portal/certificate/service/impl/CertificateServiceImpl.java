package com.example.portal.certificate.service.impl;

import com.example.portal.certificate.Certificate;
import com.example.portal.certificate.repository.CertificateRepository;
import com.example.portal.certificate.repository.CertificateTemplateRepository;
import com.example.portal.certificate.CertificateStatus;
import com.example.portal.certificate.CertificateTemplate;
import com.example.portal.certificate.dto.CertificateDetailResponse;
import com.example.portal.certificate.dto.CertificateStatsResponse;
import com.example.portal.certificate.dto.CertificateSummaryResponse;
import com.example.portal.certificate.dto.CertificateVerificationResponse;
import com.example.portal.certificate.service.CertificateAssetService;
import com.example.portal.certificate.service.CertificateAssetService.GeneratedAssets;
import com.example.portal.certificate.service.CertificateService;
import com.example.portal.certification.Certification;
import com.example.portal.certification.repository.CertificationRepository;
import com.example.portal.exception.BadRequestException;
import com.example.portal.exception.ResourceNotFoundException;
import com.example.portal.exam.Attempt;
import com.example.portal.exam.AttemptType;
import com.example.portal.exam.repository.AttemptRepository;
import com.example.portal.notification.NotificationService;
import com.example.portal.notification.NotificationType;
import com.example.portal.user.User;
import com.example.portal.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.lang.NonNull;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.support.TransactionSynchronization;
import org.springframework.transaction.support.TransactionSynchronizationManager;
import org.springframework.util.StringUtils;

import java.time.Instant;
import java.time.LocalDate;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

/**
 * Implementação do serviço de gerenciamento de certificados
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class CertificateServiceImpl implements CertificateService {

    private final CertificateRepository certificateRepository;
    private final CertificateTemplateRepository templateRepository;
    private final UserRepository userRepository;
    private final CertificationRepository certificationRepository;
    private final AttemptRepository attemptRepository;
    private final NotificationService notificationService;
    private final CertificateAssetService certificateAssetService;
    private final CertificateAssetGenerationJob certificateAssetGenerationJob;
    
    @Override
    @Transactional
    public CertificateDetailResponse revokeCertificate(String certificateId, String reason) {
        log.info("Revogando certificado {}", certificateId);

        String safeCertificateId = ensureNonNull(certificateId, "certificateId");

        Certificate certificate = certificateRepository.findById(safeCertificateId)
            .orElseThrow(() -> new ResourceNotFoundException("Certificado não encontrado"));
            
        if (certificate.getStatus() != CertificateStatus.ACTIVE) {
            throw new BadRequestException("Somente certificados ativos podem ser revogados");
        }
        
    certificate.setStatus(CertificateStatus.REVOKED);
    certificate.setRevocationReason(reason);
    certificate.setRevokedAt(Instant.now());
        
        Certificate savedCertificate = certificateRepository.save(certificate);
        
        // Notifica o usuário
        notificationService.sendNotification(
            certificate.getUser().getId(),
            "Certificate Revoked",
            "Your certificate for " + certificate.getCertification().getName() + " has been revoked.",
            NotificationType.WARNING,
            "/app/certificates",
            "View Details",
            "CERTIFICATE",
            savedCertificate.getId()
        );
        
        return mapToDetailResponse(savedCertificate);
    }
    
    @Override
    @Transactional(readOnly = true)
    public CertificateDetailResponse getCertificateById(String certificateId) {
        log.info("Buscando certificado {}", certificateId);

        String safeCertificateId = ensureNonNull(certificateId, "certificateId");

        Certificate certificate = certificateRepository.findById(safeCertificateId)
            .orElseThrow(() -> new ResourceNotFoundException("Certificado não encontrado"));
            
        return mapToDetailResponse(certificate);
    }
    
    @Override
    @Transactional(readOnly = true)
    public CertificateDetailResponse verifyCertificate(String code) {
        log.info("Verificando certificado com código {}", code);

        Certificate certificate = findCertificateByCodeOrSerial(code);
        return mapToDetailResponse(certificate);
    }

    @Override
    @Transactional(readOnly = true)
    public CertificateVerificationResponse verifyCertificatePublic(String code) {
        log.info("Verificação pública de certificado com entrada {}", code);

        Certificate certificate = findCertificateByCodeOrSerial(code);
        return mapToVerificationResponse(certificate);
    }

    private Certificate findCertificateByCodeOrSerial(String code) {
        String safeCode = ensureNonNull(code, "code").trim();
        if (!StringUtils.hasText(safeCode)) {
            throw new BadRequestException("Código de verificação ou número de série é obrigatório");
        }

        return certificateRepository.findByVerificationCode(safeCode)
            .orElseGet(() -> certificateRepository.findBySerialNumber(safeCode)
                .orElseThrow(() -> new ResourceNotFoundException("Certificado não encontrado")));
    }
    
    @Override
    @Transactional(readOnly = true)
    public Page<CertificateSummaryResponse> getUserCertificates(String userId, Pageable pageable, String status) {
        log.info("Listando certificados do usuário {} com filtro de status: {}", userId, status);

        String safeUserId = ensureNonNull(userId, "userId");
        Pageable safePageable = ensureNonNull(pageable, "pageable");

        User user = userRepository.findById(safeUserId)
            .orElseThrow(() -> new ResourceNotFoundException("Usuário não encontrado"));
        
        List<Certificate> allCertificates = certificateRepository.findByUser(user);
        LocalDate now = LocalDate.now();
        LocalDate thirtyDaysFromNow = now.plusDays(30);
        
        // Aplicar filtros
        List<Certificate> filtered = allCertificates;
        
        if (status != null && !status.equalsIgnoreCase("all")) {
            switch (status.toLowerCase()) {
                case "active":
                    filtered = allCertificates.stream()
                        .filter(cert -> cert.getStatus() == CertificateStatus.ACTIVE 
                            && cert.getExpireDate().isAfter(now))
                        .collect(java.util.stream.Collectors.toList());
                    break;
                case "expiring":
                    filtered = allCertificates.stream()
                        .filter(cert -> cert.getStatus() == CertificateStatus.ACTIVE
                            && cert.getExpireDate().isAfter(now)
                            && cert.getExpireDate().isBefore(thirtyDaysFromNow))
                        .collect(java.util.stream.Collectors.toList());
                    break;
                case "revoked":
                    filtered = allCertificates.stream()
                        .filter(cert -> cert.getStatus() == CertificateStatus.REVOKED)
                        .collect(java.util.stream.Collectors.toList());
                    break;
            }
        }
        
        // Converter para Page
        int start = (int) safePageable.getOffset();
        int end = Math.min((start + safePageable.getPageSize()), filtered.size());
        List<Certificate> pageContent;
        if (start >= end) {
            pageContent = ensureNonNull(java.util.Collections.<Certificate>emptyList(), "pageContent");
        } else {
            pageContent = ensureNonNull(filtered.subList(start, end), "pageContent");
        }
        
        Page<Certificate> certificates = new org.springframework.data.domain.PageImpl<>(
            pageContent, safePageable, filtered.size());
        
        return certificates.map(this::mapToSummaryResponse);
    }
    
    @Override
    @Transactional(readOnly = true)
    public CertificateStatsResponse getUserCertificateStats(String userId) {
        log.info("Obtendo estatísticas de certificados do usuário {}", userId);

        String safeUserId = ensureNonNull(userId, "userId");

        User user = userRepository.findById(safeUserId)
            .orElseThrow(() -> new ResourceNotFoundException("Usuário não encontrado"));
        
        List<Certificate> allCertificates = certificateRepository.findByUser(user);
        LocalDate now = LocalDate.now();
        LocalDate thirtyDaysFromNow = now.plusDays(30);
        
        // Calcular estatísticas
        long total = allCertificates.size();
        
        long active = allCertificates.stream()
            .filter(cert -> cert.getStatus() == CertificateStatus.ACTIVE 
                && cert.getExpireDate().isAfter(now))
            .count();
        
        long expiringSoon = allCertificates.stream()
            .filter(cert -> cert.getStatus() == CertificateStatus.ACTIVE
                && cert.getExpireDate().isAfter(now)
                && cert.getExpireDate().isBefore(thirtyDaysFromNow))
            .count();
        
        long expired = allCertificates.stream()
            .filter(cert -> cert.getExpireDate().isBefore(now) || cert.getExpireDate().isEqual(now))
            .count();
        
        long revoked = allCertificates.stream()
            .filter(cert -> cert.getStatus() == CertificateStatus.REVOKED)
            .count();
        
        // Determinar nível profissional
        String professionalLevel;
        if (total == 0) {
            professionalLevel = "Beginner";
        } else if (total >= 5) {
            professionalLevel = "Expert";
        } else if (total >= 3) {
            professionalLevel = "Advanced";
        } else {
            professionalLevel = "Intermediate";
        }
        
        return CertificateStatsResponse.builder()
            .total(total)
            .active(active)
            .expiringSoon(expiringSoon)
            .expired(expired)
            .revoked(revoked)
            .professionalLevel(professionalLevel)
            .build();
    }
    
    @Override
    @Transactional(readOnly = true)
    public Page<CertificateSummaryResponse> getCertificationCertificates(
        String certificationId, Pageable pageable) {
        log.info("Listando certificados da certificação {}", certificationId);

        String safeCertificationId = ensureNonNull(certificationId, "certificationId");
        Pageable safePageable = ensureNonNull(pageable, "pageable");

        Certification certification = certificationRepository.findById(safeCertificationId)
            .orElseThrow(() -> new ResourceNotFoundException("Certificação não encontrada"));
            
        Page<Certificate> certificates = certificateRepository.findByCertification(certification, safePageable);
        
        return certificates.map(this::mapToSummaryResponse);
    }
    
    @Override
    @Transactional(readOnly = true)
    public Page<CertificateSummaryResponse> getAllCertificates(Pageable pageable) {
        log.info("Listando todos os certificados (paginado)");
        
        Pageable safePageable = ensureNonNull(pageable, "pageable");

        Page<Certificate> certificates = certificateRepository.findAll(safePageable);
        
        return certificates.map(this::mapToSummaryResponse);
    }
    
    @Override
    @Transactional
    public String generateCertificatePdf(String certificateId) {
        log.info("Gerando PDF do certificado {}", certificateId);

        String safeCertificateId = ensureNonNull(certificateId, "certificateId");

        Certificate certificate = certificateRepository.findById(safeCertificateId)
            .orElseThrow(() -> new ResourceNotFoundException("Certificado não encontrado"));

        CertificateTemplate template = certificate.getTemplate();
        if (template == null) {
            throw new BadRequestException("Certificado não possui template associado");
        }

        Certificate updatedCertificate = regenerateAssetsAndPersist(certificate, template);

        return updatedCertificate.getPdfUrl();
    }

    @Override
    @Transactional
    public CertificateDetailResponse regenerateCertificateAssets(String certificateId) {
        log.info("Regenerando artefatos do certificado {}", certificateId);

        String safeCertificateId = ensureNonNull(certificateId, "certificateId");

        Certificate certificate = certificateRepository.findById(safeCertificateId)
            .orElseThrow(() -> new ResourceNotFoundException("Certificado não encontrado"));

        CertificateTemplate template = certificate.getTemplate();
        if (template == null) {
            throw new BadRequestException("Certificado não possui template associado");
        }

        Certificate updatedCertificate = regenerateAssetsAndPersist(certificate, template);
        return mapToDetailResponse(updatedCertificate);
    }
    
    @Override
    @Transactional
    public void processExpiringCertificates() {
        log.info("Processando certificados prestes a expirar");
        
        // Busca certificados que irão expirar nos próximos 30 dias
        LocalDate startDate = LocalDate.now();
        LocalDate endDate = startDate.plusDays(30);
        
        List<Certificate> expiringCertificates = 
            certificateRepository.findExpiringCertificates(startDate, endDate);
            
        log.info("Encontrados {} certificados prestes a expirar", expiringCertificates.size());
        
        for (Certificate certificate : expiringCertificates) {
            // Envia notificação ao usuário
            notificationService.sendNotification(
                certificate.getUser().getId(),
                "Certificate Expiring Soon",
                "Your certificate for " + certificate.getCertification().getName() +
                    " expires on " + certificate.getExpireDate(),
                NotificationType.CERTIFICATE_EXPIRING,
                "/app/certificates",
                "View Certificate",
                "CERTIFICATE",
                certificate.getId()
            );
        }
    }
    
    @Override
    @Transactional
    public CertificateDetailResponse autoIssueCertificateForAttempt(String attemptId) {
        log.info("Emitindo certificado automaticamente para tentativa {}", attemptId);
        
        String safeAttemptId = ensureNonNull(attemptId, "attemptId");

        Attempt attempt = attemptRepository.findById(safeAttemptId)
            .orElseThrow(() -> new ResourceNotFoundException("Tentativa de exame não encontrada"));

        if (attempt.getAttemptType() != AttemptType.OFFICIAL) {
            log.info("Tentativa {} não é oficial. Certificados automáticos não serão emitidos.", attemptId);
            return null;
        }

        if (!attempt.isPassed()) {
            log.info("Tentativa {} não foi aprovada, não será emitido certificado", attemptId);
            return null;
        }

        // Verifica se já existe um certificado para esta tentativa
        Optional<Certificate> existingCertificate =
            certificateRepository.findFirstByAttempt_IdOrderByIssueDateDesc(safeAttemptId);

        if (existingCertificate.isPresent()) {
            log.info("Já existe um certificado para esta tentativa");
            return mapToDetailResponse(existingCertificate.get());
        }
        
        // Delega para o novo método que não requer redundância de parâmetros
        try {
            return issueCertificateForApprovedAttempt(safeAttemptId);
        } catch (Exception e) {
            log.error("Erro ao emitir certificado para tentativa {}", attemptId, e);
            return null;
        }
    }

    @Override
    @Transactional
    public CertificateDetailResponse issueCertificateForApprovedAttempt(String attemptId) {
        log.info("Emitindo certificado para tentativa aprovada {}", attemptId);

        String safeAttemptId = ensureNonNull(attemptId, "attemptId");

        Attempt attempt = attemptRepository.findById(safeAttemptId)
            .orElseThrow(() -> new ResourceNotFoundException("Tentativa de exame não encontrada"));

        // Validações
        if (!attempt.isPassed()) {
            throw new BadRequestException("Apenas tentativas aprovadas podem ter certificado emitido");
        }

        if (attempt.getAttemptType() != AttemptType.OFFICIAL) {
            throw new BadRequestException("Apenas tentativas oficiais podem ter certificado emitido");
        }

        // Extrai dados da tentativa
        User user = attempt.getUser();
        Certification certification = attempt.getCertification();

        // Verifica se já existe um certificado ativo para este usuário e certificação
        boolean hasCertificate = certificateRepository.existsByUserAndCertificationAndStatusAndExpireDateAfter(
            user, certification, CertificateStatus.ACTIVE, LocalDate.now());

        if (hasCertificate) {
            throw new BadRequestException("Usuário já possui um certificado ativo para esta certificação");
        }

        // Seleciona o template ativo mais recente
        CertificateTemplate template = templateRepository
            .findFirstByCertificationAndActiveTrueOrderByCreatedAtDesc(certification)
            .orElseThrow(() -> new BadRequestException("Não há template ativo disponível para esta certificação"));

        if (!StringUtils.hasText(template.getPptxPath())) {
            throw new BadRequestException("Template ativo não possui arquivo associado");
        }

        // Calcula datas: emissão = hoje, expiração = hoje + validade da certificação
        LocalDate issueDate = LocalDate.now();
        LocalDate expireDate = issueDate.plusYears(certification.getValidityYears());

        // Gera números de série e código de verificação
        String serialNumber = generateSerialNumber(certification.getCode());
        String verificationCode = generateVerificationCode();

        // Cria o certificado
        Certificate certificate = Certificate.builder()
            .user(user)
            .certification(certification)
            .attempt(attempt)
            .template(template)
            .serialNumber(serialNumber)
            .verificationCode(verificationCode)
            .issueDate(issueDate)
            .expireDate(expireDate)
            .status(CertificateStatus.ACTIVE)
            .build();

        Certificate savedCertificate = certificateRepository.save(ensureNonNull(certificate, "certificate"));

        if (TransactionSynchronizationManager.isSynchronizationActive()) {
            TransactionSynchronizationManager.registerSynchronization(new TransactionSynchronization() {
                @Override
                public void afterCommit() {
                    String generatedCertificateId = ensureNonNull(savedCertificate.getId(), "certificateId");
                    certificateAssetGenerationJob.generateAssetsAsync(generatedCertificateId);
                }
            });
        } else {
            String generatedCertificateId = ensureNonNull(savedCertificate.getId(), "certificateId");
            certificateAssetGenerationJob.generateAssetsAsync(generatedCertificateId);
        }

        // Envia notificação ao usuário
        notificationService.sendNotification(
            user.getId(),
            "Certificate Issued",
            "Your certificate for " + certification.getName() + " has been issued successfully!",
            NotificationType.CERTIFICATE_ISSUED,
            "/app/certificates",
            "View Certificate",
            "CERTIFICATE",
            savedCertificate.getId()
        );

        return mapToDetailResponse(savedCertificate);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<CertificateDetailResponse> findCertificateByAttempt(String attemptId) {
        String safeAttemptId = ensureNonNull(attemptId, "attemptId");
        return certificateRepository.findFirstByAttempt_IdOrderByIssueDateDesc(safeAttemptId)
                .map(this::mapToDetailResponse);
    }
    
    // Métodos auxiliares
    
    @NonNull
    private static <T> T ensureNonNull(T value, String name) {
        return Objects.requireNonNull(value, name + " must not be null");
    }

    private String generateSerialNumber(String certificationCode) {
        // Formato: CODE-YEAR-RANDOM
        return certificationCode + "-" 
            + LocalDate.now().getYear() + "-" 
            + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }
    
    private String generateVerificationCode() {
        // Gera um código alfanumérico de 12 caracteres
        return UUID.randomUUID().toString()
            .replaceAll("-", "")
            .substring(0, 12)
            .toUpperCase();
    }

    private @NonNull Certificate applyGeneratedAssets(@NonNull Certificate certificate, @NonNull GeneratedAssets assets) {
        certificate.setAssetVersion(assets.getAssetVersion());
        certificate.setPdfPath(assets.getPdfPath());
        certificate.setPreviewPath(assets.getPreviewPath());
        certificate.setPdfUrl(assets.getPdfUrl());
        certificate.setImageUrl(assets.getPreviewUrl());
        return certificate;
    }

    private Certificate regenerateAssetsAndPersist(Certificate certificate, CertificateTemplate template) {
        GeneratedAssets assets = ensureNonNull(
            certificateAssetService.generateAssets(certificate, template),
            "generated assets");
        Certificate updatedCertificate = applyGeneratedAssets(certificate, assets);
        return certificateRepository.save(updatedCertificate);
    }
    
    // Mappers
    
    private CertificateVerificationResponse mapToVerificationResponse(Certificate certificate) {
        Certification certification = certificate.getCertification();
        User user = certificate.getUser();
        LocalDate today = LocalDate.now();

        LocalDate expireDate = certificate.getExpireDate();
        CertificateStatus status = certificate.getStatus();
        boolean expiredByDate = expireDate != null && expireDate.isBefore(today);
        boolean valid = status == CertificateStatus.ACTIVE && !expiredByDate;

        String message;
        if (status == CertificateStatus.REVOKED) {
            message = "Certificate has been revoked.";
        } else if (status == CertificateStatus.SUSPENDED) {
            message = "Certificate is currently suspended.";
        } else if (status == CertificateStatus.EXPIRED || expiredByDate) {
            message = expireDate != null
                ? "Certificate expired on " + expireDate + "."
                : "Certificate is no longer valid because it has expired.";
        } else if (valid) {
            message = "Certificate is active and valid.";
        } else {
            message = "Certificate status: " + status + ".";
        }

        return CertificateVerificationResponse.builder()
            .valid(valid)
            .message(message)
            .serialNumber(certificate.getSerialNumber())
            .verificationCode(certificate.getVerificationCode())
            .issueDate(certificate.getIssueDate())
            .expireDate(expireDate)
            .status(status)
            .holderName(user.getName())
            .holderEmail(user.getEmail())
            .certificationTitle(certification.getTitle())
            .certificationCode(certification.getCode())
            .certificationId(certification.getId())
            .certificationLevel(certification.getLevel() != null ? certification.getLevel().name() : null)
            .revocationReason(certificate.getRevocationReason())
            .revokedAt(certificate.getRevokedAt())
            .build();
    }

    private CertificateDetailResponse mapToDetailResponse(Certificate certificate) {
        CertificateDetailResponse response = new CertificateDetailResponse();
        response.setId(certificate.getId());
        response.setSerialNumber(certificate.getSerialNumber());
        response.setVerificationCode(certificate.getVerificationCode());
        response.setIssueDate(certificate.getIssueDate());
        response.setExpireDate(certificate.getExpireDate());
        response.setStatus(certificate.getStatus());
        response.setRevocationReason(certificate.getRevocationReason());
        
        // Dados do usuário
        User user = certificate.getUser();
        response.setUserId(user.getId());
        response.setUserName(user.getName());
        response.setUserEmail(user.getEmail());
        
        // Dados da certificação
        Certification certification = certificate.getCertification();
        response.setCertificationId(certification.getId());
        response.setCertificationName(certification.getName());
        response.setCertificationCode(certification.getCode());
        response.setCertificationDescription(certification.getDescription());
        
        // Dados da tentativa (se existir)
        Attempt attempt = certificate.getAttempt();
        if (attempt != null) {
            response.setAttemptId(attempt.getId());
            response.setAttemptScore(attempt.getScore() != null ? attempt.getScore().intValue() : null);
            response.setAttemptDate(attempt.getCompletedAt().toLocalDate());
        }
        
        // Dados do template
        CertificateTemplate template = certificate.getTemplate();
        if (template != null) {
            response.setTemplateId(template.getId());
            response.setTemplateName(template.getName());
        }
        
        // URLs
        response.setPdfUrl(certificate.getPdfUrl());
        response.setImageUrl(certificate.getImageUrl());
        response.setPreviewUrl(certificate.getImageUrl());
        response.setAssetVersion(certificate.getAssetVersion());
        response.setIssuedBy(certificate.getIssuedBy());
        response.setRevokedBy(certificate.getRevokedBy());
        response.setRevokedAt(certificate.getRevokedAt());
        
        // Metadados
        response.setMetadata(certificate.getMetadata());
        
        // Timestamps
        response.setCreatedAt(certificate.getCreatedAt());
        response.setUpdatedAt(certificate.getUpdatedAt());
        
        return response;
    }
    
    private CertificateSummaryResponse mapToSummaryResponse(Certificate certificate) {
        return CertificateSummaryResponse.builder()
            .id(certificate.getId())
            .serialNumber(certificate.getSerialNumber())
            .verificationCode(certificate.getVerificationCode())
            .issueDate(certificate.getIssueDate())
            .expireDate(certificate.getExpireDate())
            .status(certificate.getStatus())
            .userId(certificate.getUser().getId())
            .userName(certificate.getUser().getName())
            .userEmail(certificate.getUser().getEmail())
            .certificationId(certificate.getCertification().getId())
            .certificationName(certificate.getCertification().getName())
            .certificationCode(certificate.getCertification().getCode())
            .pdfUrl(certificate.getPdfUrl())
            .imageUrl(certificate.getImageUrl())
            .previewUrl(certificate.getImageUrl())
            .issuedBy(certificate.getIssuedBy())
            .revokedBy(certificate.getRevokedBy())
            .revokedAt(certificate.getRevokedAt())
            .assetVersion(certificate.getAssetVersion())
            .build();
    }
}