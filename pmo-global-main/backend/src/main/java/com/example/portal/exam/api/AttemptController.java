package com.example.portal.exam.api;

import com.example.portal.security.UserPrincipal;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.portal.common.error.ApiError;
import com.example.portal.exam.dto.AttemptDetailResponse;
import com.example.portal.exam.dto.AttemptResultResponse;
import com.example.portal.exam.dto.AttemptSearchRequest;
import com.example.portal.exam.dto.AttemptSearchResponse;
import com.example.portal.exam.dto.AttemptSummaryResponse;
import com.example.portal.exam.dto.QuestionAnswerRequest;
import com.example.portal.exam.dto.SimulationStatsResponse;
import com.example.portal.exam.dto.StartAttemptRequest;
import com.example.portal.exam.dto.StartAttemptResponse;
import com.example.portal.exam.dto.SubmitAttemptRequest;
import com.example.portal.exam.service.AttemptService;
import com.example.portal.security.CurrentUser;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

/**
 * Controller para gerenciamento de tentativas de exame
 */
@RestController
@RequestMapping("/api/attempts")
@RequiredArgsConstructor
@Tag(name = "Tentativas de Exame", description = "API para gerenciamento de tentativas e simulações de exame")
public class AttemptController {

    private final AttemptService attemptService;
    
