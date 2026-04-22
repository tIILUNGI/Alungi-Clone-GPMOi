package com.example.portal.elearning.api.admin;

import com.example.portal.elearning.ElearningLesson;
import com.example.portal.elearning.dto.ElearningLessonUploadResponse;
import com.example.portal.elearning.service.ElearningCourseAdminService;
import com.example.portal.exception.BadRequestException;
import com.example.portal.exception.NotFoundException;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Objects;
import java.util.UUID;

/**
 * Controller para upload de vídeos e thumbnails
 * Recebe vídeo, thumbnail e duração extraídos no frontend
 */
@RestController
@RequestMapping("/api/admin/elearning/lessons")
@RequiredArgsConstructor
@Tag(name = "E-learning Upload", description = "API para upload de vídeos com thumbnail e duração")
@PreAuthorize("hasRole('ADMIN')")
public class ElearningLessonUploadController {

    private final ElearningCourseAdminService elearningCourseAdminService;

    @Value("${app.upload.videos.path:uploads/elearning/videos}")
    private String videosUploadPath;

    @Value("${app.upload.thumbnails.path:uploads/elearning/thumbnails}")
    private String thumbnailsUploadPath;

    @Value("${app.base-url:http://localhost:8080}")
    private String baseUrl;

    @Value("${app.upload.videos.max-size-mb:500}")
    private long maxVideoSizeMB;

    @Value("${app.upload.thumbnails.max-size-mb:20}")
    private long maxThumbnailSizeMB;

    @Value("${app.upload.documents.path:uploads/elearning/documents}")
    private String documentsUploadPath;

    @Value("${app.upload.images.path:uploads/elearning/images}")
    private String imagesUploadPath;

    @Value("${app.upload.documents.max-size-mb:50}")
    private long maxDocumentSizeMB;

    @Value("${app.upload.images.max-size-mb:20}")
    private long maxImageSizeMB;

