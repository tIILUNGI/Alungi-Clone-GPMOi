package com.example.portal.certificate.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO para requisição de criação ou atualização de template de certificado
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CertificateTemplateRequest {
    @NotBlank(message = "ID da certificação é obrigatório")
    private String certificationId;
    
    @NotBlank(message = "Nome do template é obrigatório")
    @Size(min = 3, max = 100, message = "O nome deve ter entre 3 e 100 caracteres")
    private String name;
    
    @Size(max = 500, message = "A descrição deve ter no máximo 500 caracteres")
    private String description;
    
    @Builder.Default
    private Boolean active = true;
}