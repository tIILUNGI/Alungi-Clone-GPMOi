package com.example.portal.certificate.controller;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.portal.certificate.dto.CertificateDetailResponse;
import com.example.portal.certificate.dto.CertificateRevocationRequest;
import com.example.portal.certificate.dto.CertificateStatsResponse;
import com.example.portal.certificate.dto.CertificateSummaryResponse;
import com.example.portal.certificate.dto.CertificateVerificationRequest;
import com.example.portal.certificate.dto.CertificateVerificationResponse;
import com.example.portal.certificate.service.CertificateService;
import com.example.portal.common.dto.PageResponse;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

/**
 * Controlador REST para operações com certificados
 */
@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
@Tag(name = "Certificados", description = "Operações com certificados")
public class CertificateController {

    private final CertificateService certificateService;
    
    @Operation(summary = "Revogar certificado", description = "Revoga um certificado existente")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Certificado revogado com sucesso",
                content = @Content(schema = @Schema(implementation = CertificateDetailResponse.class))),
        @ApiResponse(responseCode = "400", description = "Dados inválidos ou certificado já revogado"),
        @ApiResponse(responseCode = "404", description = "Certificado não encontrado"),
        @ApiResponse(responseCode = "403", description = "Sem permissão para revogar certificados")
    })
    @PostMapping("/admin/certificates/{id}/revoke")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<CertificateDetailResponse> revokeCertificate(
            @PathVariable("id") String certificateId,
            @Valid @RequestBody CertificateRevocationRequest request) {
        
        CertificateDetailResponse response = certificateService.revokeCertificate(certificateId, request.getRevocationReason());
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Regenerar artefatos do certificado", description = "Regera o PDF e a imagem de visualização de um certificado")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Certificado regenerado com sucesso",
                content = @Content(schema = @Schema(implementation = CertificateDetailResponse.class))),
        @ApiResponse(responseCode = "404", description = "Certificado não encontrado"),
        @ApiResponse(responseCode = "403", description = "Sem permissão para regenerar certificados")
    })
    @PostMapping("/admin/certificates/{id}/regenerate")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<CertificateDetailResponse> regenerateCertificate(
            @PathVariable("id") String certificateId) {

        CertificateDetailResponse response = certificateService.regenerateCertificateAssets(certificateId);
        return ResponseEntity.ok(response);
    }
    
    @Operation(summary = "Buscar certificado por ID", description = "Retorna detalhes de um certificado específico")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Certificado encontrado",
                content = @Content(schema = @Schema(implementation = CertificateDetailResponse.class))),
        @ApiResponse(responseCode = "404", description = "Certificado não encontrado"),
        @ApiResponse(responseCode = "403", description = "Sem permissão para acessar o certificado")
    })
    @GetMapping("/certificates/{id}")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public ResponseEntity<CertificateDetailResponse> getCertificateById(
            @PathVariable("id") String certificateId) {
        
        CertificateDetailResponse response = certificateService.getCertificateById(certificateId);
        return ResponseEntity.ok(response);
    }
    
    @Operation(summary = "Verificar certificado", description = "Verifica a autenticidade de um certificado")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Certificado verificado",
                content = @Content(schema = @Schema(implementation = CertificateDetailResponse.class))),
        @ApiResponse(responseCode = "400", description = "Código inválido"),
        @ApiResponse(responseCode = "404", description = "Certificado não encontrado")
    })
    @PostMapping("/public/certificates/verify")
    public ResponseEntity<CertificateDetailResponse> verifyCertificate(
            @Valid @RequestBody CertificateVerificationRequest request) {
        
        CertificateDetailResponse response = certificateService.verifyCertificate(request.getCode());
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Verificação pública resumida", description = "Retorna informações públicas do certificado sem expor links de download")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Certificado verificado com sucesso",
                content = @Content(schema = @Schema(implementation = CertificateVerificationResponse.class))),
        @ApiResponse(responseCode = "400", description = "Parâmetro inválido"),
        @ApiResponse(responseCode = "404", description = "Certificado não encontrado")
    })
    @GetMapping("/public/certificates/verification")
    public ResponseEntity<CertificateVerificationResponse> verifyCertificatePublic(
            @RequestParam("code") @Parameter(description = "Código de verificação ou número de série do certificado") String code) {

        CertificateVerificationResponse response = certificateService.verifyCertificatePublic(code);
        return ResponseEntity.ok(response);
    }
    
    @Operation(summary = "Listar certificados de um usuário", description = "Retorna todos os certificados de um usuário específico")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Consulta realizada com sucesso",
                content = @Content(schema = @Schema(implementation = PageResponse.class))),
        @ApiResponse(responseCode = "404", description = "Usuário não encontrado")
    })
    @GetMapping("/users/{id}/certificates")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public ResponseEntity<PageResponse<CertificateSummaryResponse>> getUserCertificates(
            @PathVariable("id") @Parameter(description = "ID do usuário") String userId,
            @RequestParam(defaultValue = "0") @Parameter(description = "Número da página") int page,
            @RequestParam(defaultValue = "10") @Parameter(description = "Itens por página") int size,
            @RequestParam(defaultValue = "issueDate") @Parameter(description = "Campo para ordenação") String sort,
            @RequestParam(defaultValue = "desc") @Parameter(description = "Direção da ordenação (asc/desc)") String direction,
            @RequestParam(required = false) @Parameter(description = "Filtro por status: all, active, expiring, revoked") String status) {
        
        Sort.Direction sortDirection = "asc".equalsIgnoreCase(direction) ? Sort.Direction.ASC : Sort.Direction.DESC;
        PageRequest pageRequest = PageRequest.of(page, size, Sort.by(sortDirection, sort));
        
        Page<CertificateSummaryResponse> certificates = certificateService.getUserCertificates(userId, pageRequest, status);
        
        return ResponseEntity.ok(new PageResponse<>(certificates));
    }
    
    @Operation(summary = "Obter estatísticas de certificados do usuário", 
               description = "Retorna estatísticas agregadas dos certificados do usuário (total, ativos, expirando, etc.)")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Estatísticas obtidas com sucesso",
                content = @Content(schema = @Schema(implementation = CertificateStatsResponse.class))),
        @ApiResponse(responseCode = "404", description = "Usuário não encontrado")
    })
    @GetMapping("/users/{id}/certificates/stats")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public ResponseEntity<CertificateStatsResponse> getUserCertificateStats(
            @PathVariable("id") @Parameter(description = "ID do usuário") String userId) {
        
        CertificateStatsResponse stats = certificateService.getUserCertificateStats(userId);
        
        return ResponseEntity.ok(stats);
    }
    
    @Operation(summary = "Listar certificados de uma certificação", description = "Retorna todos os certificados emitidos para uma certificação específica")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Consulta realizada com sucesso",
                content = @Content(schema = @Schema(implementation = PageResponse.class))),
        @ApiResponse(responseCode = "404", description = "Certificação não encontrada"),
        @ApiResponse(responseCode = "403", description = "Sem permissão para acessar os certificados")
    })
    @GetMapping("/admin/certifications/{id}/certificates")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<PageResponse<CertificateSummaryResponse>> getCertificationCertificates(
            @PathVariable("id") @Parameter(description = "ID da certificação") String certificationId,
            @RequestParam(defaultValue = "0") @Parameter(description = "Número da página") int page,
            @RequestParam(defaultValue = "10") @Parameter(description = "Itens por página") int size,
            @RequestParam(defaultValue = "issueDate") @Parameter(description = "Campo para ordenação") String sort,
            @RequestParam(defaultValue = "desc") @Parameter(description = "Direção da ordenação (asc/desc)") String direction) {
        
        Sort.Direction sortDirection = "asc".equalsIgnoreCase(direction) ? Sort.Direction.ASC : Sort.Direction.DESC;
        PageRequest pageRequest = PageRequest.of(page, size, Sort.by(sortDirection, sort));
        
        Page<CertificateSummaryResponse> certificates = 
            certificateService.getCertificationCertificates(certificationId, pageRequest);
        
        return ResponseEntity.ok(new PageResponse<>(certificates));
    }
    
    @Operation(summary = "Listar todos os certificados", description = "Retorna todos os certificados (somente para administradores)")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Consulta realizada com sucesso",
                content = @Content(schema = @Schema(implementation = PageResponse.class))),
        @ApiResponse(responseCode = "403", description = "Sem permissão para listar certificados")
    })
    @GetMapping("/admin/certificates")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<PageResponse<CertificateSummaryResponse>> getAllCertificates(
            @RequestParam(defaultValue = "0") @Parameter(description = "Número da página") int page,
            @RequestParam(defaultValue = "10") @Parameter(description = "Itens por página") int size,
            @RequestParam(defaultValue = "issueDate") @Parameter(description = "Campo para ordenação") String sort,
            @RequestParam(defaultValue = "desc") @Parameter(description = "Direção da ordenação (asc/desc)") String direction) {
        
        Sort.Direction sortDirection = "asc".equalsIgnoreCase(direction) ? Sort.Direction.ASC : Sort.Direction.DESC;
        PageRequest pageRequest = PageRequest.of(page, size, Sort.by(sortDirection, sort));
        
        Page<CertificateSummaryResponse> certificates = certificateService.getAllCertificates(pageRequest);
        
        return ResponseEntity.ok(new PageResponse<>(certificates));
    }
    
    @Operation(summary = "Gerar PDF do certificado", description = "Gera e retorna a URL do arquivo PDF do certificado")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "PDF gerado com sucesso"),
        @ApiResponse(responseCode = "404", description = "Certificado não encontrado"),
        @ApiResponse(responseCode = "403", description = "Sem permissão para gerar o PDF")
    })
    @GetMapping("/certificates/{id}/pdf")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public ResponseEntity<String> generateCertificatePdf(
            @PathVariable("id") @Parameter(description = "ID do certificado") String certificateId) {
        
        String pdfUrl = certificateService.generateCertificatePdf(certificateId);
        return ResponseEntity.ok(pdfUrl);
    }
}