    /**
     * Inicia uma nova tentativa (simulação ou exame oficial)
     */
    @Operation(summary = "Inicia uma nova tentativa", 
               description = "Inicia uma nova tentativa de exame ou simulação")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Tentativa iniciada com sucesso"),
        @ApiResponse(responseCode = "400", description = "Dados inválidos", 
                     content = @Content(schema = @Schema(implementation = ApiError.class))),
        @ApiResponse(responseCode = "401", description = "Não autorizado", 
                     content = @Content(schema = @Schema(implementation = ApiError.class))),
        @ApiResponse(responseCode = "403", description = "Proibido", 
                     content = @Content(schema = @Schema(implementation = ApiError.class))),
        @ApiResponse(responseCode = "404", description = "Certificação não encontrada", 
                     content = @Content(schema = @Schema(implementation = ApiError.class)))
    })
    @PostMapping("/start")
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<StartAttemptResponse> startAttempt(
            @Valid @RequestBody StartAttemptRequest request,
            @CurrentUser UserPrincipal currentUser) {
        
        StartAttemptResponse response = attemptService.startAttempt(request, currentUser.getId());
        return ResponseEntity.ok(response);
    }
    
    /**
     * Salva a resposta de uma questão individual
     */
    @Operation(summary = "Salva resposta de questão", 
               description = "Salva a resposta de uma questão individual durante a tentativa")
    @ApiResponses({
        @ApiResponse(responseCode = "204", description = "Resposta salva com sucesso"),
        @ApiResponse(responseCode = "400", description = "Dados inválidos", 
                     content = @Content(schema = @Schema(implementation = ApiError.class))),
        @ApiResponse(responseCode = "401", description = "Não autorizado", 
                     content = @Content(schema = @Schema(implementation = ApiError.class))),
        @ApiResponse(responseCode = "403", description = "Proibido", 
                     content = @Content(schema = @Schema(implementation = ApiError.class))),
        @ApiResponse(responseCode = "404", description = "Tentativa ou questão não encontrada", 
                     content = @Content(schema = @Schema(implementation = ApiError.class)))
    })
    @PutMapping("/{attemptId}/answers")
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<Void> saveQuestionAnswer(
            @PathVariable String attemptId,
            @Valid @RequestBody QuestionAnswerRequest request,
            @CurrentUser UserPrincipal currentUser) {
        
        attemptService.saveQuestionAnswer(attemptId, request, currentUser.getId());
        return ResponseEntity.noContent().build();
    }
    
    /**
     * Submete uma tentativa para avaliação
     */
    @Operation(summary = "Submete tentativa", 
               description = "Submete uma tentativa completa para avaliação")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Tentativa avaliada com sucesso"),
        @ApiResponse(responseCode = "400", description = "Dados inválidos", 
                     content = @Content(schema = @Schema(implementation = ApiError.class))),
        @ApiResponse(responseCode = "401", description = "Não autorizado", 
                     content = @Content(schema = @Schema(implementation = ApiError.class))),
        @ApiResponse(responseCode = "403", description = "Proibido", 
                     content = @Content(schema = @Schema(implementation = ApiError.class))),
        @ApiResponse(responseCode = "404", description = "Tentativa não encontrada", 
                     content = @Content(schema = @Schema(implementation = ApiError.class)))
    })
    @PostMapping("/submit")
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<AttemptResultResponse> submitAttempt(
            @Valid @RequestBody SubmitAttemptRequest request,
            @CurrentUser UserPrincipal currentUser) {
        
        AttemptResultResponse response = attemptService.submitAttempt(request, currentUser.getId());
        return ResponseEntity.ok(response);
    }
    
    /**
     * Marca uma tentativa como expirada
     */
    @Operation(summary = "Marca tentativa como expirada", 
               description = "Marca uma tentativa como expirada quando o tempo limite é atingido no frontend. A avaliação será processada automaticamente pelo job em até 5 minutos.")
    @ApiResponses({
        @ApiResponse(responseCode = "204", description = "Tentativa marcada como expirada com sucesso"),
        @ApiResponse(responseCode = "400", description = "Tentativa não pode ser marcada como expirada", 
                     content = @Content(schema = @Schema(implementation = ApiError.class))),
        @ApiResponse(responseCode = "401", description = "Não autorizado", 
                     content = @Content(schema = @Schema(implementation = ApiError.class))),
        @ApiResponse(responseCode = "403", description = "Proibido", 
                     content = @Content(schema = @Schema(implementation = ApiError.class))),
        @ApiResponse(responseCode = "404", description = "Tentativa não encontrada", 
                     content = @Content(schema = @Schema(implementation = ApiError.class)))
    })
    @PostMapping("/{attemptId}/expire")
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<Void> expireAttempt(
            @PathVariable String attemptId,
            @CurrentUser UserPrincipal currentUser) {
        
        attemptService.expireAttempt(attemptId, currentUser.getId());
        return ResponseEntity.noContent().build();
    }
    
    /**
     * Obtém detalhes de uma tentativa específica
     */
    @Operation(summary = "Obtém tentativa", 
               description = "Obtém detalhes de uma tentativa específica")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Tentativa encontrada com sucesso"),
        @ApiResponse(responseCode = "401", description = "Não autorizado", 
                     content = @Content(schema = @Schema(implementation = ApiError.class))),
        @ApiResponse(responseCode = "403", description = "Proibido", 
                     content = @Content(schema = @Schema(implementation = ApiError.class))),
        @ApiResponse(responseCode = "404", description = "Tentativa não encontrada", 
                     content = @Content(schema = @Schema(implementation = ApiError.class)))
    })
    @GetMapping("/{attemptId}")
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<AttemptSummaryResponse> getAttempt(
            @PathVariable String attemptId,
            @CurrentUser UserPrincipal currentUser) {
        
        AttemptSummaryResponse response = attemptService.getAttempt(attemptId, currentUser.getId());
        return ResponseEntity.ok(response);
    }
    
    /**
     * Obtém detalhes completos de uma tentativa (com questões e opções) para sessão de prática
     */
    @Operation(summary = "Obtém detalhes completos da tentativa", 
               description = "Retorna detalhes completos de uma tentativa incluindo questões e opções para sessão de prática")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Detalhes obtidos com sucesso"),
        @ApiResponse(responseCode = "401", description = "Não autorizado", 
                     content = @Content(schema = @Schema(implementation = ApiError.class))),
        @ApiResponse(responseCode = "403", description = "Proibido", 
                     content = @Content(schema = @Schema(implementation = ApiError.class))),
        @ApiResponse(responseCode = "404", description = "Tentativa não encontrada", 
                     content = @Content(schema = @Schema(implementation = ApiError.class)))
    })
    @GetMapping("/{attemptId}/detail")
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<AttemptDetailResponse> getAttemptDetail(
            @PathVariable String attemptId,
            @CurrentUser UserPrincipal currentUser) {
        
        AttemptDetailResponse response = attemptService.getAttemptDetail(attemptId, currentUser.getId());
        return ResponseEntity.ok(response);
    }
    
    /**
     * Cancela uma tentativa em progresso
     */
    @Operation(summary = "Cancela tentativa em progresso", 
               description = "Cancela uma tentativa que está em andamento, permitindo iniciar uma nova")
    @ApiResponses({
        @ApiResponse(responseCode = "204", description = "Tentativa cancelada com sucesso"),
        @ApiResponse(responseCode = "400", description = "Tentativa não pode ser cancelada", 
                     content = @Content(schema = @Schema(implementation = ApiError.class))),
        @ApiResponse(responseCode = "401", description = "Não autorizado", 
                     content = @Content(schema = @Schema(implementation = ApiError.class))),
        @ApiResponse(responseCode = "403", description = "Proibido", 
                     content = @Content(schema = @Schema(implementation = ApiError.class))),
        @ApiResponse(responseCode = "404", description = "Tentativa não encontrada", 
                     content = @Content(schema = @Schema(implementation = ApiError.class)))
    })
    @DeleteMapping("/{attemptId}")
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<Void> cancelAttempt(
            @PathVariable String attemptId,
            @CurrentUser UserPrincipal currentUser) {
        
        attemptService.cancelAttempt(attemptId, currentUser.getId());
        return ResponseEntity.noContent().build();
    }
    
    /**
     * Obtém o resultado detalhado de uma tentativa
     */
    @Operation(summary = "Obtém resultado de tentativa", 
               description = "Obtém o resultado detalhado de uma tentativa finalizada")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Resultado encontrado com sucesso"),
        @ApiResponse(responseCode = "400", description = "A tentativa ainda não foi avaliada", 
                     content = @Content(schema = @Schema(implementation = ApiError.class))),
        @ApiResponse(responseCode = "401", description = "Não autorizado", 
                     content = @Content(schema = @Schema(implementation = ApiError.class))),
        @ApiResponse(responseCode = "403", description = "Proibido", 
                     content = @Content(schema = @Schema(implementation = ApiError.class))),
        @ApiResponse(responseCode = "404", description = "Tentativa não encontrada", 
                     content = @Content(schema = @Schema(implementation = ApiError.class)))
    })
    @GetMapping("/{attemptId}/result")
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<AttemptResultResponse> getAttemptResult(
            @PathVariable String attemptId,
            @CurrentUser UserPrincipal currentUser) {
        
        AttemptResultResponse response = attemptService.getAttemptResult(attemptId, currentUser.getId());
        return ResponseEntity.ok(response);
    }
    
    /**
     * Lista todas as tentativas do usuário atual
     */
    @Operation(summary = "Lista tentativas do usuário", 
               description = "Lista todas as tentativas do usuário atual")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Tentativas encontradas com sucesso"),
        @ApiResponse(responseCode = "401", description = "Não autorizado", 
                     content = @Content(schema = @Schema(implementation = ApiError.class)))
    })
    @GetMapping("/my")
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<AttemptSearchResponse> getCurrentUserAttempts(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @CurrentUser UserPrincipal currentUser) {
        
        AttemptSearchResponse response = attemptService.getUserAttempts(currentUser.getId(), page, size);
        return ResponseEntity.ok(response);
    }
    
    /**
     * Lista apenas tentativas de simulação do usuário atual
     */
    @Operation(summary = "Lista tentativas de simulação do usuário", 
               description = "Lista apenas tentativas de simulação (não oficiais) do usuário atual")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Tentativas encontradas com sucesso"),
        @ApiResponse(responseCode = "401", description = "Não autorizado", 
                     content = @Content(schema = @Schema(implementation = ApiError.class)))
    })
    @GetMapping("/my/simulations")
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<AttemptSearchResponse> getCurrentUserSimulations(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @CurrentUser UserPrincipal currentUser) {
        
        AttemptSearchResponse response = attemptService.getUserSimulations(currentUser.getId(), page, size);
        return ResponseEntity.ok(response);
    }
    
    /**
     * Obtém estatísticas de simulação do usuário atual
     */
    @Operation(summary = "Obtém estatísticas de simulação", 
               description = "Retorna estatísticas consolidadas das simulações do usuário (total, média, aprovados, reprovados)")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Estatísticas calculadas com sucesso"),
        @ApiResponse(responseCode = "401", description = "Não autorizado", 
                     content = @Content(schema = @Schema(implementation = ApiError.class)))
    })
    @GetMapping("/my/simulations/stats")
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<SimulationStatsResponse> getSimulationStats(
            @CurrentUser UserPrincipal currentUser) {
        
        SimulationStatsResponse response = attemptService.getSimulationStats(currentUser.getId());
        return ResponseEntity.ok(response);
    }
    
    /**
     * Lista apenas tentativas oficiais de exame do usuário atual
     */
    @Operation(summary = "Lista tentativas oficiais do usuário", 
               description = "Lista apenas tentativas oficiais de exame do usuário atual")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Tentativas encontradas com sucesso"),
        @ApiResponse(responseCode = "401", description = "Não autorizado", 
                     content = @Content(schema = @Schema(implementation = ApiError.class)))
    })
    @GetMapping("/my/official")
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<AttemptSearchResponse> getCurrentUserOfficialAttempts(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @CurrentUser UserPrincipal currentUser) {
        
        AttemptSearchResponse response = attemptService.getUserOfficialAttempts(currentUser.getId(), page, size);
        return ResponseEntity.ok(response);
    }
    
    /**
     * Lista tentativas do usuário para uma certificação específica
     */
    @Operation(summary = "Lista tentativas por certificação", 
               description = "Lista tentativas do usuário para uma certificação específica")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Tentativas encontradas com sucesso"),
        @ApiResponse(responseCode = "401", description = "Não autorizado", 
                     content = @Content(schema = @Schema(implementation = ApiError.class))),
        @ApiResponse(responseCode = "404", description = "Certificação não encontrada", 
                     content = @Content(schema = @Schema(implementation = ApiError.class)))
    })
    @GetMapping("/my/certification/{certificationId}")
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<AttemptSearchResponse> getUserAttemptsByCertification(
            @PathVariable String certificationId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @CurrentUser UserPrincipal currentUser) {
        
        AttemptSearchResponse response = attemptService.getUserAttemptsByCertification(
                currentUser.getId(), certificationId, page, size);
                
        return ResponseEntity.ok(response);
    }
    
    /**
     * Verifica se o usuário passou em uma certificação
     */
    @Operation(summary = "Verifica aprovação", 
               description = "Verifica se o usuário passou em uma certificação")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Verificação realizada com sucesso"),
        @ApiResponse(responseCode = "401", description = "Não autorizado", 
                     content = @Content(schema = @Schema(implementation = ApiError.class))),
        @ApiResponse(responseCode = "404", description = "Certificação não encontrada", 
                     content = @Content(schema = @Schema(implementation = ApiError.class)))
    })
    @GetMapping("/certification/{certificationId}/passed")
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<Boolean> hasUserPassedCertification(
            @PathVariable String certificationId,
            @CurrentUser UserPrincipal currentUser) {
        
        boolean passed = attemptService.hasUserPassedCertification(currentUser.getId(), certificationId);
        return ResponseEntity.ok(passed);
    }
    
    /**
     * Pesquisa tentativas (somente admin)
     */
    @Operation(summary = "Pesquisa tentativas", 
               description = "Pesquisa tentativas com filtros (requer permissões de administrador)")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Pesquisa realizada com sucesso"),
        @ApiResponse(responseCode = "401", description = "Não autorizado", 
                     content = @Content(schema = @Schema(implementation = ApiError.class))),
        @ApiResponse(responseCode = "403", description = "Proibido", 
                     content = @Content(schema = @Schema(implementation = ApiError.class)))
    })
    @PostMapping("/search")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<AttemptSearchResponse> searchAttempts(
            @Valid @RequestBody AttemptSearchRequest request) {
        
        AttemptSearchResponse response = attemptService.searchAttempts(request);
        return ResponseEntity.ok(response);
    }
    
    /**
     * Avalia uma tentativa manualmente (somente admin)
     */
    @Operation(summary = "Avalia tentativa manualmente", 
               description = "Avalia uma tentativa manualmente (requer permissões de administrador)")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Tentativa avaliada com sucesso"),
        @ApiResponse(responseCode = "400", description = "A tentativa não está pronta para avaliação", 
                     content = @Content(schema = @Schema(implementation = ApiError.class))),
        @ApiResponse(responseCode = "401", description = "Não autorizado", 
                     content = @Content(schema = @Schema(implementation = ApiError.class))),
        @ApiResponse(responseCode = "403", description = "Proibido", 
                     content = @Content(schema = @Schema(implementation = ApiError.class))),
        @ApiResponse(responseCode = "404", description = "Tentativa não encontrada", 
                     content = @Content(schema = @Schema(implementation = ApiError.class)))
    })
    @PostMapping("/{attemptId}/grade")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<AttemptResultResponse> gradeAttemptManually(
            @PathVariable String attemptId) {
        
        AttemptResultResponse response = attemptService.gradeAttemptManually(attemptId);
        return ResponseEntity.ok(response);
    }
    
    /**
     * Processa tentativas expiradas (somente admin)
     * Este endpoint pode ser chamado manualmente ou por um job agendado
     */
    @Operation(summary = "Processa tentativas expiradas", 
               description = "Atualiza o status de tentativas que expiraram (requer permissões de administrador)")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Processamento realizado com sucesso"),
        @ApiResponse(responseCode = "401", description = "Não autorizado", 
                     content = @Content(schema = @Schema(implementation = ApiError.class))),
        @ApiResponse(responseCode = "403", description = "Proibido", 
                     content = @Content(schema = @Schema(implementation = ApiError.class)))
    })
    @PostMapping("/process-expired")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Integer> processExpiredAttempts() {
        int count = attemptService.processExpiredAttempts();
        return ResponseEntity.ok(count);
    }
}