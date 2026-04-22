package com.example.portal.exam.api;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.portal.common.dto.PageResponse;
import com.example.portal.common.error.ApiError;
import com.example.portal.exam.ExamSessionStatus;
import com.example.portal.exam.dto.ExamSessionResponse;
import com.example.portal.exam.dto.ExamSessionSummaryResponse;
import com.example.portal.exam.service.ExamSessionService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;

/**
 * Controller para consulta de sessões de exame
 * NOTA: Sessões são criadas automaticamente pelo sistema quando o usuário agenda seu exame individual.
 * Admin não cria/edita sessões manualmente - cada candidato tem sua própria sessão.
 */
@RestController
@RequestMapping("/api/exam-sessions")
@RequiredArgsConstructor
@Tag(name = "Sessões de Exame", description = "API para consulta de sessões de exame (criadas automaticamente)")
public class ExamSessionController {

    private final ExamSessionService examSessionService;
    
    // REMOVIDO: POST /api/exam-sessions (createSession)
    // MOTIVO: Sessões agora são criadas automaticamente via POST /api/exam-assignments/schedule
    // Cada candidato tem sua própria sessão individual (maxCapacity=1)
    
    // REMOVIDO: PUT /api/exam-sessions/{id} (updateSession)
    // MOTIVO: Sessões são gerenciadas automaticamente pelo sistema
    
