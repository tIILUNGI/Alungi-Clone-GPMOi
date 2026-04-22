package com.example.portal.admin.controller;

import java.util.Map;

import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.example.portal.admin.dto.AdminCertificationSettingsRequest;
import com.example.portal.admin.dto.AdminCertificationStatsResponse;
import com.example.portal.certification.CertificationLevel;
import com.example.portal.certification.dto.CertificationDetailResponse;
import com.example.portal.certification.dto.CertificationRequest;
import com.example.portal.certification.service.CertificationService;
import com.example.portal.common.dto.PageResponse;
import com.example.portal.common.error.ApiError;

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
 * Controller para operações administrativas de certificações
 */
@RestController
@RequestMapping("/api/admin/certifications")
@RequiredArgsConstructor
@PreAuthorize("hasRole('ADMIN')")
@Tag(name = "Admin - Certificações", description = "Operações administrativas para certificações")
public class AdminCertificationController {

    private static final Map<String, String> SORT_MAPPING = Map.of(
            "code", "code",
            "title", "title",
            "level", "level",
            "status", "active",
            "passingScore", "passingScore",
            "createdAt", "createdAt"
    );

    private final CertificationService certificationService;

    @GetMapping("/stats")
    @Operation(
        summary = "Obter estatísticas de certificações",
        description = "Retorna estatísticas gerais sobre certificações"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Estatísticas obtidas com sucesso"),
        @ApiResponse(responseCode = "401", description = "Não autorizado"),
        @ApiResponse(responseCode = "403", description = "Acesso negado")
    })
    public ResponseEntity<AdminCertificationStatsResponse> getCertificationStats() {
        return ResponseEntity.ok(certificationService.getAdminCertificationStats());
    }

    @GetMapping
    @Operation(
        summary = "Listar certificações (admin)",
        description = "Lista certificações com filtros, ordenação e paginação"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Lista retornada com sucesso"),
        @ApiResponse(responseCode = "401", description = "Não autorizado"),
        @ApiResponse(responseCode = "403", description = "Acesso negado"),
        @ApiResponse(responseCode = "400", description = "Parâmetros inválidos",
                content = @Content(schema = @Schema(implementation = ApiError.class)))
    })
    public ResponseEntity<PageResponse<CertificationDetailResponse>> listCertifications(
            @Parameter(description = "Número da página (inicia em 0)")
            @RequestParam(defaultValue = "0") int page,

            @Parameter(description = "Tamanho da página")
            @RequestParam(defaultValue = "20") int size,

            @Parameter(description = "Filtro de busca (código ou título)")
            @RequestParam(required = false) String search,

            @Parameter(description = "Filtrar por status (true=ativo, false=inativo)")
            @RequestParam(required = false) Boolean active,

            @Parameter(description = "Filtrar por nível")
            @RequestParam(required = false) CertificationLevel level,

            @Parameter(description = "Ordenação (campo,direção)")
            @RequestParam(required = false) String sort
    ) {
        String sortField = "createdAt";
        String sortDirection = "desc";

        if (sort != null && !sort.isBlank()) {
            String[] parts = sort.split(",");
            if (parts.length >= 1) {
                sortField = parts[0].trim();
            }
            if (parts.length >= 2) {
                sortDirection = parts[1].trim();
            }
        }

        String mappedField = SORT_MAPPING.getOrDefault(sortField, "createdAt");
        Sort.Direction direction = Sort.Direction.fromOptionalString(sortDirection).orElse(Sort.Direction.DESC);
        Pageable pageable = PageRequest.of(page, size, Sort.by(direction, mappedField));

        PageResponse<CertificationDetailResponse> response =
                certificationService.getAdminCertifications(search, active, level, pageable);

        return ResponseEntity.ok(response);
    }

    @PostMapping
    @Operation(
        summary = "Criar certificação",
        description = "Cria uma nova certificação"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Certificação criada"),
        @ApiResponse(responseCode = "400", description = "Dados inválidos",
                content = @Content(schema = @Schema(implementation = ApiError.class)))
    })
    public ResponseEntity<CertificationDetailResponse> createCertification(
            @Valid @RequestBody CertificationRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(certificationService.createCertification(request));
    }

    @GetMapping("/{id}")
    @Operation(
        summary = "Obter certificação",
        description = "Recupera os detalhes completos de uma certificação, incluindo as inativas"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Certificação encontrada"),
        @ApiResponse(responseCode = "404", description = "Certificação não encontrada",
                content = @Content(schema = @Schema(implementation = ApiError.class)))
    })
    public ResponseEntity<CertificationDetailResponse> getCertification(
            @PathVariable String id) {
        return ResponseEntity.ok(certificationService.getCertificationById(id));
    }

    @PutMapping("/{id}")
    @Operation(
        summary = "Atualizar certificação",
        description = "Atualiza uma certificação existente"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Certificação atualizada"),
        @ApiResponse(responseCode = "404", description = "Certificação não encontrada",
                content = @Content(schema = @Schema(implementation = ApiError.class)))
    })
    public ResponseEntity<CertificationDetailResponse> updateCertification(
            @PathVariable String id,
            @Valid @RequestBody CertificationRequest request) {
        return ResponseEntity.ok(certificationService.updateCertification(id, request));
    }

    @PatchMapping("/{id}/settings")
    @Operation(
        summary = "Atualizar configurações administrativas",
        description = "Atualiza configurações como status, destaque e visibilidade"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Configurações atualizadas com sucesso"),
        @ApiResponse(responseCode = "400", description = "Dados inválidos",
                content = @Content(schema = @Schema(implementation = ApiError.class))),
        @ApiResponse(responseCode = "404", description = "Certificação não encontrada",
                content = @Content(schema = @Schema(implementation = ApiError.class)))
    })
    public ResponseEntity<CertificationDetailResponse> updateCertificationSettings(
            @PathVariable String id,
            @Valid @RequestBody AdminCertificationSettingsRequest request) {
        return ResponseEntity.ok(certificationService.updateAdminCertificationSettings(id, request));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(
        summary = "Remover certificação",
        description = "Remove (desativa) uma certificação"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "204", description = "Certificação removida"),
        @ApiResponse(responseCode = "404", description = "Certificação não encontrada",
                content = @Content(schema = @Schema(implementation = ApiError.class)))
    })
    public void deleteCertification(@PathVariable String id) {
        certificationService.deleteCertification(id);
    }
}