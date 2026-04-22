package com.example.portal.certificate.controller;

import com.example.portal.certificate.dto.CertificateTemplateRequest;
import com.example.portal.certificate.dto.CertificateTemplateResponse;
import com.example.portal.certificate.service.CertificateTemplateService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

/**
 * Controlador REST para operações com templates de certificados
 */
@RestController
@RequestMapping("/api/admin/certificate-templates")
@RequiredArgsConstructor
@PreAuthorize("hasRole('ADMIN')")
@Tag(name = "Templates de Certificados", description = "Operações com templates de certificados")
public class CertificateTemplateController {

    private final CertificateTemplateService templateService;
    
    @Operation(summary = "Criar template", description = "Cria um novo template de certificado")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Template criado com sucesso",
                content = @Content(schema = @Schema(implementation = CertificateTemplateResponse.class))),
        @ApiResponse(responseCode = "400", description = "Dados inválidos"),
        @ApiResponse(responseCode = "404", description = "Certificação não encontrada"),
        @ApiResponse(responseCode = "403", description = "Sem permissão para criar templates")
    })
    @PostMapping
    public ResponseEntity<CertificateTemplateResponse> createTemplate(
            @Valid @RequestBody CertificateTemplateRequest request) {
        
        CertificateTemplateResponse response = templateService.createTemplate(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @Operation(summary = "Upload de template PPTX", description = "Realiza o upload do arquivo PPTX para um template já criado")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Template carregado com sucesso",
                content = @Content(schema = @Schema(implementation = CertificateTemplateResponse.class))),
        @ApiResponse(responseCode = "400", description = "Arquivo inválido"),
        @ApiResponse(responseCode = "404", description = "Template não encontrado"),
        @ApiResponse(responseCode = "403", description = "Sem permissão para fazer upload")
    })
    @PostMapping(value = "/{id}/upload", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<CertificateTemplateResponse> uploadTemplate(
            @PathVariable("id") String templateId,
            @RequestPart("file") MultipartFile file) {

        CertificateTemplateResponse response = templateService.uploadTemplateFile(templateId, file);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }
    
    @Operation(summary = "Atualizar template", description = "Atualiza um template de certificado existente")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Template atualizado com sucesso",
                content = @Content(schema = @Schema(implementation = CertificateTemplateResponse.class))),
        @ApiResponse(responseCode = "400", description = "Dados inválidos"),
        @ApiResponse(responseCode = "404", description = "Template não encontrado"),
        @ApiResponse(responseCode = "403", description = "Sem permissão para atualizar templates")
    })
    @PutMapping("/{id}")
    public ResponseEntity<CertificateTemplateResponse> updateTemplate(
            @PathVariable("id") String templateId,
            @Valid @RequestBody CertificateTemplateRequest request) {
        
        CertificateTemplateResponse response = templateService.updateTemplate(templateId, request);
        return ResponseEntity.ok(response);
    }
    
    @Operation(summary = "Buscar template por ID", description = "Retorna detalhes de um template específico")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Template encontrado",
                content = @Content(schema = @Schema(implementation = CertificateTemplateResponse.class))),
        @ApiResponse(responseCode = "404", description = "Template não encontrado"),
        @ApiResponse(responseCode = "403", description = "Sem permissão para acessar o template")
    })
    @GetMapping("/{id}")
    public ResponseEntity<CertificateTemplateResponse> getTemplateById(
            @PathVariable("id") String templateId) {
        
        CertificateTemplateResponse response = templateService.getTemplateById(templateId);
        return ResponseEntity.ok(response);
    }
    
    @Operation(summary = "Listar todos os templates", description = "Retorna todos os templates de certificados")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Consulta realizada com sucesso",
                content = @Content(array = @ArraySchema(schema = @Schema(implementation = CertificateTemplateResponse.class)))),
        @ApiResponse(responseCode = "403", description = "Sem permissão para listar templates")
    })
    @GetMapping
    public ResponseEntity<List<CertificateTemplateResponse>> getAllTemplates() {
        List<CertificateTemplateResponse> templates = templateService.getAllTemplates();
        return ResponseEntity.ok(templates);
    }
    
    @Operation(summary = "Listar templates de uma certificação", description = "Retorna todos os templates para uma certificação específica")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Consulta realizada com sucesso",
                content = @Content(array = @ArraySchema(schema = @Schema(implementation = CertificateTemplateResponse.class)))),
        @ApiResponse(responseCode = "404", description = "Certificação não encontrada"),
        @ApiResponse(responseCode = "403", description = "Sem permissão para acessar os templates")
    })
    @GetMapping("/certification/{certificationId}")
    public ResponseEntity<List<CertificateTemplateResponse>> getTemplatesByCertification(
            @PathVariable @Parameter(description = "ID da certificação") String certificationId) {
        
        List<CertificateTemplateResponse> templates = 
            templateService.getTemplatesByCertification(certificationId);
        
        return ResponseEntity.ok(templates);
    }
    
    @Operation(summary = "Ativar/desativar template", description = "Altera o status de ativação de um template")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Status alterado com sucesso",
                content = @Content(schema = @Schema(implementation = CertificateTemplateResponse.class))),
        @ApiResponse(responseCode = "404", description = "Template não encontrado"),
        @ApiResponse(responseCode = "403", description = "Sem permissão para alterar o status")
    })
    @PatchMapping("/{id}/active")
    public ResponseEntity<CertificateTemplateResponse> setTemplateActive(
            @PathVariable("id") String templateId,
            @RequestParam boolean active) {
        
        CertificateTemplateResponse response = templateService.setTemplateActive(templateId, active);
        return ResponseEntity.ok(response);
    }
    
    @Operation(summary = "Excluir template", description = "Remove um template de certificado")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "204", description = "Template excluído com sucesso"),
        @ApiResponse(responseCode = "404", description = "Template não encontrado"),
        @ApiResponse(responseCode = "403", description = "Sem permissão para excluir o template")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTemplate(
            @PathVariable("id") String templateId) {
        
        templateService.deleteTemplate(templateId);
        return ResponseEntity.noContent().build();
    }
    
    @Operation(summary = "Obter template ativo", description = "Retorna o template ativo mais recente para uma certificação")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Template encontrado",
                content = @Content(schema = @Schema(implementation = CertificateTemplateResponse.class))),
        @ApiResponse(responseCode = "404", description = "Certificação não encontrada"),
        @ApiResponse(responseCode = "204", description = "Não há template ativo para esta certificação")
    })
    @GetMapping("/certification/{certificationId}/active")
    public ResponseEntity<CertificateTemplateResponse> getActiveTemplateByCertification(
            @PathVariable String certificationId) {
        
        CertificateTemplateResponse template = 
            templateService.getActiveTemplateByCertification(certificationId);
        
        if (template == null) {
            return ResponseEntity.noContent().build();
        }
        
        return ResponseEntity.ok(template);
    }
}