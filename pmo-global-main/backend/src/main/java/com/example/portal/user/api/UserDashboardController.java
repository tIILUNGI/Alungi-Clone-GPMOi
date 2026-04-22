package com.example.portal.user.api;

import com.example.portal.common.error.ApiError;
import com.example.portal.user.dto.*;
import com.example.portal.user.service.UserDashboardService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import com.example.portal.security.CurrentUser;
import com.example.portal.security.UserPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * Controller para dashboard do usuário candidato
 * 
 * Fornece endpoints otimizados para carregar dados do dashboard de forma independente,
 * permitindo carregamento assíncrono e melhor experiência do usuário.
 */
@RestController
@RequestMapping("/api/dashboard")
@RequiredArgsConstructor
@Tag(name = "User Dashboard", description = "Dashboard otimizado para usuários candidatos às certificações")
@PreAuthorize("hasRole('USER')")
public class UserDashboardController {

    private final UserDashboardService dashboardService;

    /**
     * Obtém visão geral rápida do dashboard
     * 
     * Este endpoint é otimizado para carregamento inicial e contém apenas
     * as informações essenciais para o cabeçalho do dashboard.
     */
    @Operation(
        summary = "Visão geral do dashboard",
        description = "Obtém dados básicos e contadores principais do usuário. " +
                     "Endpoint otimizado para carregamento rápido do cabeçalho do dashboard."
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "200", 
            description = "Dados obtidos com sucesso",
            content = @Content(
                schema = @Schema(implementation = DashboardOverviewResponse.class),
                examples = @ExampleObject(
                    name = "Resposta de sucesso",
                    value = """
                    {
                      "displayName": "João Silva",
                      "avatarUrl": "https://example.com/avatar.jpg",
                      "unreadNotifications": 3,
                      "activeCertifications": 2,
                      "earnedCertificates": 1,
                      "nextEvent": {
                        "type": "EXAM_SESSION",
                        "title": "PMP Certification Exam",
                        "dateTime": "2025-10-15T09:00:00",
                        "daysRemaining": 15
                      }
                    }
                    """
                )
            )
        ),
        @ApiResponse(responseCode = "401", description = "Usuário não autenticado",
                content = @Content(schema = @Schema(implementation = ApiError.class))),
        @ApiResponse(responseCode = "500", description = "Erro interno do servidor",
                content = @Content(schema = @Schema(implementation = ApiError.class)))
    })
    @GetMapping("/overview")
    public ResponseEntity<DashboardOverviewResponse> getDashboardOverview(@CurrentUser UserPrincipal currentUser) {
        String userId = currentUser.getId();
        DashboardOverviewResponse overview = dashboardService.getDashboardOverview(userId);
        return ResponseEntity.ok(overview);
    }

    /**
     * Obtém estatísticas detalhadas do usuário
     * 
     * Este endpoint fornece métricas de performance e progresso do usuário.
     */
    @Operation(
        summary = "Estatísticas do usuário",
        description = "Obtém estatísticas detalhadas de performance do usuário incluindo tentativas e " +
                 "taxa de aprovação. Dados calculados em tempo real."
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "200", 
            description = "Estatísticas obtidas com sucesso",
            content = @Content(
                schema = @Schema(implementation = DashboardStatsResponse.class),
                examples = @ExampleObject(
                    name = "Resposta de sucesso",
                    value = """
                                        {
                                            "totalAttempts": 15,
                                            "passRate": 73.33,
                                            "totalStudyHours": 120.5,
                                            "certificatesThisYear": 2
                                        }
                    """
                )
            )
        ),
        @ApiResponse(responseCode = "401", description = "Usuário não autenticado"),
        @ApiResponse(responseCode = "500", description = "Erro interno do servidor")
    })
    @GetMapping("/stats")
    public ResponseEntity<DashboardStatsResponse> getUserStats(@CurrentUser UserPrincipal currentUser) {
        String userId = currentUser.getId();
        DashboardStatsResponse stats = dashboardService.getUserStats(userId);
        return ResponseEntity.ok(stats);
    }

    /**
     * Obtém progresso em certificações ativas
     * 
     * Lista certificações em que o usuário está atualmente trabalhando.
     */
    @Operation(
        summary = "Progresso em certificações",
        description = "Lista certificações ativas do usuário com progresso em tentativas realizadas " +
                 "e melhor pontuação. Limitado para otimizar performance."
    )
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Progresso obtido com sucesso"),
        @ApiResponse(responseCode = "401", description = "Usuário não autenticado"),
        @ApiResponse(responseCode = "500", description = "Erro interno do servidor")
    })
    @GetMapping("/certifications-progress")
    public ResponseEntity<DashboardCertificationProgressResponse> getCertificationsProgress(
            @CurrentUser UserPrincipal currentUser,
            @Parameter(description = "Máximo de certificações a retornar (padrão: 5)", example = "5")
            @RequestParam(defaultValue = "5") int limit) {
        String userId = currentUser.getId();
        DashboardCertificationProgressResponse progress = 
            dashboardService.getCertificationsProgress(userId, Math.min(limit, 10)); // Máximo 10 para performance
        return ResponseEntity.ok(progress);
    }

    /**
     * Obtém atividades recentes do usuário
     * 
     * Lista atividades recentes como tentativas de exame e progresso em materiais.
     */
    @Operation(
        summary = "Atividades recentes",
        description = "Lista atividades recentes do usuário, como tentativas de exame. " +
                 "Inclui resumo semanal de atividades."
    )
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Atividades obtidas com sucesso"),
        @ApiResponse(responseCode = "401", description = "Usuário não autenticado"),
        @ApiResponse(responseCode = "500", description = "Erro interno do servidor")
    })
    @GetMapping("/recent-activities")
    public ResponseEntity<DashboardRecentActivityResponse> getRecentActivities(
            @CurrentUser UserPrincipal currentUser,
            @Parameter(description = "Máximo de atividades a retornar (padrão: 10)", example = "10")
            @RequestParam(defaultValue = "10") int limit) {
        String userId = currentUser.getId();
        DashboardRecentActivityResponse activities = 
            dashboardService.getRecentActivities(userId, Math.min(limit, 20)); // Máximo 20 para performance
        return ResponseEntity.ok(activities);
    }

    /**
     * Obtém próximos eventos e sessões
     * 
     * Lista próximas sessões de exame disponíveis para o usuário.
     */
    @Operation(
        summary = "Próximos eventos",
        description = "Lista próximas sessões de exame disponíveis. " +
                     "Dados atualizados em tempo real das sessões programadas."
    )
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Eventos obtidos com sucesso"),
        @ApiResponse(responseCode = "401", description = "Usuário não autenticado"),
        @ApiResponse(responseCode = "500", description = "Erro interno do servidor")
    })
    @GetMapping("/upcoming")
    public ResponseEntity<DashboardUpcomingResponse> getUpcomingEvents(
            @CurrentUser UserPrincipal currentUser,
            @Parameter(description = "Máximo de eventos a retornar (padrão: 5)", example = "5")
            @RequestParam(defaultValue = "5") int limit) {
        String userId = currentUser.getId();
        DashboardUpcomingResponse upcoming = 
            dashboardService.getUpcomingEvents(userId, Math.min(limit, 10)); // Máximo 10 para performance
        return ResponseEntity.ok(upcoming);
    }
}