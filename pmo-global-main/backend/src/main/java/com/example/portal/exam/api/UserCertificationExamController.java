package com.example.portal.exam.api;

import com.example.portal.certificate.dto.CertificateSummaryResponse;
import com.example.portal.certificate.service.CertificateService;
import com.example.portal.exam.dto.AttemptSearchResponse;
import com.example.portal.exam.dto.UserCertificationProgressResponse;
import com.example.portal.exam.dto.UserScheduledExamResponse;
import com.example.portal.exam.service.AttemptService;
import com.example.portal.exam.service.ExamAssignmentService;
import com.example.portal.security.CurrentUser;
import com.example.portal.security.UserPrincipal;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * Controller para endpoints do usuário sobre certificações e exames
 */
@RestController
@RequestMapping("/api/user")
@RequiredArgsConstructor
@Tag(name = "User Certifications & Exams", description = "Endpoints para o usuário gerenciar certificações e exames")
@PreAuthorize("hasRole('USER')")
public class UserCertificationExamController {

    private final ExamAssignmentService assignmentService;
    private final CertificateService certificateService;
    private final AttemptService attemptService;

    /**
     * Obtém certificações em progresso do usuário
     */
    @Operation(summary = "Certificações em progresso", 
               description = "Retorna candidaturas ativas do usuário (aguardando aprovação, pagamento, etc)")
    @GetMapping("/certifications/in-progress")
    public ResponseEntity<List<UserCertificationProgressResponse>> getCertificationsInProgress(
            @CurrentUser UserPrincipal currentUser) {
        
        List<UserCertificationProgressResponse> progress = 
            assignmentService.getUserCertificationsInProgress(currentUser.getId());
        
        return ResponseEntity.ok(progress);
    }

    /**
     * Obtém certificados obtidos pelo usuário
     */
    @Operation(summary = "Certificados obtidos", 
               description = "Retorna certificados emitidos para o usuário")
    @GetMapping("/certificates")
    public ResponseEntity<Page<CertificateSummaryResponse>> getUserCertificates(
            @CurrentUser UserPrincipal currentUser,
            @RequestParam(value = "page", defaultValue = "0") int page,
            @RequestParam(value = "size", defaultValue = "20") int size) {
        
        PageRequest pageRequest = PageRequest.of(page, size, Sort.by("issueDate").descending());
        Page<CertificateSummaryResponse> certificates = 
            certificateService.getUserCertificates(currentUser.getId(), pageRequest, null);
        
        return ResponseEntity.ok(certificates);
    }

    /**
     * Obtém histórico de tentativas de exame do usuário
     */
    @Operation(summary = "Histórico de tentativas", 
               description = "Retorna todas as tentativas de exame do usuário")
    @GetMapping("/exam-attempts")
    public ResponseEntity<AttemptSearchResponse> getExamAttempts(
            @CurrentUser UserPrincipal currentUser,
            @RequestParam(value = "page", defaultValue = "0") int page,
            @RequestParam(value = "size", defaultValue = "20") int size) {
        
        AttemptSearchResponse attempts = 
            attemptService.getUserAttempts(currentUser.getId(), page, size);
        
        return ResponseEntity.ok(attempts);
    }

    /**
     * Obtém exames agendados do usuário
     */
    @Operation(summary = "Exames agendados", 
               description = "Retorna exames agendados para o usuário")
    @GetMapping("/exams/scheduled")
    public ResponseEntity<List<UserScheduledExamResponse>> getScheduledExams(
            @CurrentUser UserPrincipal currentUser) {
        
        List<UserScheduledExamResponse> exams = 
            assignmentService.getUserScheduledExams(currentUser.getId());
        
        return ResponseEntity.ok(exams);
    }

    /**
     * Obtém candidaturas prontas para agendamento
     */
    @Operation(summary = "Candidaturas prontas para agendamento", 
               description = "Retorna candidaturas com pagamento confirmado prontas para agendar exame")
    @GetMapping("/exams/ready-to-schedule")
    public ResponseEntity<List<UserCertificationProgressResponse>> getApplicationsReadyToSchedule(
            @CurrentUser UserPrincipal currentUser) {
        
        List<UserCertificationProgressResponse> applications = 
            assignmentService.getUserApplicationsReadyToSchedule(currentUser.getId());
        
        return ResponseEntity.ok(applications);
    }
}
