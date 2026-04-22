package com.example.portal.common.service;

import org.springframework.web.multipart.MultipartFile;

/**
 * Interface para serviço de armazenamento de arquivos
 */
public interface FileStorageService {

    /**
     * Armazena um arquivo no sistema
     * 
     * @param file O arquivo a ser armazenado
     * @param directory O diretório de destino
     * @param prefix Um prefixo opcional para o nome do arquivo
     * @return O caminho completo para o arquivo armazenado
     */
    String storeFile(MultipartFile file, String directory, String prefix);
    
    /**
     * Exclui um arquivo do sistema
     * 
     * @param filePath O caminho completo do arquivo a ser excluído
     * @return true se o arquivo foi excluído com sucesso, false caso contrário
     */
    boolean deleteFile(String filePath);
    
    /**
     * Obtém o caminho completo para um arquivo
     * 
     * @param relativePath O caminho relativo do arquivo
     * @return O caminho completo
     */
    String getFullPath(String relativePath);
}