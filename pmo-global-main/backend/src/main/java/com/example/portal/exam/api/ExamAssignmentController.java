package com.example.portal.exam.api;

import java.math.BigDecimal;
import com.example.portal.security.UserPrincipal;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

import org.springframework.format.annotation.DateTimeFormat;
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
import com.example.portal.exam.ExamAssignmentStatus;
import com.example.portal.exam.PaymentStatus;
import com.example.portal.exam.dto.ExamApplicationRequest;
import com.example.portal.exam.dto.ExamApplicationResponse;
import com.example.portal.exam.dto.ExamApplicationSearchRequest;
import com.example.portal.exam.dto.ExamApplicationSearchResponse;
import com.example.portal.exam.dto.ExamApplicationSummaryResponse;
import com.example.portal.exam.dto.ScheduleExamRequest;
import com.example.portal.exam.dto.ScheduleExamResponse;
import com.example.portal.exam.service.ExamAssignmentService;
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
 * Controller para gerenciamento de atribuições de exame
 */
@RestController
@RequestMapping("/api/exam-applications")
@RequiredArgsConstructor
@Tag(name = "Atribuições de Exame", description = "API para gerenciamento de atribuições e solicitações de exame")
public class ExamAssignmentController {

    private final ExamAssignmentService examAssignmentService;
    
