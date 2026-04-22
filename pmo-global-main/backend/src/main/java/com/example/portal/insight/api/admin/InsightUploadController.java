package com.example.portal.insight.api.admin;

import com.example.portal.exception.BadRequestException;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;

/**
 * Controller para upload de imagens e documentos de insights e avatares de autores.
 */
@RestController
@RequestMapping("/api/admin/insights")
@RequiredArgsConstructor
@Slf4j
@PreAuthorize("hasRole('ADMIN')")
@Tag(name = "Admin - Insight Uploads", description = "Upload de ficheiros para insights e autores")
public class InsightUploadController {

    @Value("${app.base-url:http://localhost:8080}")
    private String baseUrl;

    @Value("${app.upload.insights.images.path:uploads/insights/images}")
    private String insightImagesPath;

    @Value("${app.upload.insights.documents.path:uploads/insights/documents}")
    private String insightDocumentsPath;

    @Value("${app.upload.avatar-dir:uploads/avatars}")
    private String avatarUploadDir;

    private static final long MAX_IMAGE_SIZE_MB = 20;
    private static final long MAX_DOCUMENT_SIZE_MB = 50;

    @PostMapping("/upload-image")
    @Operation(summary = "Upload de imagem de destaque para um insight")
    public ResponseEntity<Map<String, String>> uploadInsightImage(
            @RequestParam("file") MultipartFile file
    ) {
        try {
            validateImageFile(file);
            String fileName = generateFileName("insight-img", getFileExtension(
                    Objects.requireNonNull(file.getOriginalFilename())));

            Path uploadDir = Paths.get(insightImagesPath);
            Files.createDirectories(uploadDir);

            Path filePath = uploadDir.resolve(fileName);
            file.transferTo(filePath);

            String url = baseUrl + "/api/uploads/insights/images/" + fileName;
            log.info("Insight image uploaded: {}", fileName);
            return ResponseEntity.ok(Map.of("url", url));
        } catch (IOException e) {
            throw new BadRequestException("Erro ao processar upload de imagem: " + e.getMessage());
        }
    }

    @PostMapping("/upload-document")
    @Operation(summary = "Upload de documento (PDF, Word, etc.) para um insight")
    public ResponseEntity<Map<String, String>> uploadInsightDocument(
            @RequestParam("file") MultipartFile file
    ) {
        try {
            validateDocumentFile(file);
            String fileName = generateFileName("insight-doc", getFileExtension(
                    Objects.requireNonNull(file.getOriginalFilename())));

            Path uploadDir = Paths.get(insightDocumentsPath);
            Files.createDirectories(uploadDir);

            Path filePath = uploadDir.resolve(fileName);
            file.transferTo(filePath);

            String url = baseUrl + "/api/uploads/insights/documents/" + fileName;
            log.info("Insight document uploaded: {}", fileName);
            return ResponseEntity.ok(Map.of("url", url));
        } catch (IOException e) {
            throw new BadRequestException("Erro ao processar upload de documento: " + e.getMessage());
        }
    }

    @PostMapping("/upload-avatar")
    @Operation(summary = "Upload de avatar para um autor")
    public ResponseEntity<Map<String, String>> uploadAuthorAvatar(
            @RequestParam("file") MultipartFile file
    ) {
        try {
            validateImageFile(file);
            String fileName = generateFileName("author-avatar", getFileExtension(
                    Objects.requireNonNull(file.getOriginalFilename())));

            Path uploadDir = Paths.get(avatarUploadDir);
            Files.createDirectories(uploadDir);

            Path filePath = uploadDir.resolve(fileName);
            file.transferTo(filePath);

            String url = baseUrl + "/api/uploads/avatars/" + fileName;
            log.info("Author avatar uploaded: {}", fileName);
            return ResponseEntity.ok(Map.of("url", url));
        } catch (IOException e) {
            throw new BadRequestException("Erro ao processar upload de avatar: " + e.getMessage());
        }
    }

    // ---- Validation helpers ----

    private void validateImageFile(MultipartFile file) {
        if (file == null || file.isEmpty()) {
            throw new BadRequestException("Ficheiro de imagem não fornecido");
        }
        String contentType = file.getContentType();
        if (!isValidImageType(contentType)) {
            throw new BadRequestException("Tipo de imagem não suportado. Use JPEG, PNG, GIF ou WebP");
        }
        long maxSizeBytes = MAX_IMAGE_SIZE_MB * 1024 * 1024;
        if (file.getSize() > maxSizeBytes) {
            throw new BadRequestException("Imagem muito grande. Máximo: " + MAX_IMAGE_SIZE_MB + "MB");
        }
    }

    private void validateDocumentFile(MultipartFile file) {
        if (file == null || file.isEmpty()) {
            throw new BadRequestException("Ficheiro de documento não fornecido");
        }
        String contentType = file.getContentType();
        if (!isValidDocumentType(contentType)) {
            throw new BadRequestException("Tipo de documento não suportado. Use PDF, Word, Excel ou TXT");
        }
        long maxSizeBytes = MAX_DOCUMENT_SIZE_MB * 1024 * 1024;
        if (file.getSize() > maxSizeBytes) {
            throw new BadRequestException("Documento muito grande. Máximo: " + MAX_DOCUMENT_SIZE_MB + "MB");
        }
    }

    private boolean isValidImageType(String contentType) {
        if (contentType == null) return false;
        return contentType.contains("image/jpeg")
                || contentType.contains("image/jpg")
                || contentType.contains("image/png")
                || contentType.contains("image/gif")
                || contentType.contains("image/webp")
                || contentType.contains("image/bmp");
    }

    private boolean isValidDocumentType(String contentType) {
        if (contentType == null) return false;
        return contentType.contains("application/pdf")
                || contentType.contains("application/msword")
                || contentType.contains("application/vnd.openxmlformats-officedocument")
                || contentType.contains("application/vnd.ms-excel")
                || contentType.contains("text/plain");
    }

    private String generateFileName(String prefix, String extension) {
        return prefix + "_" + UUID.randomUUID() + extension;
    }

    private String getFileExtension(String filename) {
        int lastDot = filename.lastIndexOf(".");
        return lastDot > 0 ? filename.substring(lastDot) : "";
    }
}
