package com.example.portal.certificate.service.impl;

import com.example.portal.certificate.CertificateTemplate;
import com.example.portal.certificate.dto.CertificateTemplateRequest;
import com.example.portal.certificate.dto.CertificateTemplateResponse;
import com.example.portal.certificate.repository.CertificateTemplateRepository;
import com.example.portal.certificate.service.CertificateTemplateService;
import com.example.portal.certificate.service.CertificateTemplateStorageService;
import com.example.portal.certificate.service.CertificateTemplateStorageService.StoredTemplate;
import com.example.portal.certification.Certification;
import com.example.portal.certification.repository.CertificationRepository;
import com.example.portal.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * Implementação do serviço de gerenciamento de templates de certificados
 */
@Service
@RequiredArgsConstructor
@Slf4j
@SuppressWarnings("nullness")
public class CertificateTemplateServiceImpl implements CertificateTemplateService {

    private final CertificateTemplateRepository templateRepository;
    private final CertificationRepository certificationRepository;
    private final CertificateTemplateStorageService templateStorageService;

    @Value("${app.upload.base-url:http://localhost:8080}")
    private String uploadBaseUrl;
    
    @Override
    @Transactional
    @SuppressWarnings("nullness")
    public CertificateTemplateResponse createTemplate(CertificateTemplateRequest request) {
        log.info("Criando novo template de certificado para certificação {}", request.getCertificationId());
    String certificationId = Objects.requireNonNull(request.getCertificationId(), "certificationId");
    Certification certification = getCertificationOrThrow(certificationId);

        boolean active = request.getActive() == null || Boolean.TRUE.equals(request.getActive());

        CertificateTemplate template = CertificateTemplate.builder()
            .certification(certification)
            .name(request.getName())
            .description(request.getDescription())
            .active(active)
            .templateVersion(resolveNextTemplateVersion(certification))
            .build();

    template = Objects.requireNonNull(template, "template");
    templateRepository.save(template);
        CertificateTemplate persistedTemplate = templateRepository.findByIdWithCertification(template.getId())
            .orElseThrow(() -> new IllegalStateException("Template salvo não encontrado"));
        if (Boolean.TRUE.equals(persistedTemplate.getActive())) {
            deactivateOtherTemplates(certification, persistedTemplate.getId());
        }
        return mapToResponse(persistedTemplate);
    }
    
    @Override
    @Transactional
    public CertificateTemplateResponse updateTemplate(String templateId, CertificateTemplateRequest request) {
        templateId = Objects.requireNonNull(templateId, "templateId");
        log.info("Atualizando template de certificado {}", templateId);
        CertificateTemplate template = templateRepository.findByIdWithCertification(templateId)
            .orElseThrow(() -> new ResourceNotFoundException("Template de certificado não encontrado"));

        Certification certification = template.getCertification();
        if (!template.getCertification().getId().equals(request.getCertificationId())) {
            certification = getCertificationOrThrow(request.getCertificationId());
            template.setCertification(certification);
        }

        template.setName(request.getName());
        template.setDescription(request.getDescription());
        if (request.getActive() != null) {
            template.setActive(request.getActive());
        }

        templateRepository.save(template);
        CertificateTemplate persistedTemplate = templateRepository.findByIdWithCertification(template.getId())
            .orElseThrow(() -> new IllegalStateException("Template salvo não encontrado"));
        if (Boolean.TRUE.equals(persistedTemplate.getActive())) {
            deactivateOtherTemplates(certification, persistedTemplate.getId());
        }
        return mapToResponse(persistedTemplate);
    }
    
    @Override
    public CertificateTemplateResponse getTemplateById(String templateId) {
        templateId = Objects.requireNonNull(templateId, "templateId");
        log.info("Buscando template de certificado {}", templateId);
        
        CertificateTemplate template = templateRepository.findById(templateId)
            .orElseThrow(() -> new ResourceNotFoundException("Template de certificado não encontrado"));
            
        return mapToResponse(template);
    }
    
    @Override
    public List<CertificateTemplateResponse> getAllTemplates() {
        log.info("Listando todos os templates de certificados");
        return templateRepository.findAllWithCertification().stream()
            .map(this::mapToResponse)
            .collect(Collectors.toList());
    }
    
    @Override
    public List<CertificateTemplateResponse> getTemplatesByCertification(String certificationId) {
        certificationId = Objects.requireNonNull(certificationId, "certificationId");
        log.info("Listando templates ativos para certificação {}", certificationId);
        Certification certification = getCertificationOrThrow(certificationId);
        return templateRepository.findByCertificationAndActiveTrue(certification).stream()
            .map(this::mapToResponse)
            .collect(Collectors.toList());
    }
    
    @Override
    @Transactional
    public CertificateTemplateResponse setTemplateActive(String templateId, boolean active) {
        templateId = Objects.requireNonNull(templateId, "templateId");
        log.info("{}ando template de certificado {}", active ? "Ativ" : "Desativ", templateId);
        CertificateTemplate template = templateRepository.findByIdWithCertification(templateId)
            .orElseThrow(() -> new ResourceNotFoundException("Template de certificado não encontrado"));

        template.setActive(active);
        CertificateTemplate savedTemplate = templateRepository.save(template);
        if (active) {
            deactivateOtherTemplates(savedTemplate.getCertification(), savedTemplate.getId());
        }
        return mapToResponse(savedTemplate);
    }
    