    /**
     * Solicita um exame (por usuário)
     */
    @Operation(summary = "Solicita um exame", 
               description = "Registra uma solicitação de exame para o usuário atual")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Solicitação registrada com sucesso"),
        @ApiResponse(responseCode = "400", description = "Dados inválidos", 
                     content = @Content(schema = @Schema(implementation = ApiError.class))),
        @ApiResponse(responseCode = "401", description = "Não autorizado", 
                     content = @Content(schema = @Schema(implementation = ApiError.class))),
        @ApiResponse(responseCode = "404", description = "Certificação não encontrada", 
                     content = @Content(schema = @Schema(implementation = ApiError.class)))
    })
    @PostMapping("/apply")
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<ExamApplicationResponse> applyForExam(
            @Valid @RequestBody ExamApplicationRequest request,
            @CurrentUser UserPrincipal currentUser) {
        
        ExamApplicationResponse response = examAssignmentService.applyForExam(request, currentUser.getId());
        return ResponseEntity.ok(response);
    }
    
    /**
     * Cancela uma solicitação de exame
     */
    @Operation(summary = "Cancela solicitação", 
               description = "Cancela uma solicitação de exame. Usuários podem cancelar suas próprias solicitações, " +
                             "administradores podem cancelar qualquer solicitação.")
    @ApiResponses({
        @ApiResponse(responseCode = "204", description = "Solicitação cancelada com sucesso"),
        @ApiResponse(responseCode = "400", description = "A solicitação não pode ser cancelada", 
                     content = @Content(schema = @Schema(implementation = ApiError.class))),
        @ApiResponse(responseCode = "401", description = "Não autorizado", 
                     content = @Content(schema = @Schema(implementation = ApiError.class))),
        @ApiResponse(responseCode = "404", description = "Solicitação não encontrada", 
                     content = @Content(schema = @Schema(implementation = ApiError.class)))
    })
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public ResponseEntity<Void> cancelApplication(
            @PathVariable String id,
            @RequestParam String reason) {
        
        examAssignmentService.cancelApplication(id, reason);
        return ResponseEntity.noContent().build();
    }
    
    /**
     * Atualiza o status de pagamento de uma solicitação (somente admin)
     */
    @Operation(summary = "Atualiza status de pagamento", 
               description = "Atualiza o status de pagamento de uma solicitação (requer permissões de administrador)")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Status de pagamento atualizado com sucesso"),
        @ApiResponse(responseCode = "400", description = "Dados inválidos", 
                     content = @Content(schema = @Schema(implementation = ApiError.class))),
        @ApiResponse(responseCode = "401", description = "Não autorizado", 
                     content = @Content(schema = @Schema(implementation = ApiError.class))),
        @ApiResponse(responseCode = "403", description = "Proibido", 
                     content = @Content(schema = @Schema(implementation = ApiError.class))),
        @ApiResponse(responseCode = "404", description = "Solicitação não encontrada", 
                     content = @Content(schema = @Schema(implementation = ApiError.class)))
    })
    @PutMapping("/{id}/payment")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ExamApplicationResponse> updatePaymentStatus(
            @PathVariable String id,
            @RequestParam PaymentStatus paymentStatus,
            @RequestParam(required = false) String paymentReference,
            @RequestParam(required = false) BigDecimal amount) {
        
        ExamApplicationResponse response = examAssignmentService.updatePaymentStatus(
                id, paymentStatus, paymentReference, amount);
        
        return ResponseEntity.ok(response);
    }
    
    /**
     * Obtém detalhes de uma solicitação de exame
     */
    @Operation(summary = "Obtém solicitação", 
               description = "Obtém detalhes de uma solicitação de exame. Usuários podem ver suas próprias solicitações, " +
                             "administradores podem ver qualquer solicitação.")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Solicitação encontrada com sucesso"),
        @ApiResponse(responseCode = "401", description = "Não autorizado", 
                     content = @Content(schema = @Schema(implementation = ApiError.class))),
        @ApiResponse(responseCode = "404", description = "Solicitação não encontrada", 
                     content = @Content(schema = @Schema(implementation = ApiError.class)))
    })
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public ResponseEntity<ExamApplicationResponse> getApplicationById(
            @PathVariable String id) {
        
        // Nota: Em uma implementação completa, verificaríamos se o usuário 
        // tem permissão para acessar esta solicitação
        
        ExamApplicationResponse response = examAssignmentService.getApplicationById(id);
        return ResponseEntity.ok(response);
    }
    
    /**
     * Pesquisa solicitações com filtros e paginação (somente admin)
     */
    @Operation(summary = "Pesquisa solicitações", 
               description = "Pesquisa solicitações com filtros e paginação (requer permissões de administrador)")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Solicitações encontradas com sucesso"),
        @ApiResponse(responseCode = "401", description = "Não autorizado", 
                     content = @Content(schema = @Schema(implementation = ApiError.class))),
        @ApiResponse(responseCode = "403", description = "Proibido", 
                     content = @Content(schema = @Schema(implementation = ApiError.class)))
    })
    @PostMapping("/search")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ExamApplicationSearchResponse> searchApplications(
            @Valid @RequestBody ExamApplicationSearchRequest request) {
        
        ExamApplicationSearchResponse response = examAssignmentService.searchApplications(request);
        return ResponseEntity.ok(response);
    }
    
    /**
     * Lista todas as solicitações do usuário atual
     */
    @Operation(summary = "Lista solicitações do usuário", 
               description = "Lista todas as solicitações do usuário atual")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Solicitações encontradas com sucesso"),
        @ApiResponse(responseCode = "401", description = "Não autorizado", 
                     content = @Content(schema = @Schema(implementation = ApiError.class)))
    })
    @GetMapping("/my")
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<List<ExamApplicationSummaryResponse>> getCurrentUserApplications(
            @CurrentUser UserPrincipal currentUser) {
        
        List<ExamApplicationSummaryResponse> response = examAssignmentService.getCurrentUserApplications(currentUser.getId());
        return ResponseEntity.ok(response);
    }
    
    /**
     * Lista solicitações paginadas do usuário (para administradores)
     */
    @Operation(summary = "Lista solicitações por usuário", 
               description = "Lista solicitações paginadas de um usuário específico (requer permissões de administrador)")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Solicitações encontradas com sucesso"),
        @ApiResponse(responseCode = "401", description = "Não autorizado", 
                     content = @Content(schema = @Schema(implementation = ApiError.class))),
        @ApiResponse(responseCode = "403", description = "Proibido", 
                     content = @Content(schema = @Schema(implementation = ApiError.class))),
        @ApiResponse(responseCode = "404", description = "Usuário não encontrado", 
                     content = @Content(schema = @Schema(implementation = ApiError.class)))
    })
    @GetMapping("/user/{userId}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ExamApplicationSearchResponse> getUserApplications(
            @PathVariable String userId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        
        ExamApplicationSearchResponse response = examAssignmentService.getUserApplications(userId, page, size);
        return ResponseEntity.ok(response);
    }
    
    /**
     * Lista solicitações por status
     */
    @Operation(summary = "Lista solicitações por status", 
               description = "Lista solicitações paginadas por status (requer permissões de administrador)")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Solicitações encontradas com sucesso"),
        @ApiResponse(responseCode = "401", description = "Não autorizado", 
                     content = @Content(schema = @Schema(implementation = ApiError.class))),
        @ApiResponse(responseCode = "403", description = "Proibido", 
                     content = @Content(schema = @Schema(implementation = ApiError.class)))
    })
    @GetMapping("/status/{status}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ExamApplicationSearchResponse> getApplicationsByStatus(
            @PathVariable ExamAssignmentStatus status,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        
        ExamApplicationSearchResponse response = examAssignmentService.getApplicationsByStatus(status, page, size);
        return ResponseEntity.ok(response);
    }
    
    /**
     * Lista solicitações por status de pagamento
     */
    @Operation(summary = "Lista solicitações por status de pagamento", 
               description = "Lista solicitações paginadas por status de pagamento (requer permissões de administrador)")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Solicitações encontradas com sucesso"),
        @ApiResponse(responseCode = "401", description = "Não autorizado", 
                     content = @Content(schema = @Schema(implementation = ApiError.class))),
        @ApiResponse(responseCode = "403", description = "Proibido", 
                     content = @Content(schema = @Schema(implementation = ApiError.class)))
    })
    @GetMapping("/payment-status/{paymentStatus}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ExamApplicationSearchResponse> getApplicationsByPaymentStatus(
            @PathVariable PaymentStatus paymentStatus,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        
        ExamApplicationSearchResponse response = examAssignmentService.getApplicationsByPaymentStatus(paymentStatus, page, size);
        return ResponseEntity.ok(response);
    }
    
    /**
     * Lista solicitações por sessão de exame
     */
    @Operation(summary = "Lista solicitações por sessão", 
               description = "Lista solicitações paginadas por sessão de exame (requer permissões de administrador)")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Solicitações encontradas com sucesso"),
        @ApiResponse(responseCode = "401", description = "Não autorizado", 
                     content = @Content(schema = @Schema(implementation = ApiError.class))),
        @ApiResponse(responseCode = "403", description = "Proibido", 
                     content = @Content(schema = @Schema(implementation = ApiError.class))),
        @ApiResponse(responseCode = "404", description = "Sessão não encontrada", 
                     content = @Content(schema = @Schema(implementation = ApiError.class)))
    })
    @GetMapping("/session/{sessionId}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ExamApplicationSearchResponse> getApplicationsBySession(
            @PathVariable String sessionId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        
        ExamApplicationSearchResponse response = examAssignmentService.getApplicationsBySession(sessionId, page, size);
        return ResponseEntity.ok(response);
    }
    
    /**
     * Verifica se o usuário pode realizar um exame
     */
    @Operation(summary = "Verifica permissão para exame", 
               description = "Verifica se o usuário tem permissão para realizar um exame")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Verificação realizada com sucesso"),
        @ApiResponse(responseCode = "401", description = "Não autorizado", 
                     content = @Content(schema = @Schema(implementation = ApiError.class))),
        @ApiResponse(responseCode = "404", description = "Certificação não encontrada", 
                     content = @Content(schema = @Schema(implementation = ApiError.class)))
    })
    @GetMapping("/can-take-exam/{certificationId}")
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<Boolean> canUserTakeExam(
            @PathVariable String certificationId,
            @CurrentUser UserPrincipal currentUser) {
        
        boolean canTake = examAssignmentService.canUserTakeExam(currentUser.getId(), certificationId);
        return ResponseEntity.ok(canTake);
    }
    
    /**
     * Processa as solicitações prestes a expirar (somente admin)
     */
    /**
     * Processa as solicitações expiradas (somente admin)
     */
    @Operation(summary = "Processa solicitações expiradas", 
               description = "Processa as solicitações que já expiraram (requer permissões de administrador)")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Processamento realizado com sucesso"),
        @ApiResponse(responseCode = "401", description = "Não autorizado", 
                     content = @Content(schema = @Schema(implementation = ApiError.class))),
        @ApiResponse(responseCode = "403", description = "Proibido", 
                     content = @Content(schema = @Schema(implementation = ApiError.class)))
    })
    @PostMapping("/process-expired")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Integer> processExpiredApplications() {
        int count = examAssignmentService.processExpiredApplications();
        return ResponseEntity.ok(count);
    }
    
    /**
     * Aprova uma solicitação de exame (somente admin)
     */
    @Operation(summary = "Aprova solicitação", 
               description = "Aprova uma solicitação de exame (requer permissões de administrador)")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Solicitação aprovada com sucesso"),
        @ApiResponse(responseCode = "400", description = "Dados inválidos", 
                     content = @Content(schema = @Schema(implementation = ApiError.class))),
        @ApiResponse(responseCode = "401", description = "Não autorizado", 
                     content = @Content(schema = @Schema(implementation = ApiError.class))),
        @ApiResponse(responseCode = "403", description = "Proibido", 
                     content = @Content(schema = @Schema(implementation = ApiError.class))),
        @ApiResponse(responseCode = "404", description = "Solicitação não encontrada", 
                     content = @Content(schema = @Schema(implementation = ApiError.class)))
    })
    @PostMapping("/{id}/approve")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ExamApplicationResponse> approveApplication(
            @PathVariable String id,
            @RequestParam(required = false) String comments,
            @CurrentUser UserPrincipal currentUser) {
        
        ExamApplicationResponse response = examAssignmentService.approveApplication(id, comments, currentUser.getId());
        return ResponseEntity.ok(response);
    }
    
    /**
     * Rejeita uma solicitação de exame (somente admin)
     */
    @Operation(summary = "Rejeita solicitação", 
               description = "Rejeita uma solicitação de exame (requer permissões de administrador)")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Solicitação rejeitada com sucesso"),
        @ApiResponse(responseCode = "400", description = "Dados inválidos", 
                     content = @Content(schema = @Schema(implementation = ApiError.class))),
        @ApiResponse(responseCode = "401", description = "Não autorizado", 
                     content = @Content(schema = @Schema(implementation = ApiError.class))),
        @ApiResponse(responseCode = "403", description = "Proibido", 
                     content = @Content(schema = @Schema(implementation = ApiError.class))),
        @ApiResponse(responseCode = "404", description = "Solicitação não encontrada", 
                     content = @Content(schema = @Schema(implementation = ApiError.class)))
    })
    @PostMapping("/{id}/reject")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ExamApplicationResponse> rejectApplication(
            @PathVariable String id,
            @RequestParam String reason,
            @CurrentUser UserPrincipal currentUser) {
        
        ExamApplicationResponse response = examAssignmentService.rejectApplication(id, reason, currentUser.getId());
        return ResponseEntity.ok(response);
    }
    
    /**
     * Concede acesso final ao usuário após confirmação de pagamento
     */
    @Operation(summary = "Conceder acesso à certificação", 
               description = "Confirma pagamento e concede acesso final à certificação (requer permissões de administrador)")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Acesso concedido com sucesso"),
        @ApiResponse(responseCode = "400", description = "Estado inválido para concessão de acesso", 
                     content = @Content(schema = @Schema(implementation = ApiError.class))),
        @ApiResponse(responseCode = "401", description = "Não autorizado", 
                     content = @Content(schema = @Schema(implementation = ApiError.class))),
        @ApiResponse(responseCode = "403", description = "Proibido", 
                     content = @Content(schema = @Schema(implementation = ApiError.class))),
        @ApiResponse(responseCode = "404", description = "Solicitação não encontrada", 
                     content = @Content(schema = @Schema(implementation = ApiError.class)))
    })
    @PostMapping("/{id}/grant-access")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ExamApplicationResponse> grantAccess(
            @PathVariable String id,
            @RequestParam(required = false) String comments,
            @CurrentUser UserPrincipal currentUser) {
        
        ExamApplicationResponse response = examAssignmentService.grantAccess(id, currentUser.getId(), comments);
        return ResponseEntity.ok(response);
    }
    
    /**
     * Obtém estatísticas de receita por data
     */
    @Operation(summary = "Estatísticas de receita por data", 
               description = "Obtém estatísticas de receita entre datas (requer permissões de administrador)")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Estatísticas obtidas com sucesso"),
        @ApiResponse(responseCode = "401", description = "Não autorizado", 
                     content = @Content(schema = @Schema(implementation = ApiError.class))),
        @ApiResponse(responseCode = "403", description = "Proibido", 
                     content = @Content(schema = @Schema(implementation = ApiError.class)))
    })
    @GetMapping("/stats/revenue")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Map<LocalDate, BigDecimal>> getRevenueStatsByDate(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {
        
        Map<LocalDate, BigDecimal> stats = examAssignmentService.getRevenueStatsByDateBetween(startDate, endDate);
        return ResponseEntity.ok(stats);
    }
    
    /**
     * Obtém estatísticas de receita por mês
     */
    @Operation(summary = "Estatísticas de receita por mês", 
               description = "Obtém estatísticas de receita por mês em um ano específico (requer permissões de administrador)")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Estatísticas obtidas com sucesso"),
        @ApiResponse(responseCode = "401", description = "Não autorizado", 
                     content = @Content(schema = @Schema(implementation = ApiError.class))),
        @ApiResponse(responseCode = "403", description = "Proibido", 
                     content = @Content(schema = @Schema(implementation = ApiError.class)))
    })
    @GetMapping("/stats/revenue/monthly")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Map<String, BigDecimal>> getRevenueStatsByMonth(
            @RequestParam(defaultValue = "#{T(java.time.LocalDate).now().getYear()}") int year) {
        
        Map<String, BigDecimal> stats = examAssignmentService.getRevenueStatsByMonth(year);
        return ResponseEntity.ok(stats);
    }
    
    /**
     * Obtém estatísticas de receita por certificação
     */
    @Operation(summary = "Estatísticas de receita por certificação", 
               description = "Obtém estatísticas de receita por certificação (requer permissões de administrador)")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Estatísticas obtidas com sucesso"),
        @ApiResponse(responseCode = "401", description = "Não autorizado", 
                     content = @Content(schema = @Schema(implementation = ApiError.class))),
        @ApiResponse(responseCode = "403", description = "Proibido", 
                     content = @Content(schema = @Schema(implementation = ApiError.class)))
    })
    @GetMapping("/stats/revenue/certification")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Map<String, BigDecimal>> getRevenueStatsByCertification() {
        Map<String, BigDecimal> stats = examAssignmentService.getRevenueStatsByCertification();
        return ResponseEntity.ok(stats);
    }
    
    /**
     * Obtém resumo financeiro atual
     */
    @Operation(summary = "Resumo financeiro", 
               description = "Obtém resumo financeiro atual (requer permissões de administrador)")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Resumo obtido com sucesso"),
        @ApiResponse(responseCode = "401", description = "Não autorizado", 
                     content = @Content(schema = @Schema(implementation = ApiError.class))),
        @ApiResponse(responseCode = "403", description = "Proibido", 
                     content = @Content(schema = @Schema(implementation = ApiError.class)))
    })
    @GetMapping("/stats/financial-summary")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Map<String, Object>> getFinancialSummary() {
        Map<String, Object> summary = examAssignmentService.getFinancialSummary();
        return ResponseEntity.ok(summary);
    }
    
    /**
     * Agenda um exame para uma solicitação aprovada e com pagamento confirmado
     */
    @Operation(summary = "Agenda um exame", 
               description = "Agenda um exame para o usuário atual, criando uma sessão de exame individual. " +
                             "Requer que a solicitação esteja no status PAYMENT_CONFIRMED.")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Exame agendado com sucesso",
                     content = @Content(schema = @Schema(implementation = ScheduleExamResponse.class))),
        @ApiResponse(responseCode = "400", description = "Dados inválidos ou solicitação não está em status válido para agendamento", 
                     content = @Content(schema = @Schema(implementation = ApiError.class))),
        @ApiResponse(responseCode = "401", description = "Não autorizado", 
                     content = @Content(schema = @Schema(implementation = ApiError.class))),
        @ApiResponse(responseCode = "404", description = "Solicitação de exame não encontrada", 
                     content = @Content(schema = @Schema(implementation = ApiError.class)))
    })
    @PostMapping("/schedule")
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<ScheduleExamResponse> scheduleExam(
            @Valid @RequestBody ScheduleExamRequest request,
            @CurrentUser UserPrincipal currentUser) {
        
        ScheduleExamResponse response = examAssignmentService.scheduleExam(request, currentUser.getId());
        return ResponseEntity.ok(response);
    }
    
    /**
     * Permite que o candidato cancele sua própria sessão agendada
     */
    @Operation(summary = "Cancelar sessão agendada", 
               description = "Permite que o candidato cancele sua própria sessão de exame agendada (apenas se estiver no status SCHEDULED)")
    @ApiResponses({
        @ApiResponse(responseCode = "204", description = "Sessão cancelada com sucesso"),
        @ApiResponse(responseCode = "400", description = "Sessão não pode ser cancelada (já iniciada ou concluída)", 
                     content = @Content(schema = @Schema(implementation = ApiError.class))),
        @ApiResponse(responseCode = "401", description = "Não autorizado", 
                     content = @Content(schema = @Schema(implementation = ApiError.class))),
        @ApiResponse(responseCode = "403", description = "Proibido - sessão não pertence ao usuário", 
                     content = @Content(schema = @Schema(implementation = ApiError.class))),
        @ApiResponse(responseCode = "404", description = "Candidatura ou sessão não encontrada", 
                     content = @Content(schema = @Schema(implementation = ApiError.class)))
    })
    @PostMapping("/{applicationId}/cancel-session")
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<Void> cancelScheduledSession(
            @PathVariable String applicationId,
            @RequestParam(required = false) String reason,
            @CurrentUser UserPrincipal currentUser) {
        
        examAssignmentService.cancelScheduledSession(applicationId, reason, currentUser.getId());
        return ResponseEntity.noContent().build();
    }
}