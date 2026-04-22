package com.example.portal.user.api;

import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.PathResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.HandlerMapping;

import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@RestController
@RequestMapping("/api/uploads")
@Slf4j
public class FileUploadController {

    @Value("${app.upload.avatar-dir:uploads/avatars}")
    private String avatarUploadDir;

    @Value("${app.upload.videos.path:uploads/elearning/videos}")
    private String videosUploadDir;

    @Value("${app.upload.thumbnails.path:uploads/elearning/thumbnails}")
    private String thumbnailsUploadDir;

    @Value("${app.upload.documents.path:uploads/elearning/documents}")
    private String documentsUploadDir;

    @Value("${app.upload.images.path:uploads/elearning/images}")
    private String imagesUploadDir;

    @Value("${app.upload.insights.images.path:uploads/insights/images}")
    private String insightImagesUploadDir;

    @Value("${app.upload.insights.documents.path:uploads/insights/documents}")
    private String insightDocumentsUploadDir;

    @Value("${app.file-storage.base-path:./uploads}")
    private String fileStorageBasePath;

    @GetMapping("/avatars/{filename:.+}")
    public ResponseEntity<Resource> getAvatar(@PathVariable String filename) {
        try {
            // Resolve path relative to working directory
            Path uploadPath = resolveConfiguredPath(avatarUploadDir);

            Path filePath = uploadPath.resolve(filename).normalize();

            // Security check - ensure file is within upload directory
            if (!filePath.startsWith(uploadPath)) {
                log.warn("Attempt to access file outside upload directory: {}", filename);
                return ResponseEntity.badRequest().build();
            }

            Resource resource = new PathResource(filePath);

            if (resource.exists() && resource.isReadable()) {
                String contentType = Files.probeContentType(filePath);
                if (contentType == null) {
                    contentType = "application/octet-stream";
                }

                log.debug("Serving avatar file: {} from path: {}", filename, filePath);

                return ResponseEntity.ok()
                        .contentType(MediaType.parseMediaType(contentType))
                        .header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=\"" + filename + "\"")
                        .body(resource);
            } else {
                log.warn("Avatar file not found or not readable: {} at path: {}", filename, filePath);
                return ResponseEntity.notFound().build();
            }
        } catch (Exception e) {
            log.error("Error serving avatar file: {}", filename, e);
            return ResponseEntity.internalServerError().build();
        }
    }

    @GetMapping("/elearning/videos/{filename:.+}")
    public ResponseEntity<Resource> getElearningVideo(@PathVariable String filename) {
        return serveFile(filename, videosUploadDir, "video");
    }

    @GetMapping("/elearning/thumbnails/{filename:.+}")
    public ResponseEntity<Resource> getElearningThumbnail(@PathVariable String filename) {
        return serveFile(filename, thumbnailsUploadDir, "thumbnail");
    }

    @GetMapping("/elearning/documents/{filename:.+}")
    public ResponseEntity<Resource> getElearningDocument(@PathVariable String filename) {
        return serveFile(filename, documentsUploadDir, "document");
    }

    @GetMapping("/elearning/images/{filename:.+}")
    public ResponseEntity<Resource> getElearningImage(@PathVariable String filename) {
        return serveFile(filename, imagesUploadDir, "image");
    }

    @GetMapping("/insights/images/{filename:.+}")
    public ResponseEntity<Resource> getInsightImage(@PathVariable String filename) {
        return serveFile(filename, insightImagesUploadDir, "insight image");
    }

    @GetMapping("/insights/documents/{filename:.+}")
    public ResponseEntity<Resource> getInsightDocument(@PathVariable String filename) {
        return serveFile(filename, insightDocumentsUploadDir, "insight document");
    }

    @GetMapping("/storage/**")
    public ResponseEntity<Resource> getStoredFile(HttpServletRequest request) {
        String lookupPath = (String) request.getAttribute(HandlerMapping.PATH_WITHIN_HANDLER_MAPPING_ATTRIBUTE);
        if (!StringUtils.hasText(lookupPath)) {
            return ResponseEntity.badRequest().build();
        }
        String prefix = "/api/uploads/storage/";
        int index = lookupPath.indexOf(prefix);
        if (index == -1) {
            return ResponseEntity.badRequest().build();
        }
        String relativePath = lookupPath.substring(index + prefix.length());
        if (!StringUtils.hasText(relativePath)) {
            return ResponseEntity.badRequest().build();
        }
        return serveFileFromStorage(URLDecoder.decode(relativePath, StandardCharsets.UTF_8));
    }

    private ResponseEntity<Resource> serveFile(String filename, String uploadDir, String fileType) {
        try {
            Path uploadPath = resolveConfiguredPath(uploadDir);

            Path filePath = uploadPath.resolve(filename).normalize();

            // Security check - ensure file is within upload directory
            if (!filePath.startsWith(uploadPath)) {
                log.warn("Attempt to access file outside upload directory: {}", filename);
                return ResponseEntity.badRequest().build();
            }

            Resource resource = new PathResource(filePath);

            if (resource.exists() && resource.isReadable()) {
                String contentType = Files.probeContentType(filePath);
                if (contentType == null) {
                    contentType = "application/octet-stream";
                }

                log.debug("Serving {} file: {} from path: {}", fileType, filename, filePath);

                return ResponseEntity.ok()
                        .contentType(MediaType.parseMediaType(contentType))
                        .header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=\"" + filename + "\"")
                        .body(resource);
            } else {
                log.warn("{} file not found or not readable: {} at path: {}", fileType, filename, filePath);
                return ResponseEntity.notFound().build();
            }
        } catch (Exception e) {
            log.error("Error serving {} file: {}", fileType, filename, e);
            return ResponseEntity.internalServerError().build();
        }
    }

    private ResponseEntity<Resource> serveFileFromStorage(String relativePath) {
        try {
            Path basePath = resolveConfiguredPath(fileStorageBasePath);

            Path filePath = basePath.resolve(relativePath).normalize();
            if (!filePath.startsWith(basePath)) {
                log.warn("Attempt to access storage file outside base path: {}", relativePath);
                return ResponseEntity.badRequest().build();
            }

            Resource resource = new PathResource(filePath);
            if (resource.exists() && resource.isReadable()) {
                String contentType = Files.probeContentType(filePath);
                if (contentType == null) {
                    contentType = "application/octet-stream";
                }

                log.debug("Serving storage file: {}", relativePath);

                return ResponseEntity.ok()
                        .contentType(MediaType.parseMediaType(contentType))
                        .header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=\"" + filePath.getFileName() + "\"")
                        .body(resource);
            }

            log.warn("Storage file not found or unreadable: {}", relativePath);
            return ResponseEntity.notFound().build();
        } catch (Exception ex) {
            log.error("Error serving storage file: {}", relativePath, ex);
            return ResponseEntity.internalServerError().build();
        }
    }

    private Path resolveConfiguredPath(String configuredPath) {
        String pathValue = StringUtils.hasText(configuredPath) ? configuredPath : ".";
        return Paths.get(pathValue).toAbsolutePath().normalize();
    }
}