    /**
     * Lista todas as sessões com filtros avançados (somente admins)
     */
    @Operation(summary = "Lista sessões com filtros", 
               description = "Obtém todas as sessões com filtros avançados para administradores")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Sessões listadas com sucesso"),
        @ApiResponse(responseCode = "401", description = "Não autorizado", 
                     content = @Content(schema = @Schema(implementation = ApiError.class))),
        @ApiResponse(responseCode = "403", description = "Proibido", 
                     content = @Content(schema = @Schema(implementation = ApiError.class)))
    })
    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<PageResponse<ExamSessionSummaryResponse>> getAllSessions(
            @Parameter(description = "Status da sessão") 
            @RequestParam(required = false) ExamSessionStatus status,
            @Parameter(description = "ID da certificação") 
            @RequestParam(required = false) String certificationId,
            @Parameter(description = "Termo de busca") 
            @RequestParam(required = false) String search,
            @Parameter(description = "Número da página (começa em 0)") 
            @RequestParam(defaultValue = "0") int page,
            @Parameter(description = "Tamanho da página") 
            @RequestParam(defaultValue = "20") int size,
            @Parameter(description = "Campo de ordenação")
            @RequestParam(defaultValue = "scheduledDate") String sortBy,
            @Parameter(description = "Direção da ordenação (asc/desc)")
            @RequestParam(defaultValue = "desc") String sortDirection) {
        PageResponse<ExamSessionSummaryResponse> response = 
            examSessionService.getAllSessions(status, certificationId, search, page, size, sortBy, sortDirection);
        return ResponseEntity.ok(response);
    }

    /**
     * Busca uma sessão por ID
     */
    @Operation(summary = "Busca sessão por ID", 
               description = "Obtém detalhes completos de uma sessão por ID")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Sessão encontrada"),
        @ApiResponse(responseCode = "401", description = "Não autorizado", 
                     content = @Content(schema = @Schema(implementation = ApiError.class))),
        @ApiResponse(responseCode = "404", description = "Sessão não encontrada", 
                     content = @Content(schema = @Schema(implementation = ApiError.class)))
    })
    @GetMapping("/{id}")
    public ResponseEntity<ExamSessionResponse> getSession(@PathVariable String id) {
        ExamSessionResponse response = examSessionService.getSessionById(id);
        return ResponseEntity.ok(response);
    }
    
    /**
     * Lista sessões por certificação
     */
    @Operation(summary = "Lista sessões por certificação", 
               description = "Obtém todas as sessões associadas a uma certificação")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Sessões listadas com sucesso"),
        @ApiResponse(responseCode = "401", description = "Não autorizado", 
                     content = @Content(schema = @Schema(implementation = ApiError.class))),
        @ApiResponse(responseCode = "404", description = "Certificação não encontrada", 
                     content = @Content(schema = @Schema(implementation = ApiError.class)))
    })
    @GetMapping("/certification/{certificationId}")
    public ResponseEntity<PageResponse<ExamSessionSummaryResponse>> getSessionsByCertification(
            @PathVariable String certificationId,
            @Parameter(description = "Número da página (começa em 0)") 
            @RequestParam(defaultValue = "0") int page,
            @Parameter(description = "Tamanho da página") 
            @RequestParam(defaultValue = "20") int size) {
        PageResponse<ExamSessionSummaryResponse> response = 
            examSessionService.getSessionsByCertification(certificationId, page, size);
        return ResponseEntity.ok(response);
    }
    
    /**
     * Lista sessões por status
     */
    @Operation(summary = "Lista sessões por status", 
               description = "Obtém todas as sessões com um determinado status")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Sessões listadas com sucesso"),
        @ApiResponse(responseCode = "401", description = "Não autorizado", 
                     content = @Content(schema = @Schema(implementation = ApiError.class)))
    })
    @GetMapping("/status/{status}")
    public ResponseEntity<PageResponse<ExamSessionSummaryResponse>> getSessionsByStatus(
            @PathVariable ExamSessionStatus status,
            @Parameter(description = "Número da página (começa em 0)") 
            @RequestParam(defaultValue = "0") int page,
            @Parameter(description = "Tamanho da página") 
            @RequestParam(defaultValue = "20") int size) {
        PageResponse<ExamSessionSummaryResponse> response = 
            examSessionService.getSessionsByStatus(status, page, size);
        return ResponseEntity.ok(response);
    }
    
    // REMOVIDO: GET /api/exam-sessions/on-demand
    // MOTIVO: Não existem mais sessões on-demand públicas. Cada candidato tem sua sessão individual.
    
    // REMOVIDO: GET /api/exam-sessions/on-demand/certification/{certificationId}
    // MOTIVO: Não existem mais sessões on-demand públicas.
    
    /**
     * Lista sessões futuras (útil para visualização admin)
     */
    @Operation(summary = "Lista sessões futuras", 
               description = "Obtém todas as sessões agendadas para o futuro")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Sessões listadas com sucesso"),
        @ApiResponse(responseCode = "401", description = "Não autorizado", 
                     content = @Content(schema = @Schema(implementation = ApiError.class)))
    })
    @GetMapping("/future")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<ExamSessionSummaryResponse>> getFutureSessions() {
        List<ExamSessionSummaryResponse> response = examSessionService.getFutureSessions();
        return ResponseEntity.ok(response);
    }
    
    /**
     * Cancela uma sessão (somente admins)
     * NOTA: Usado apenas em casos excepcionais. Normalmente o cancelamento acontece quando
     * o usuário cancela sua candidatura.
     */
    @Operation(summary = "Cancela uma sessão", 
               description = "Cancela uma sessão de exame (requer permissões de administrador)")
    @ApiResponses({
        @ApiResponse(responseCode = "204", description = "Sessão cancelada com sucesso"),
        @ApiResponse(responseCode = "400", description = "Dados inválidos", 
                     content = @Content(schema = @Schema(implementation = ApiError.class))),
        @ApiResponse(responseCode = "401", description = "Não autorizado", 
                     content = @Content(schema = @Schema(implementation = ApiError.class))),
        @ApiResponse(responseCode = "403", description = "Proibido", 
                     content = @Content(schema = @Schema(implementation = ApiError.class))),
        @ApiResponse(responseCode = "404", description = "Sessão não encontrada", 
                     content = @Content(schema = @Schema(implementation = ApiError.class)))
    })
    @PostMapping("/{id}/cancel")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> cancelSession(
            @PathVariable String id,
            @Parameter(description = "Motivo do cancelamento") 
            @RequestParam String reason) {
        examSessionService.cancelSession(id, reason);
        return ResponseEntity.noContent().build();
    }
    
    // REMOVIDO: POST /api/exam-sessions/{id}/close
    // MOTIVO: Sessões são fechadas automaticamente após tentativa do usuário
    
    // REMOVIDO: POST /api/exam-sessions/bulk-cancel
    // MOTIVO: Não há necessidade de cancelamento em lote (sessões são individuais)
    
    // REMOVIDO: POST /api/exam-sessions/{id}/duplicate
    // MOTIVO: Não há necessidade de duplicar sessões (criadas automaticamente)
    
    // REMOVIDO: POST /api/exam-sessions/assign-users
    // MOTIVO: Não há atribuição manual. Usuário agenda sua própria sessão via /schedule
    
    /**
     * Obtém overview das sessões (somente admins)
     */
    @Operation(summary = "Obtém overview das sessões", 
               description = "Obtém visão geral das sessões para dashboard (requer permissões de administrador)")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Overview obtido com sucesso"),
        @ApiResponse(responseCode = "401", description = "Não autorizado", 
                     content = @Content(schema = @Schema(implementation = ApiError.class))),
        @ApiResponse(responseCode = "403", description = "Proibido", 
                     content = @Content(schema = @Schema(implementation = ApiError.class)))
    })
    @GetMapping("/overview")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Map<String, Object>> getSessionsOverview() {
        Map<String, Object> overview = examSessionService.getSessionsOverview();
        return ResponseEntity.ok(overview);
    }

    /**
     * Obtém estatísticas de exames por status (somente admins)
     */
    @Operation(summary = "Obtém estatísticas por status", 
               description = "Obtém estatísticas de exames por status (requer permissões de administrador)")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Estatísticas obtidas com sucesso"),
        @ApiResponse(responseCode = "401", description = "Não autorizado", 
                     content = @Content(schema = @Schema(implementation = ApiError.class))),
        @ApiResponse(responseCode = "403", description = "Proibido", 
                     content = @Content(schema = @Schema(implementation = ApiError.class)))
    })
    @GetMapping("/stats/by-status")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Map<String, Long>> getExamStatsByStatus() {
        Map<String, Long> stats = examSessionService.getExamStatsByStatus();
        return ResponseEntity.ok(stats);
    }

    /**
     * Obtém estatísticas de exames entre datas (somente admins)
     */
    @Operation(summary = "Obtém estatísticas por data", 
               description = "Obtém estatísticas de exames entre datas (requer permissões de administrador)")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Estatísticas obtidas com sucesso"),
        @ApiResponse(responseCode = "401", description = "Não autorizado", 
                     content = @Content(schema = @Schema(implementation = ApiError.class))),
        @ApiResponse(responseCode = "403", description = "Proibido", 
                     content = @Content(schema = @Schema(implementation = ApiError.class)))
    })
    @GetMapping("/stats/by-date")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Map<LocalDate, Long>> getExamStatsByDateBetween(
            @Parameter(description = "Data inicial (formato YYYY-MM-DD)") 
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @Parameter(description = "Data final (formato YYYY-MM-DD)") 
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {
        Map<LocalDate, Long> stats = examSessionService.getExamStatsByDateBetween(startDate, endDate);
        return ResponseEntity.ok(stats);
    }
    
    /**
     * Obtém estatísticas de exames por certificação (somente admins)
     */
    @Operation(summary = "Obtém estatísticas por certificação", 
               description = "Obtém estatísticas de exames por certificação (requer permissões de administrador)")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Estatísticas obtidas com sucesso"),
        @ApiResponse(responseCode = "401", description = "Não autorizado", 
                     content = @Content(schema = @Schema(implementation = ApiError.class))),
        @ApiResponse(responseCode = "403", description = "Proibido", 
                     content = @Content(schema = @Schema(implementation = ApiError.class)))
    })
    @GetMapping("/stats/by-certification")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Map<String, Long>> getExamStatsByCertification() {
        Map<String, Long> stats = examSessionService.getExamStatsByCertification();
        return ResponseEntity.ok(stats);
    }
}