    @Override
    @Transactional
    public CertificateTemplateResponse uploadTemplateFile(String templateId, MultipartFile file) {
        templateId = Objects.requireNonNull(templateId, "templateId");
        log.info("Realizando upload de arquivo para o template {}", templateId);

        CertificateTemplate template = templateRepository.findByIdWithCertification(templateId)
            .orElseThrow(() -> new ResourceNotFoundException("Template de certificado não encontrado"));

        String previousPptx = template.getPptxPath();
        String previousPreview = template.getPreviewPath();

        StoredTemplate storedTemplate = templateStorageService
            .storeTemplate(template.getCertification().getId(), file);

        template.setOriginalFilename(storedTemplate.getOriginalFilename());
        template.setPptxPath(storedTemplate.getPptxPath());
        template.setPreviewPath(storedTemplate.getPreviewPath());

        CertificateTemplate savedTemplate = templateRepository.save(template);

        templateStorageService.deleteIfExists(previousPptx);
        templateStorageService.deleteIfExists(previousPreview);

        return mapToResponse(savedTemplate);
    }

    @Override
    @Transactional
    public void deleteTemplate(String templateId) {
        templateId = Objects.requireNonNull(templateId, "templateId");
        log.info("Excluindo template de certificado {}", templateId);
        
        CertificateTemplate template = templateRepository.findById(templateId)
            .orElseThrow(() -> new ResourceNotFoundException("Template de certificado não encontrado"));

        String pptxPath = template.getPptxPath();
        String previewPath = template.getPreviewPath();

        templateRepository.delete(template);
        templateStorageService.deleteIfExists(pptxPath);
        templateStorageService.deleteIfExists(previewPath);
    }
    
    @Override
    public CertificateTemplateResponse getActiveTemplateByCertification(String certificationId) {
        certificationId = Objects.requireNonNull(certificationId, "certificationId");
        log.info("Buscando template ativo mais recente para certificação {}", certificationId);
        Certification certification = getCertificationOrThrow(certificationId);
        return templateRepository.findFirstByCertificationAndActiveTrueOrderByCreatedAtDesc(certification)
            .map(this::mapToResponse)
            .orElse(null);
    }
    
    private Certification getCertificationOrThrow(String certificationId) {
        certificationId = Objects.requireNonNull(certificationId, "certificationId");
        return certificationRepository.findById(certificationId)
            .orElseThrow(() -> new ResourceNotFoundException("Certificação não encontrada"));
    }

    private void deactivateOtherTemplates(Certification certification, String templateIdToKeep) {
        List<CertificateTemplate> activeTemplates = templateRepository.findByCertificationAndActiveTrue(certification);
        boolean changed = false;
        for (CertificateTemplate template : activeTemplates) {
            if (!Objects.equals(template.getId(), templateIdToKeep)) {
                template.setActive(false);
                changed = true;
            }
        }
        if (changed) {
            templateRepository.saveAll(Objects.requireNonNull(activeTemplates));
        }
    }

    private long resolveNextTemplateVersion(Certification certification) {
        return templateRepository.findByCertification(certification).stream()
            .map(CertificateTemplate::getTemplateVersion)
            .filter(Objects::nonNull)
            .mapToLong(Long::longValue)
            .max()
            .orElse(0L) + 1L;
    }

    private String buildPublicUrl(String relativePath) {
        if (!StringUtils.hasText(relativePath)) {
            return null;
        }
        if (!StringUtils.hasText(relativePath)) {
            return null;
        }
        String sanitizedPath = relativePath.startsWith("/") ? relativePath.substring(1) : relativePath;
        String baseUrl = StringUtils.hasText(uploadBaseUrl) ? uploadBaseUrl : "";
        if (baseUrl.endsWith("/")) {
            baseUrl = baseUrl.substring(0, baseUrl.length() - 1);
        }
        return baseUrl + "/api/uploads/storage/" + sanitizedPath;
    }

    // Mapper

    private CertificateTemplateResponse mapToResponse(CertificateTemplate template) {
        Certification certification = template.getCertification();
        String certificationId = certification != null ? certification.getId() : null;
        String certificationName = null;
        if (certification != null) {
            certificationName = StringUtils.hasText(certification.getName())
                ? certification.getName()
                : certification.getCode();
        }

        return CertificateTemplateResponse.builder()
            .id(template.getId())
            .certificationId(certificationId)
            .certificationName(certificationName)
            .name(template.getName())
            .description(template.getDescription())
            .active(template.getActive())
            .originalFilename(template.getOriginalFilename())
            .pptxUrl(buildPublicUrl(template.getPptxPath()))
            .previewUrl(buildPublicUrl(template.getPreviewPath()))
            .templateVersion(template.getTemplateVersion())
            .optimisticLockVersion(template.getVersion())
            .createdAt(template.getCreatedAt())
            .updatedAt(template.getUpdatedAt())
            .build();
    }
}