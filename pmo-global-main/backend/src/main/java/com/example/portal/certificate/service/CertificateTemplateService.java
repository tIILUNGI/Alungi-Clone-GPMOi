package com.example.portal.certificate.service;

import com.example.portal.certificate.dto.CertificateTemplateRequest;
import com.example.portal.certificate.dto.CertificateTemplateResponse;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

/**
 * Interface para o serviço de gerenciamento de templates de certificados
 */
public interface CertificateTemplateService {

    /**
     * Cria um novo template de certificado
     * 
     * @param request Dados do template
     * @return Template criado
     */
    CertificateTemplateResponse createTemplate(CertificateTemplateRequest request);
    
    /**
     * Atualiza um template existente
     * 
     * @param templateId ID do template
     * @param request Novos dados do template
     * @return Template atualizado
     */
    CertificateTemplateResponse updateTemplate(String templateId, CertificateTemplateRequest request);
    
    /**
     * Busca um template pelo ID
     * 
     * @param templateId ID do template
     * @return Template encontrado
     */
    CertificateTemplateResponse getTemplateById(String templateId);
    
    /**
     * Lista todos os templates
     * 
     * @return Lista de templates
     */
    List<CertificateTemplateResponse> getAllTemplates();
    
    /**
     * Lista templates de uma certificação específica
     * 
     * @param certificationId ID da certificação
     * @return Lista de templates
     */
    List<CertificateTemplateResponse> getTemplatesByCertification(String certificationId);
    
    /**
     * Ativa ou desativa um template
     * 
     * @param templateId ID do template
     * @param active Novo status de ativação
     * @return Template atualizado
     */
    CertificateTemplateResponse setTemplateActive(String templateId, boolean active);
    
    /**
     * Faz upload do arquivo PPTX para um template já existente.
     *
     * @param templateId ID do template existente
     * @param file Arquivo PPTX contendo o layout
     * @return Template atualizado com os caminhos do arquivo
     */
    CertificateTemplateResponse uploadTemplateFile(String templateId, MultipartFile file);

    /**
     * Exclui um template
     * 
     * @param templateId ID do template
     */
    void deleteTemplate(String templateId);
    
    /**
     * Busca o template ativo mais recente para uma certificação
     * 
     * @param certificationId ID da certificação
     * @return Template encontrado, ou null se não existir
     */
    CertificateTemplateResponse getActiveTemplateByCertification(String certificationId);
}