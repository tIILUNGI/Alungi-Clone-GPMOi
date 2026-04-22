package com.example.portal.certificate.service;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Stream;

import javax.imageio.ImageIO;

import org.apache.commons.io.FilenameUtils;
import org.apache.poi.xslf.usermodel.XMLSlideShow;
import org.apache.poi.xslf.usermodel.XSLFGroupShape;
import org.apache.poi.xslf.usermodel.XSLFShape;
import org.apache.poi.xslf.usermodel.XSLFSlide;
import org.apache.poi.xslf.usermodel.XSLFTable;
import org.apache.poi.xslf.usermodel.XSLFTableCell;
import org.apache.poi.xslf.usermodel.XSLFTextShape;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import com.example.portal.config.AppProperties;
import com.example.portal.exception.BusinessException;
import com.example.portal.exception.BadRequestException;

import lombok.Builder;
import lombok.Value;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class CertificateTemplateStorageService {

    private static final List<String> REQUIRED_PLACEHOLDERS = List.of(
            "{{CANDIDATE_NAME}}",
            "{{CERT_NUMBER}}",
            "{{ISSUE_DATE}}",
            "{{EXPIRE_DATE}}"
    );

    private final Path basePath;
    private final String templatesDir;
    private final String previewsDir;

    public CertificateTemplateStorageService(AppProperties appProperties) {
        AppProperties.FileStorage storage = appProperties.getFileStorage();
        this.basePath = Paths.get(storage.getBasePath()).toAbsolutePath().normalize();
        this.templatesDir = storage.getTemplatesDir();
        this.previewsDir = storage.getTemplatePreviewsDir();
    }

    public StoredTemplate storeTemplate(String certificationId, MultipartFile file) {
        validateFile(file);
        try {
            Path templateDir = resolveUnderBase(templatesDir, certificationId);
            Files.createDirectories(templateDir);

            String extension = FilenameUtils.getExtension(file.getOriginalFilename());
            String baseName = FilenameUtils.getBaseName(file.getOriginalFilename());
            String sanitizedBase = sanitize(baseName);
            String fileName = sanitizedBase + "-" + UUID.randomUUID() + "." + extension;

            Path storedFile = templateDir.resolve(fileName);
            try (InputStream inputStream = file.getInputStream()) {
                Files.copy(inputStream, storedFile);
            }

            try (XMLSlideShow slideShow = new XMLSlideShow(Files.newInputStream(storedFile))) {
                validatePlaceholders(slideShow);
                Path previewDir = resolveUnderBase(previewsDir, certificationId);
                Files.createDirectories(previewDir);
                Path previewFile = previewDir.resolve(sanitizedBase + "-" + UUID.randomUUID() + ".png");
                renderPreview(slideShow, previewFile);

                return StoredTemplate.builder()
                        .pptxPath(relativize(storedFile))
                        .previewPath(relativize(previewFile))
                        .originalFilename(file.getOriginalFilename())
                        .storedAt(Instant.now())
                        .build();
            }
        } catch (IOException ex) {
            throw new BadRequestException("Erro ao processar template de certificado", ex);
        }
    }

    public void deleteIfExists(String relativePath) {
        if (!StringUtils.hasText(relativePath)) {
            return;
        }
        Path filePath = basePath.resolve(relativePath);
        try {
            Files.deleteIfExists(filePath);
        } catch (IOException ex) {
            log.warn("Failed to delete stored template asset {}", filePath, ex);
        }
    }

    private void validateFile(MultipartFile file) {
        if (file == null || file.isEmpty()) {
            throw new BadRequestException("O arquivo do template é obrigatório");
        }
        String extension = FilenameUtils.getExtension(file.getOriginalFilename());
        if (!"pptx".equalsIgnoreCase(extension)) {
            throw new BadRequestException("Apenas arquivos .pptx são suportados para templates de certificados");
        }
    }

    private void validatePlaceholders(XMLSlideShow slideShow) {
    List<String> missingPlaceholders = REQUIRED_PLACEHOLDERS.stream()
        .filter(placeholder -> !containsPlaceholder(slideShow, placeholder))
        .toList();

    if (!missingPlaceholders.isEmpty()) {
        Map<String, Object> details = Map.of(
            "expectedPlaceholders", REQUIRED_PLACEHOLDERS,
            "missingPlaceholders", missingPlaceholders
        );
        throw new BusinessException(
            "certificate.template.missing_placeholders",
            "Template inválido: placeholders obrigatórios não encontrados.",
            details
        );
        }
    }

    private boolean containsPlaceholder(XMLSlideShow slideShow, String placeholder) {
        String normalizedPlaceholder = normalizePlaceholder(placeholder);
        for (XSLFSlide slide : slideShow.getSlides()) {
            for (XSLFShape shape : slide.getShapes()) {
                if (containsPlaceholder(shape, placeholder, normalizedPlaceholder)) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean containsPlaceholder(XSLFShape shape, String placeholder, String normalizedPlaceholder) {
        if (shape instanceof XSLFTextShape textShape) {
            if (textContainsPlaceholder(textShape.getText(), placeholder, normalizedPlaceholder)) {
                return true;
            }
            if (textShape.getTextParagraphs() != null) {
                for (var paragraph : textShape.getTextParagraphs()) {
                    if (textContainsPlaceholder(paragraph.getText(), placeholder, normalizedPlaceholder)) {
                        return true;
                    }
                }
            }
        } else if (shape instanceof XSLFTable table) {
            for (var row : table.getRows()) {
                for (XSLFTableCell cell : row.getCells()) {
                    if (textContainsPlaceholder(cell.getText(), placeholder, normalizedPlaceholder)) {
                        return true;
                    }
                    if (cell.getTextParagraphs() != null) {
                        for (var paragraph : cell.getTextParagraphs()) {
                            if (textContainsPlaceholder(paragraph.getText(), placeholder, normalizedPlaceholder)) {
                                return true;
                            }
                        }
                    }
                }
            }
        } else if (shape instanceof XSLFGroupShape groupShape) {
            for (XSLFShape child : groupShape.getShapes()) {
                if (containsPlaceholder(child, placeholder, normalizedPlaceholder)) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean textContainsPlaceholder(String text, String placeholder, String normalizedPlaceholder) {
        if (!StringUtils.hasText(text)) {
            return false;
        }
        if (text.contains(placeholder)) {
            return true;
        }
        String normalizedText = normalizePlaceholder(text);
        return StringUtils.hasText(normalizedText) && normalizedText.contains(normalizedPlaceholder);
    }

    private String normalizePlaceholder(String value) {
        if (value == null) {
            return "";
        }
        return value.replaceAll("\\s+", "");
    }

    private void renderPreview(XMLSlideShow slideShow, Path targetFile) throws IOException {
        var pageSize = slideShow.getPageSize();
        int width = Math.max(pageSize.width, 1);
        int height = Math.max(pageSize.height, 1);
        int scale = 2; // Improve rendering quality

        BufferedImage img = new BufferedImage(width * scale, height * scale, BufferedImage.TYPE_INT_ARGB);
        Graphics2D graphics = img.createGraphics();
        try {
            graphics.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            graphics.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
            graphics.scale(scale, scale);
            graphics.setPaint(Color.WHITE);
            graphics.fillRect(0, 0, width, height);

            XSLFSlide slide = slideShow.getSlides().get(0);
            slide.draw(graphics);
        } finally {
            graphics.dispose();
        }

        Files.createDirectories(targetFile.getParent());
        ImageIO.write(img, "png", targetFile.toFile());
    }

    private Path resolveUnderBase(String firstSegment, String certificationId) {
        Path directory = basePath.resolve(firstSegment);
        if (StringUtils.hasText(certificationId)) {
            directory = directory.resolve(certificationId);
        }
        return directory.normalize();
    }

    private String relativize(Path path) {
        Path relative = basePath.relativize(path.toAbsolutePath().normalize());
        return Stream.of(relative.toString().split("\\\\|/"))
                .filter(StringUtils::hasText)
                .reduce((a, b) -> a + "/" + b)
                .orElse(relative.toString());
    }

    private String sanitize(String input) {
        if (!StringUtils.hasText(input)) {
            return "template";
        }
        return input.replaceAll("[^a-zA-Z0-9-_]", "-");
    }

    @Value
    @Builder
    public static class StoredTemplate {
        String pptxPath;
        String previewPath;
        String originalFilename;
        Instant storedAt;
    }
}