    /**
     * Upload de vídeo com thumbnail extraído no frontend
     * 
     * @param video Arquivo de vídeo (MP4, WebM, OGG)
     * @param thumbnail Imagem de thumbnail em JPEG
     * @param durationSeconds Duração do vídeo em segundos (extraída no frontend)
     * @param lessonId ID da lição (opcional, para associação)
     * @return DTO com URLs dos arquivos salvos e metadados
     */
    @PostMapping("/upload")
    @Operation(summary = "Upload de vídeo com thumbnail", description = "Recebe vídeo, thumbnail e duração extraídos no frontend")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Upload realizado com sucesso",
                    content = @Content(schema = @Schema(implementation = ElearningLessonUploadResponse.class))),
            @ApiResponse(responseCode = "400", description = "Arquivo inválido ou muito grande"),
            @ApiResponse(responseCode = "404", description = "Lição não encontrada (se lessonId fornecido)")
    })
    public ResponseEntity<ElearningLessonUploadResponse> uploadVideoWithThumbnail(
            @RequestParam("video") MultipartFile video,
            @RequestParam("thumbnail") MultipartFile thumbnail,
            @RequestParam("durationSeconds") Integer durationSeconds,
            @RequestParam(value = "lessonId", required = false) String lessonId
    ) {
        try {
            // Validações
            validateVideoFile(video);
            validateThumbnailFile(thumbnail);
            validateDuration(durationSeconds);

            // Gera nomes únicos para os arquivos
            String videoFileName = generateFileName("video", getFileExtension(Objects.requireNonNull(video.getOriginalFilename())));
            String thumbnailFileName = generateFileName("thumbnail", ".jpg");

            // Cria diretórios se não existirem
            createDirectoriesIfNotExist();

            // Salva arquivos
            Path videoPath = Paths.get(videosUploadPath, videoFileName);
            Path thumbnailPath = Paths.get(thumbnailsUploadPath, thumbnailFileName);

            video.transferTo(videoPath);
            thumbnail.transferTo(thumbnailPath);

            // Monta URLs públicas via /api/uploads endpoint
            String videoUrl = baseUrl + "/api/uploads/elearning/videos/" + videoFileName;
            String thumbnailUrl = baseUrl + "/api/uploads/elearning/thumbnails/" + thumbnailFileName;

            // Se lessonId fornecido, associa à lição
            if (lessonId != null && !lessonId.isBlank()) {
                updateLessonWithVideoMetadata(lessonId, videoUrl, thumbnailUrl, durationSeconds);
            }

            // Retorna resposta com metadados
            return ResponseEntity.ok(ElearningLessonUploadResponse.builder()
                    .contentUrl(videoUrl)
                    .thumbnailUrl(thumbnailUrl)
                    .durationSeconds(durationSeconds)
                    .fileSizeBytes(video.getSize())
                    .uploadedAt(System.currentTimeMillis())
                    .build());

        } catch (IOException e) {
            throw new BadRequestException("Erro ao processar upload: " + e.getMessage());
        }
    }

    /**
     * Upload de documento (PDF, Word, Excel, TXT, etc.)
     * 
     * @param file Arquivo de documento
     * @param lessonId ID da lição (opcional, para associação)
     * @return DTO com URL do arquivo salvo
     */
    @PostMapping("/upload-document")
    @Operation(summary = "Upload de documento", description = "Recebe documento e associa à lição")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Upload realizado com sucesso",
                    content = @Content(schema = @Schema(implementation = ElearningLessonUploadResponse.class))),
            @ApiResponse(responseCode = "400", description = "Arquivo inválido ou muito grande"),
            @ApiResponse(responseCode = "404", description = "Lição não encontrada (se lessonId fornecido)")
    })
    public ResponseEntity<ElearningLessonUploadResponse> uploadDocument(
            @RequestParam("file") MultipartFile file,
            @RequestParam(value = "lessonId", required = false) String lessonId
    ) {
        try {
            // Validações
            validateDocumentFile(file);

            // Gera nome único para o arquivo
            String documentFileName = generateFileName("document", getFileExtension(Objects.requireNonNull(file.getOriginalFilename())));

            // Cria diretórios se não existirem
            Files.createDirectories(Paths.get(documentsUploadPath));

            // Salva arquivo
            Path documentPath = Paths.get(documentsUploadPath, documentFileName);
            file.transferTo(documentPath);

            // Monta URL pública via /api/uploads endpoint
            String documentUrl = baseUrl + "/api/uploads/elearning/documents/" + documentFileName;

            // Se lessonId fornecido, associa à lição
            if (lessonId != null && !lessonId.isBlank()) {
                updateLessonWithDocumentUrl(lessonId, documentUrl);
            }

            // Retorna resposta com metadados
            return ResponseEntity.ok(ElearningLessonUploadResponse.builder()
                    .contentUrl(documentUrl)
                    .fileSizeBytes(file.getSize())
                    .uploadedAt(System.currentTimeMillis())
                    .build());

        } catch (IOException e) {
            throw new BadRequestException("Erro ao processar upload: " + e.getMessage());
        }
    }

    /**
     * Upload de imagem
     * 
     * @param file Arquivo de imagem
     * @param lessonId ID da lição (opcional, para associação)
     * @return DTO com URL da imagem salva
     */
    @PostMapping("/upload-image")
    @Operation(summary = "Upload de imagem", description = "Recebe imagem e associa à lição")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Upload realizado com sucesso",
                    content = @Content(schema = @Schema(implementation = ElearningLessonUploadResponse.class))),
            @ApiResponse(responseCode = "400", description = "Arquivo inválido ou muito grande"),
            @ApiResponse(responseCode = "404", description = "Lição não encontrada (se lessonId fornecido)")
    })
    public ResponseEntity<ElearningLessonUploadResponse> uploadImage(
            @RequestParam("file") MultipartFile file,
            @RequestParam(value = "lessonId", required = false) String lessonId
    ) {
        try {
            // Validações
            validateImageFileForLesson(file);

            // Gera nome único para o arquivo
            String imageFileName = generateFileName("image", getFileExtension(Objects.requireNonNull(file.getOriginalFilename())));

            // Cria diretórios se não existirem
            Files.createDirectories(Paths.get(imagesUploadPath));

            // Salva arquivo
            Path imagePath = Paths.get(imagesUploadPath, imageFileName);
            file.transferTo(imagePath);

            // Monta URL pública via /api/uploads endpoint
            String imageUrl = baseUrl + "/api/uploads/elearning/images/" + imageFileName;

            // Se lessonId fornecido, associa à lição
            if (lessonId != null && !lessonId.isBlank()) {
                updateLessonWithImageUrl(lessonId, imageUrl);
            }

            // Retorna resposta com metadados
            return ResponseEntity.ok(ElearningLessonUploadResponse.builder()
                    .contentUrl(imageUrl)
                    .fileSizeBytes(file.getSize())
                    .uploadedAt(System.currentTimeMillis())
                    .build());

        } catch (IOException e) {
            throw new BadRequestException("Erro ao processar upload: " + e.getMessage());
        }

    }

    /**
     * Atualiza lição com metadados do vídeo
     */
    private void updateLessonWithVideoMetadata(String lessonId, String videoUrl, String thumbnailUrl, Integer durationSeconds) {
        ElearningLesson lesson = elearningCourseAdminService.getLessonById(lessonId)
                .orElseThrow(() -> new NotFoundException("Lição não encontrada: " + lessonId));

        lesson.setContentUrl(videoUrl);
        lesson.setThumbnailUrl(thumbnailUrl);
        lesson.setDurationSeconds(durationSeconds);

        elearningCourseAdminService.updateLesson(lesson);
    }

    /**
     * Atualiza lição com URL do documento
     */
    private void updateLessonWithDocumentUrl(String lessonId, String documentUrl) {
        ElearningLesson lesson = elearningCourseAdminService.getLessonById(lessonId)
                .orElseThrow(() -> new NotFoundException("Lição não encontrada: " + lessonId));

        lesson.setContentUrl(documentUrl);

        elearningCourseAdminService.updateLesson(lesson);
    }

    /**
     * Atualiza lição com URL da imagem
     */
    private void updateLessonWithImageUrl(String lessonId, String imageUrl) {
        ElearningLesson lesson = elearningCourseAdminService.getLessonById(lessonId)
                .orElseThrow(() -> new NotFoundException("Lição não encontrada: " + lessonId));

        lesson.setContentUrl(imageUrl);

        elearningCourseAdminService.updateLesson(lesson);
    }

    /**
     * Valida arquivo de vídeo
     */
    private void validateVideoFile(MultipartFile file) {
        if (file == null || file.isEmpty()) {
            throw new BadRequestException("Arquivo de vídeo não fornecido");
        }

        String contentType = file.getContentType();
        if (!isValidVideoType(contentType)) {
            throw new BadRequestException("Tipo de vídeo não suportado. Use MP4, WebM ou OGG");
        }

        long maxSizeBytes = maxVideoSizeMB * 1024 * 1024;
        if (file.getSize() > maxSizeBytes) {
            throw new BadRequestException("Vídeo muito grande. Máximo: " + maxVideoSizeMB + "MB");
        }
    }

    /**
     * Valida arquivo de documento
     */
    private void validateDocumentFile(MultipartFile file) {
        if (file == null || file.isEmpty()) {
            throw new BadRequestException("Arquivo de documento não fornecido");
        }

        String contentType = file.getContentType();
        if (!isValidDocumentType(contentType)) {
            throw new BadRequestException("Tipo de documento não suportado. Use PDF, Word, Excel, TXT ou similares");
        }

        long maxSizeBytes = maxDocumentSizeMB * 1024 * 1024;
        if (file.getSize() > maxSizeBytes) {
            throw new BadRequestException("Documento muito grande. Máximo: " + maxDocumentSizeMB + "MB");
        }
    }

    /**
     * Valida arquivo de imagem para lição
     */
    private void validateImageFileForLesson(MultipartFile file) {
        if (file == null || file.isEmpty()) {
            throw new BadRequestException("Arquivo de imagem não fornecido");
        }

        String contentType = file.getContentType();
        if (!isValidImageType(contentType)) {
            throw new BadRequestException("Tipo de imagem não suportado. Use JPEG, PNG ou similares");
        }

        long maxSizeBytes = maxImageSizeMB * 1024 * 1024;
        if (file.getSize() > maxSizeBytes) {
            throw new BadRequestException("Imagem muito grande. Máximo: " + maxImageSizeMB + "MB");
        }
    }

    /**
     * Valida arquivo de thumbnail
     */
    private void validateThumbnailFile(MultipartFile file) {
        if (file == null || file.isEmpty()) {
            throw new BadRequestException("Arquivo de thumbnail não fornecido");
        }

        String contentType = file.getContentType();
        if (!isValidImageType(contentType)) {
            throw new BadRequestException("Tipo de imagem não suportado. Use JPEG ou PNG");
        }

        long maxSizeBytes = maxThumbnailSizeMB * 1024 * 1024;
        if (file.getSize() > maxSizeBytes) {
            throw new BadRequestException("Thumbnail muito grande. Máximo: " + maxThumbnailSizeMB + "MB");
        }
    }

    /**
     * Valida duração
     */
    private void validateDuration(Integer durationSeconds) {
        if (durationSeconds == null || durationSeconds <= 0) {
            throw new BadRequestException("Duração do vídeo deve ser maior que 0 segundos");
        }

        if (durationSeconds > 86400) { // 24 horas
            throw new BadRequestException("Duração do vídeo não pode ser maior que 24 horas");
        }
    }

    /**
     * Verifica se é tipo de vídeo válido
     */
    private boolean isValidVideoType(String contentType) {
        if (contentType == null) return false;
        return contentType.contains("video/mp4")
                || contentType.contains("video/webm")
                || contentType.contains("video/ogg")
                || contentType.contains("video/quicktime");
    }

    /**
     * Verifica se é tipo de documento válido
     */
    private boolean isValidDocumentType(String contentType) {
        if (contentType == null) return false;
        return contentType.contains("application/pdf")
                || contentType.contains("application/msword")
                || contentType.contains("application/vnd.openxmlformats-officedocument")
                || contentType.contains("application/vnd.ms-excel")
                || contentType.contains("application/vnd.openxmlformats-officedocument.spreadsheetml")
                || contentType.contains("text/plain")
                || contentType.contains("text/markdown")
                || contentType.contains("application/json")
                || contentType.contains("application/xml");
    }

    /**
     * Verifica se é tipo de imagem válido
     */
    private boolean isValidImageType(String contentType) {
        if (contentType == null) return false;
        return contentType.contains("image/jpeg")
                || contentType.contains("image/jpg")
                || contentType.contains("image/png")
                || contentType.contains("image/gif")
                || contentType.contains("image/webp")
                || contentType.contains("image/bmp");
    }

    /**
     * Gera nome único para arquivo
     */
    private String generateFileName(String prefix, String extension) {
        return prefix + "_" + UUID.randomUUID() + extension;
    }

    /**
     * Extrai extensão de arquivo
     */
    private String getFileExtension(String filename) {
        int lastDot = filename.lastIndexOf(".");
        return lastDot > 0 ? filename.substring(lastDot) : "";
    }

    /**
     * Cria diretórios de upload se não existirem
     */
    private void createDirectoriesIfNotExist() throws IOException {
        Files.createDirectories(Paths.get(videosUploadPath));
        Files.createDirectories(Paths.get(thumbnailsUploadPath));
    }
}
