package com.example.portal.config;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

/**
 * Inicializa a estrutura de diretórios necessária para armazenamento de arquivos.
 * Garante que todas as pastas existam antes da aplicação processar uploads.
 */
@Configuration
@Slf4j
@RequiredArgsConstructor
public class FileStorageInitializer {

    private final AppProperties appProperties;
    
    @Value("${app.upload.avatar-dir:uploads/avatars}")
    private String avatarUploadDir;

    @Bean
    public CommandLineRunner initializeFileStorage() {
        return args -> {
            log.info("=== Initializing File Storage Directories ===");
            
            try {
                AppProperties.FileStorage storageProps = appProperties.getFileStorage();

                // Criar diretório base de armazenamento
                Path basePath = Paths.get(storageProps.getBasePath()).toAbsolutePath().normalize();
                createDirectoryIfNotExists(basePath, "Base storage");
                
                // Criar diretório de avatars
                Path avatarPath = Paths.get(avatarUploadDir);
                if (!avatarPath.isAbsolute()) {
                    avatarPath = basePath.resolve(avatarUploadDir);
                }
                createDirectoryIfNotExists(avatarPath, "Avatar storage");
                
                // Criar diretórios para e-learning
                createDirectoryIfNotExists(basePath.resolve("elearning/videos"), "E-learning videos storage");
                createDirectoryIfNotExists(basePath.resolve("elearning/thumbnails"), "E-learning thumbnails storage");
                createDirectoryIfNotExists(basePath.resolve("elearning/documents"), "E-learning documents storage");
                createDirectoryIfNotExists(basePath.resolve("elearning/images"), "E-learning images storage");
                
                // Criar diretórios de suporte existentes
                createDirectoryIfNotExists(basePath.resolve("temp"), "Temporary storage");

                // Diretórios para insights (imagens e documentos)
                createDirectoryIfNotExists(basePath.resolve("insights/images"), "Insight images storage");
                createDirectoryIfNotExists(basePath.resolve("insights/documents"), "Insight documents storage");

                // Diretórios para certificados e templates
                createDirectoryIfNotExists(resolveUnderBase(basePath, storageProps.getCertificatesDir()), "Certificates storage");
                createDirectoryIfNotExists(resolveUnderBase(basePath, storageProps.getTemplatesDir()), "Certificate templates storage");
                createDirectoryIfNotExists(resolveUnderBase(basePath, storageProps.getTemplatePreviewsDir()), "Certificate template previews storage");
                
                log.info("=== File Storage Directories Initialized Successfully ===");
                
            } catch (Exception e) {
                log.error("Failed to initialize file storage directories", e);
                // Não lançar exceção para não impedir o startup, mas logar o erro
            }
        };
    }
    
    private void createDirectoryIfNotExists(Path path, String description) {
        try {
            if (!Files.exists(path)) {
                Files.createDirectories(path);
                log.info("✓ Created {}: {}", description, path.toAbsolutePath());
            } else {
                log.info("✓ {} already exists: {}", description, path.toAbsolutePath());
            }
        } catch (Exception e) {
            log.error("✗ Failed to create {}: {}", description, path.toAbsolutePath(), e);
        }
    }

    private Path resolveUnderBase(Path basePath, String relativeOrAbsolute) {
        Path path = Paths.get(relativeOrAbsolute);
        if (path.isAbsolute()) {
            return path;
        }
        return basePath.resolve(relativeOrAbsolute).normalize();
    }
}
