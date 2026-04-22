package com.example.portal.certificate.service.impl;

import com.example.portal.certificate.Certificate;
import com.example.portal.certificate.repository.CertificateRepository;
import com.example.portal.certificate.service.CertificateAssetService;
import com.example.portal.certificate.service.CertificateAssetService.GeneratedAssets;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.lang.NonNull;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

@Component
@RequiredArgsConstructor
@Slf4j
public class CertificateAssetGenerationJob {

    private final CertificateRepository certificateRepository;
    private final CertificateAssetService certificateAssetService;

    @Async
    @Transactional
    public void generateAssetsAsync(@NonNull String certificateId) {
        certificateRepository.findById(certificateId).ifPresent(certificate -> {
            if (certificate.getTemplate() == null || !StringUtils.hasText(certificate.getTemplate().getPptxPath())) {
                log.warn("Certificado {} não possui template válido para geração de artefatos", certificateId);
                return;
            }
            try {
                GeneratedAssets assets = certificateAssetService.generateAssets(certificate, certificate.getTemplate());
                populateCertificateWithAssets(certificate, assets);
                certificateRepository.save(certificate);
            } catch (Exception ex) {
                log.error("Falha ao gerar artefatos do certificado {}", certificateId, ex);
            }
        });
    }

    private void populateCertificateWithAssets(Certificate certificate, GeneratedAssets assets) {
        certificate.setAssetVersion(assets.getAssetVersion());
        certificate.setPdfPath(assets.getPdfPath());
        certificate.setPreviewPath(assets.getPreviewPath());
        certificate.setPdfUrl(assets.getPdfUrl());
        certificate.setImageUrl(assets.getPreviewUrl());
    }
}
