package com.example.portal.common.service.impl;

import com.example.portal.exception.FileStorageException;
import com.example.portal.common.service.FileStorageService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.UUID;

/**
 * Implementação do serviço de armazenamento de arquivos
 */
@Service
@Slf4j
public class FileStorageServiceImpl implements FileStorageService {

    @Value("${app.file-storage.base-path}")
    private String baseStoragePath;
    
    @Override
    public String storeFile(MultipartFile file, String directory, String prefix) {
        try {
            // Criar diretório se não existir
            Path directoryPath = Paths.get(baseStoragePath, directory);
            if (!Files.exists(directoryPath)) {
                Files.createDirectories(directoryPath);
            }
            
            // Gerar nome único para o arquivo
            String originalFilename = file.getOriginalFilename();
            String fileExtension = getFileExtension(originalFilename);
            String uniqueFilename = (prefix != null ? prefix + "_" : "") + UUID.randomUUID() + fileExtension;
            
            // Caminho completo do arquivo
            Path targetPath = directoryPath.resolve(uniqueFilename);
            
            // Salvar o arquivo
            Files.copy(file.getInputStream(), targetPath, StandardCopyOption.REPLACE_EXISTING);
            
            // Retornar caminho relativo
            String relativePath = directory + "/" + uniqueFilename;
            log.info("Arquivo salvo em: {}", relativePath);
            
            return relativePath;
            
        } catch (IOException ex) {
            log.error("Erro ao salvar o arquivo", ex);
            throw new FileStorageException("Não foi possível salvar o arquivo " + file.getOriginalFilename(), ex);
        }
    }
    
    @Override
    public boolean deleteFile(String filePath) {
        try {
            Path path = Paths.get(baseStoragePath, filePath);
            
            if (Files.exists(path)) {
                Files.delete(path);
                log.info("Arquivo excluído: {}", filePath);
                return true;
            }
            
            log.warn("Arquivo não encontrado para exclusão: {}", filePath);
            return false;
            
        } catch (IOException ex) {
            log.error("Erro ao excluir o arquivo", ex);
            return false;
        }
    }
    
    @Override
    public String getFullPath(String relativePath) {
        return Paths.get(baseStoragePath, relativePath).toString();
    }
    
    /**
     * Extrai a extensão do arquivo do nome original
     */
    private String getFileExtension(String filename) {
        if (filename == null || filename.lastIndexOf(".") == -1) {
            return "";
        }
        return filename.substring(filename.lastIndexOf("."));
    }
}