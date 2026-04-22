package com.example.portal.question.api;

import com.example.portal.common.dto.PageResponse;
import com.example.portal.common.error.ApiError;
import com.example.portal.question.dto.QuestionDetailResponse;
import com.example.portal.question.dto.QuestionDomainStatsResponse;
import com.example.portal.question.dto.QuestionDifficultyStatsResponse;
import com.example.portal.question.dto.QuestionOverviewStatsRequest;
import com.example.portal.question.dto.QuestionOverviewStatsResponse;
import com.example.portal.question.dto.QuestionRequest;
import com.example.portal.question.dto.QuestionSearchRequest;
import com.example.portal.question.dto.QuestionSummaryResponse;
import com.example.portal.question.dto.QuestionBulkDeactivateRequest;
import com.example.portal.question.service.QuestionService;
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

/**
 * Controller para gerenciamento de questões
 */
@RestController
@RequestMapping("/api/questions")
@RequiredArgsConstructor
@Tag(name = "Questões", description = "API para gerenciamento do banco de questões")
public class QuestionController {

    private final QuestionService questionService;
    
    /**
     * Cria uma nova questão
     */
    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Criar uma nova questão", description = "Cria uma nova questão no banco de questões. Requer permissão de administrador.")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Questão criada com sucesso"),
        @ApiResponse(responseCode = "400", description = "Dados inválidos", 
                   content = @Content(schema = @Schema(implementation = ApiError.class))),
        @ApiResponse(responseCode = "401", description = "Não autorizado", 
                   content = @Content(schema = @Schema(implementation = ApiError.class))),
        @ApiResponse(responseCode = "403", description = "Acesso negado", 
                   content = @Content(schema = @Schema(implementation = ApiError.class))),
        @ApiResponse(responseCode = "404", description = "Certificação não encontrada", 
                   content = @Content(schema = @Schema(implementation = ApiError.class)))
    })
    public ResponseEntity<QuestionDetailResponse> createQuestion(
            @Valid @RequestBody QuestionRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(questionService.createQuestion(request));
    }
    
    /**
     * Atualiza uma questão existente
     */
    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Atualizar uma questão", description = "Atualiza uma questão existente no banco de questões. Requer permissão de administrador.")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Questão atualizada com sucesso"),
        @ApiResponse(responseCode = "400", description = "Dados inválidos", 
                   content = @Content(schema = @Schema(implementation = ApiError.class))),
        @ApiResponse(responseCode = "401", description = "Não autorizado", 
                   content = @Content(schema = @Schema(implementation = ApiError.class))),
        @ApiResponse(responseCode = "403", description = "Acesso negado", 
                   content = @Content(schema = @Schema(implementation = ApiError.class))),
        @ApiResponse(responseCode = "404", description = "Questão ou certificação não encontrada", 
                   content = @Content(schema = @Schema(implementation = ApiError.class)))
    })
    public ResponseEntity<QuestionDetailResponse> updateQuestion(
            @PathVariable("id") String id,
            @Valid @RequestBody QuestionRequest request) {
        return ResponseEntity.ok(questionService.updateQuestion(id, request));
    }
    
    /**
     * Obtém detalhes de uma questão pelo ID
     */
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    @Operation(summary = "Obter questão por ID", description = "Retorna detalhes de uma questão específica pelo ID.")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Questão encontrada"),
        @ApiResponse(responseCode = "401", description = "Não autorizado", 
                   content = @Content(schema = @Schema(implementation = ApiError.class))),
        @ApiResponse(responseCode = "404", description = "Questão não encontrada", 
                   content = @Content(schema = @Schema(implementation = ApiError.class)))
    })
    public ResponseEntity<QuestionDetailResponse> getQuestionById(@PathVariable("id") String id) {
        return ResponseEntity.ok(questionService.getQuestionById(id));
    }
    
    /**
     * Lista todas as questões
     */
    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Listar todas as questões", description = "Retorna uma lista paginada de todas as questões. Requer permissão de administrador.")
    public ResponseEntity<PageResponse<QuestionSummaryResponse>> getAllQuestions(
            @RequestParam(value = "page", defaultValue = "0") int page,
            @RequestParam(value = "size", defaultValue = "10") int size,
            @RequestParam(value = "sort", defaultValue = "content") String sort,
            @RequestParam(value = "direction", defaultValue = "asc") String direction) {
        
        Sort.Direction sortDirection = direction.equalsIgnoreCase("desc") ? 
                Sort.Direction.DESC : Sort.Direction.ASC;
        
        PageRequest pageRequest = PageRequest.of(page, size, sortDirection, sort);
        
        return ResponseEntity.ok(questionService.getAllQuestions(pageRequest));
    }
    
    /**
     * Lista questões por certificação
     */
    @GetMapping("/by-certification/{certificationId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    @Operation(summary = "Listar questões por certificação", description = "Retorna uma lista paginada de questões para uma certificação específica.")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Lista de questões"),
        @ApiResponse(responseCode = "401", description = "Não autorizado", 
                   content = @Content(schema = @Schema(implementation = ApiError.class))),
        @ApiResponse(responseCode = "404", description = "Certificação não encontrada", 
                   content = @Content(schema = @Schema(implementation = ApiError.class)))
    })
    public ResponseEntity<PageResponse<QuestionSummaryResponse>> getQuestionsByCertification(
            @PathVariable("certificationId") String certificationId,
            @RequestParam(value = "page", defaultValue = "0") int page,
            @RequestParam(value = "size", defaultValue = "10") int size,
            @RequestParam(value = "sort", defaultValue = "content") String sort,
            @RequestParam(value = "direction", defaultValue = "asc") String direction) {
        
        Sort.Direction sortDirection = direction.equalsIgnoreCase("desc") ? 
                Sort.Direction.DESC : Sort.Direction.ASC;
        
        PageRequest pageRequest = PageRequest.of(page, size, sortDirection, sort);
        
        return ResponseEntity.ok(questionService.getQuestionsByCertification(certificationId, pageRequest));
    }
    
    /**
     * Busca questões com critérios avançados
     */
    @PostMapping("/search")
    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    @Operation(summary = "Buscar questões", description = "Pesquisa questões com critérios avançados de filtragem.")
    public ResponseEntity<PageResponse<QuestionSummaryResponse>> searchQuestions(
            @Valid @RequestBody QuestionSearchRequest searchRequest) {
        return ResponseEntity.ok(questionService.searchQuestions(searchRequest));
    }
    
    /**
     * Desativa uma questão
     */
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Desativar uma questão", description = "Desativa uma questão existente. Requer permissão de administrador.")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "204", description = "Questão desativada com sucesso"),
        @ApiResponse(responseCode = "401", description = "Não autorizado", 
                   content = @Content(schema = @Schema(implementation = ApiError.class))),
        @ApiResponse(responseCode = "403", description = "Acesso negado", 
                   content = @Content(schema = @Schema(implementation = ApiError.class))),
        @ApiResponse(responseCode = "404", description = "Questão não encontrada", 
                   content = @Content(schema = @Schema(implementation = ApiError.class)))
    })
    public ResponseEntity<Void> deactivateQuestion(@PathVariable("id") String id) {
        questionService.deactivateQuestion(id);
        return ResponseEntity.noContent().build();
    }
    
    /**
     * Desativa múltiplas questões em uma única requisição
     */
    @PostMapping("/deactivate-batch")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Desativar questões em lote", description = "Remove um conjunto de questões do pool ativo de uma só vez. Requer permissão de administrador.")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "204", description = "Operação concluída"),
        @ApiResponse(responseCode = "400", description = "Dados inválidos", 
                   content = @Content(schema = @Schema(implementation = ApiError.class))),
        @ApiResponse(responseCode = "401", description = "Não autorizado", 
                   content = @Content(schema = @Schema(implementation = ApiError.class))),
        @ApiResponse(responseCode = "403", description = "Acesso negado", 
                   content = @Content(schema = @Schema(implementation = ApiError.class)))
    })
    public ResponseEntity<Void> deactivateBatch(@Valid @RequestBody QuestionBulkDeactivateRequest request) {
        questionService.deactivateQuestions(request.getIds());
        return ResponseEntity.noContent().build();
    }

    /**
     * Obtém estatísticas consolidadas do banco de questões
     */
    @PostMapping("/stats/overview")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Estatísticas gerais", description = "Retorna métricas globais de questões aplicando filtros opcionais.")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Estatísticas calculadas"),
        @ApiResponse(responseCode = "401", description = "Não autorizado", 
                   content = @Content(schema = @Schema(implementation = ApiError.class))),
        @ApiResponse(responseCode = "403", description = "Acesso negado", 
                   content = @Content(schema = @Schema(implementation = ApiError.class)))
    })
    public ResponseEntity<QuestionOverviewStatsResponse> getOverviewStats(
            @Valid @RequestBody QuestionOverviewStatsRequest request) {
        return ResponseEntity.ok(questionService.getOverviewStats(request));
    }

    /**
     * Obtém estatísticas de questões por domínio
     */
    @GetMapping("/stats/domain/{certificationId}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Estatísticas por domínio", description = "Retorna estatísticas de questões por domínio para uma certificação específica.")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Estatísticas por domínio"),
        @ApiResponse(responseCode = "401", description = "Não autorizado", 
                   content = @Content(schema = @Schema(implementation = ApiError.class))),
        @ApiResponse(responseCode = "403", description = "Acesso negado", 
                   content = @Content(schema = @Schema(implementation = ApiError.class))),
        @ApiResponse(responseCode = "404", description = "Certificação não encontrada", 
                   content = @Content(schema = @Schema(implementation = ApiError.class)))
    })
    public ResponseEntity<QuestionDomainStatsResponse> getQuestionStatsByDomain(
            @PathVariable("certificationId") String certificationId) {
        return ResponseEntity.ok(questionService.getQuestionStatsByCertification(certificationId));
    }
    
    /**
     * Obtém estatísticas de questões por dificuldade
     */
    @GetMapping("/stats/difficulty/{certificationId}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Estatísticas por dificuldade", description = "Retorna estatísticas de questões por nível de dificuldade para uma certificação específica.")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Estatísticas por dificuldade"),
        @ApiResponse(responseCode = "401", description = "Não autorizado", 
                   content = @Content(schema = @Schema(implementation = ApiError.class))),
        @ApiResponse(responseCode = "403", description = "Acesso negado", 
                   content = @Content(schema = @Schema(implementation = ApiError.class))),
        @ApiResponse(responseCode = "404", description = "Certificação não encontrada", 
                   content = @Content(schema = @Schema(implementation = ApiError.class)))
    })
    public ResponseEntity<QuestionDifficultyStatsResponse> getQuestionStatsByDifficulty(
            @PathVariable("certificationId") String certificationId) {
        return ResponseEntity.ok(questionService.getQuestionStatsByDifficulty(certificationId));
    }
}