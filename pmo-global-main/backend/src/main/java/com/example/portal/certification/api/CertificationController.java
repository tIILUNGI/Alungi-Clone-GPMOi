package com.example.portal.certification.api;

import java.util.List;

import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.portal.certification.CertificationLevel;
import com.example.portal.certification.dto.CertificationDetailResponse;
import com.example.portal.certification.dto.CertificationStatsResponse;
import com.example.portal.certification.dto.CertificationSummaryResponse;
import com.example.portal.certification.service.CertificationService;
import com.example.portal.common.dto.PageResponse;
import com.example.portal.common.error.ApiError;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;

/**
 * Controller para gerenciamento de certificações
 */
@RestController
@RequestMapping("/api/certifications")
@RequiredArgsConstructor
@Tag(name = "Certificações", description = "API para gerenciamento de certificações")
public class CertificationController {

    private final CertificationService certificationService;
    
    
    /**
     * Obtém detalhes de uma certificação pelo ID
     */
    @GetMapping("/{id}")
    @Operation(summary = "Obter certificação por ID", description = "Retorna detalhes de uma certificação específica pelo ID.")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Certificação encontrada"),
        @ApiResponse(responseCode = "404", description = "Certificação não encontrada", 
                   content = @Content(schema = @Schema(implementation = ApiError.class)))
    })
    public ResponseEntity<CertificationDetailResponse> getCertificationById(
            @PathVariable("id") String id) {
        return ResponseEntity.ok(certificationService.getCertificationById(id));
    }
    
    /**
     * Obtém detalhes de uma certificação pelo código
     */
    @GetMapping("/code/{code}")
    @Operation(summary = "Obter certificação por código", description = "Retorna detalhes de uma certificação específica pelo código único.")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Certificação encontrada"),
        @ApiResponse(responseCode = "404", description = "Certificação não encontrada", 
                   content = @Content(schema = @Schema(implementation = ApiError.class)))
    })
    public ResponseEntity<CertificationDetailResponse> getCertificationByCode(
            @PathVariable("code") String code) {
        return ResponseEntity.ok(certificationService.getCertificationByCode(code));
    }
    
    /**
     * Lista todas as certificações (paginado)
     */
    @GetMapping
    @Operation(summary = "Listar todas as certificações", description = "Retorna uma lista paginada de todas as certificações.")
    public ResponseEntity<PageResponse<CertificationSummaryResponse>> getAllCertifications(
            @RequestParam(value = "page", defaultValue = "0") int page,
            @RequestParam(value = "size", defaultValue = "10") int size,
            @RequestParam(value = "sort", defaultValue = "title") String sort,
            @RequestParam(value = "direction", defaultValue = "asc") String direction) {
        
        Sort.Direction sortDirection = direction.equalsIgnoreCase("desc") ? 
                Sort.Direction.DESC : Sort.Direction.ASC;
        
        PageRequest pageRequest = PageRequest.of(page, size, sortDirection, sort);
        
        return ResponseEntity.ok(certificationService.getAllCertifications(pageRequest));
    }
    
    /**
     * Lista certificações ativas (paginado)
     */
    @GetMapping("/active")
    @Operation(summary = "Listar certificações ativas", description = "Retorna uma lista paginada de certificações ativas.")
    public ResponseEntity<PageResponse<CertificationSummaryResponse>> getActiveCertifications(
            @RequestParam(value = "page", defaultValue = "0") int page,
            @RequestParam(value = "size", defaultValue = "10") int size,
            @RequestParam(value = "sort", defaultValue = "title") String sort,
            @RequestParam(value = "direction", defaultValue = "asc") String direction) {
        
        Sort.Direction sortDirection = direction.equalsIgnoreCase("desc") ? 
                Sort.Direction.DESC : Sort.Direction.ASC;
        
        PageRequest pageRequest = PageRequest.of(page, size, sortDirection, sort);
        
        return ResponseEntity.ok(certificationService.getActiveCertifications(pageRequest));
    }
    
    /**
     * Lista certificações em destaque
     */
    @GetMapping("/featured")
    @Operation(summary = "Listar certificações em destaque", description = "Retorna uma lista de certificações marcadas como destaque.")
    public ResponseEntity<List<CertificationSummaryResponse>> getFeaturedCertifications() {
        return ResponseEntity.ok(certificationService.getFeaturedCertifications());
    }
    
    /**
     * Busca certificações por termo e/ou nível
     */
    @GetMapping("/search")
    @Operation(summary = "Buscar certificações", description = "Pesquisa certificações por termo e/ou nível de dificuldade.")
    public ResponseEntity<PageResponse<CertificationSummaryResponse>> searchCertifications(
            @RequestParam(value = "query", required = false) String query,
            @RequestParam(value = "level", required = false) CertificationLevel level,
            @RequestParam(value = "page", defaultValue = "0") int page,
            @RequestParam(value = "size", defaultValue = "10") int size,
            @RequestParam(value = "sort", defaultValue = "title") String sort,
            @RequestParam(value = "direction", defaultValue = "asc") String direction) {
        
        Sort.Direction sortDirection = direction.equalsIgnoreCase("desc") ? 
                Sort.Direction.DESC : Sort.Direction.ASC;
        
        PageRequest pageRequest = PageRequest.of(page, size, sortDirection, sort);
        
        return ResponseEntity.ok(certificationService.searchCertifications(query, level, pageRequest));
    }
    
    /**
     * Lista certificações disponíveis para candidatura do usuário
     * Filtra certificações onde o usuário não possui candidatura pendente/aprovada
     */
    @GetMapping("/available-for-application")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    @Operation(summary = "Listar certificações disponíveis para candidatura", 
               description = "Retorna certificações disponíveis para o usuário se candidatar (sem candidaturas ativas).")
    public ResponseEntity<PageResponse<CertificationSummaryResponse>> getAvailableForApplication(
            @RequestParam(value = "userId") String userId,
            @RequestParam(value = "page", defaultValue = "0") int page,
            @RequestParam(value = "size", defaultValue = "20") int size) {
        
        PageRequest pageRequest = PageRequest.of(page, size, Sort.by("title").ascending());
        
        return ResponseEntity.ok(certificationService.getAvailableForApplication(userId, pageRequest));
    }
    
    /**
     * Obtém estatísticas gerais sobre certificações e usuários certificados
     */
    @GetMapping("/stats")
    @Operation(summary = "Obter estatísticas de certificações", description = "Retorna estatísticas gerais sobre certificações e usuários certificados.")
    public ResponseEntity<CertificationStatsResponse> getCertificationStats() {
        return ResponseEntity.ok(certificationService.getStats());
    }
}