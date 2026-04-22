package com.example.portal.exam.api;

import com.example.portal.common.dto.PageResponse;
import com.example.portal.common.error.ApiError;
import com.example.portal.exam.dto.ExamTemplateRequest;
import com.example.portal.exam.dto.ExamTemplateResponse;
import com.example.portal.exam.dto.TemplateValidationResponse;
import com.example.portal.exam.service.ExamTemplateService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controller para gerenciamento de templates de exames
 */
@RestController
@RequestMapping("/api/exam-templates")
@RequiredArgsConstructor
@Tag(name = "Templates de Exame", description = "API para gerenciamento de templates de exames")
public class ExamTemplateController {

    private final ExamTemplateService examTemplateService;
    
    /**
     * Cria um novo template de exame
     */
    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Criar um novo template de exame", description = "Cria um novo template de exame para uma certificação. Requer permissão de administrador.")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Template criado com sucesso"),
        @ApiResponse(responseCode = "400", description = "Dados inválidos ou versão duplicada", 
                   content = @Content(schema = @Schema(implementation = ApiError.class))),
        @ApiResponse(responseCode = "401", description = "Não autorizado", 
                   content = @Content(schema = @Schema(implementation = ApiError.class))),
        @ApiResponse(responseCode = "403", description = "Acesso negado", 
                   content = @Content(schema = @Schema(implementation = ApiError.class))),
        @ApiResponse(responseCode = "404", description = "Certificação não encontrada", 
                   content = @Content(schema = @Schema(implementation = ApiError.class)))
    })
    public ResponseEntity<ExamTemplateResponse> createExamTemplate(
            @Valid @RequestBody ExamTemplateRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(examTemplateService.createExamTemplate(request));
    }
    
    /**
     * Atualiza um template de exame existente
     */
    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Atualizar um template de exame", description = "Atualiza um template de exame existente. Requer permissão de administrador.")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Template atualizado com sucesso"),
        @ApiResponse(responseCode = "400", description = "Dados inválidos ou versão duplicada", 
                   content = @Content(schema = @Schema(implementation = ApiError.class))),
        @ApiResponse(responseCode = "401", description = "Não autorizado", 
                   content = @Content(schema = @Schema(implementation = ApiError.class))),
        @ApiResponse(responseCode = "403", description = "Acesso negado", 
                   content = @Content(schema = @Schema(implementation = ApiError.class))),
        @ApiResponse(responseCode = "404", description = "Template ou certificação não encontrados", 
                   content = @Content(schema = @Schema(implementation = ApiError.class)))
    })
    public ResponseEntity<ExamTemplateResponse> updateExamTemplate(
            @PathVariable("id") String id,
            @Valid @RequestBody ExamTemplateRequest request) {
        return ResponseEntity.ok(examTemplateService.updateExamTemplate(id, request));
    }
    
    /**
     * Obtém detalhes de um template pelo ID
     */
    @GetMapping("/{id}")
    @Operation(summary = "Obter template por ID", description = "Retorna detalhes de um template específico pelo ID.")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Template encontrado"),
        @ApiResponse(responseCode = "404", description = "Template não encontrado", 
                   content = @Content(schema = @Schema(implementation = ApiError.class)))
    })
    public ResponseEntity<ExamTemplateResponse> getExamTemplateById(@PathVariable("id") String id) {
        return ResponseEntity.ok(examTemplateService.getExamTemplateById(id));
    }
    
    /**
     * Lista todos os templates
     */
    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Listar todos os templates", description = "Retorna uma lista paginada de todos os templates de exame. Requer permissão de administrador.")
    public ResponseEntity<PageResponse<ExamTemplateResponse>> getAllExamTemplates(
            @RequestParam(value = "page", defaultValue = "0") int page,
            @RequestParam(value = "size", defaultValue = "10") int size,
            @RequestParam(value = "sort", defaultValue = "name") String sort,
            @RequestParam(value = "direction", defaultValue = "asc") String direction) {
        
        Sort.Direction sortDirection = direction.equalsIgnoreCase("desc") ? 
                Sort.Direction.DESC : Sort.Direction.ASC;
        
        PageRequest pageRequest = PageRequest.of(page, size, sortDirection, sort);
        
        return ResponseEntity.ok(examTemplateService.getExamTemplatesPaged(pageRequest));
    }
    
    /**
     * Lista templates por certificação
     */
    @GetMapping("/by-certification/{certificationId}")
    @Operation(summary = "Listar templates por certificação", description = "Retorna uma lista de templates de exame disponíveis para uma certificação específica.")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Lista de templates"),
        @ApiResponse(responseCode = "404", description = "Certificação não encontrada", 
                   content = @Content(schema = @Schema(implementation = ApiError.class)))
    })
    public ResponseEntity<List<ExamTemplateResponse>> getExamTemplatesByCertification(
            @PathVariable("certificationId") String certificationId) {
        return ResponseEntity.ok(examTemplateService.getExamTemplatesByCertification(certificationId));
    }
    
    /**
     * Valida distribuição de questões em template
     */
    @PostMapping("/validate")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Validar distribuição de questões", description = "Verifica se há questões suficientes para a distribuição desejada no banco de questões.")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Resultado da validação")
    })
    public ResponseEntity<TemplateValidationResponse> validateTemplateDistribution(
            @Valid @RequestBody ExamTemplateRequest request) {
        return ResponseEntity.ok(examTemplateService.validateTemplateDistribution(request));
    }
    
    /**
     * Ativa um template de exame (e desativa automaticamente os outros da mesma certificação)
     */
    @PatchMapping("/{id}/activate")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Ativar um template", description = "Ativa um template de exame e desativa automaticamente todos os outros templates ativos da mesma certificação. Requer permissão de administrador.")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Template ativado com sucesso"),
        @ApiResponse(responseCode = "401", description = "Não autorizado", 
                   content = @Content(schema = @Schema(implementation = ApiError.class))),
        @ApiResponse(responseCode = "403", description = "Acesso negado", 
                   content = @Content(schema = @Schema(implementation = ApiError.class))),
        @ApiResponse(responseCode = "404", description = "Template não encontrado", 
                   content = @Content(schema = @Schema(implementation = ApiError.class)))
    })
    public ResponseEntity<ExamTemplateResponse> activateExamTemplate(@PathVariable("id") String id) {
        return ResponseEntity.ok(examTemplateService.activateExamTemplate(id));
    }
    
    /**
     * Desativa um template de exame
     */
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Desativar um template", description = "Desativa um template de exame existente. Requer permissão de administrador.")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "204", description = "Template desativado com sucesso"),
        @ApiResponse(responseCode = "401", description = "Não autorizado", 
                   content = @Content(schema = @Schema(implementation = ApiError.class))),
        @ApiResponse(responseCode = "403", description = "Acesso negado", 
                   content = @Content(schema = @Schema(implementation = ApiError.class))),
        @ApiResponse(responseCode = "404", description = "Template não encontrado", 
                   content = @Content(schema = @Schema(implementation = ApiError.class)))
    })
    public ResponseEntity<Void> deactivateExamTemplate(@PathVariable("id") String id) {
        examTemplateService.deactivateExamTemplate(id);
        return ResponseEntity.noContent().build();
    }
}