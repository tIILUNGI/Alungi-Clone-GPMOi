package com.example.portal.exam.service;

import com.example.portal.exam.ExamAssignment;
import com.example.portal.exam.ExamAssignmentStatus;
import com.example.portal.exam.repository.ExamAssignmentRepository;
import com.example.portal.mail.MailService;
import com.example.portal.notification.NotificationService;
import com.example.portal.notification.NotificationType;
import com.example.portal.config.AppProperties;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.slf4j.MDC;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.List;

/**
 * Serviço responsável por tarefas agendadas relacionadas a candidaturas de exame
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class ExamApplicationSchedulerService {
    
    private final ExamAssignmentRepository assignmentRepository;
    private final MailService mailService;
    private final NotificationService notificationService;
    private final AppProperties appProperties;
    
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
    
    /**
     * Verifica candidaturas prestes a expirar - Executa todos os dias às 09:00
     */
    @Scheduled(cron = "0 0 9 * * *")
    @Transactional(readOnly = true)
    public void checkExpiringApplications() {
        log.info("Iniciando verificação de candidaturas prestes a expirar...");
        
        try {
            LocalDateTime now = LocalDateTime.now();
            
            // Verifica candidaturas que expiram em 7 dias
            checkAndNotifyExpiring(now, 7);
            
            // Verifica candidaturas que expiram em 3 dias (aviso mais urgente)
            checkAndNotifyExpiring(now, 3);
            
            // Verifica candidaturas que expiram em 1 dia (aviso final)
            checkAndNotifyExpiring(now, 1);
            
            log.info("Verificação de candidaturas prestes a expirar concluída.");
            
        } catch (Exception e) {
            log.error("Erro durante verificação de candidaturas prestes a expirar", e);
        }
    }
    
    /**
     * Processa candidaturas expiradas - Executa todos os dias às 10:00
     */
    @Scheduled(cron = "0 0 10 * * *")
    @Transactional
    public void processExpiredApplications() {
        log.info("Iniciando processamento de candidaturas expiradas...");
        
        try {
            LocalDateTime now = LocalDateTime.now();
            
            // Busca candidaturas que expiraram
            List<ExamAssignment> expiredAssignments = assignmentRepository.findExpired(
                ExamAssignmentStatus.APPROVED, 
                now
            );
            
            log.info("Encontradas {} candidaturas expiradas para processar", expiredAssignments.size());
            
            int processedCount = 0;
            for (ExamAssignment assignment : expiredAssignments) {
                try {
                    // Envia notificação de expiração
                    sendExpirationNotification(assignment);
                    
                    // Atualiza status para EXPIRED
                    assignment.setStatus(ExamAssignmentStatus.EXPIRED);
                    assignmentRepository.save(assignment);
                    
                    processedCount++;
                    log.debug("Candidatura ID {} marcada como expirada", assignment.getId());
                    
                } catch (Exception e) {
                    log.error("Erro ao processar candidatura expirada ID: {}", assignment.getId(), e);
                }
            }
            
            log.info("Processamento de candidaturas expiradas concluído. {} candidaturas processadas.", processedCount);
            
        } catch (Exception e) {
            log.error("Erro durante processamento de candidaturas expiradas", e);
        }
    }
    
    /**
     * Verifica e notifica candidaturas que expiram em um número específico de dias
     */
    @Transactional
    private void checkAndNotifyExpiring(LocalDateTime now, int daysUntilExpiration) {
        LocalDateTime startOfTargetDay = now.plusDays(daysUntilExpiration).truncatedTo(ChronoUnit.DAYS);
        LocalDateTime endOfTargetDay = startOfTargetDay.plusDays(1).minusNanos(1);
        
        List<ExamAssignment> expiringAssignments = assignmentRepository.findAboutToExpire(
            ExamAssignmentStatus.APPROVED,
            startOfTargetDay,
            endOfTargetDay
        );
        
        log.info("Encontradas {} candidaturas que expiram em {} dia(s)", 
                expiringAssignments.size(), daysUntilExpiration);
        
        int notificationsSent = 0;
        for (ExamAssignment assignment : expiringAssignments) {
            try {
                // Verifica se deve enviar notificação (evita spam)
                if (shouldSendNotification(assignment)) {
                    sendExpirationWarning(assignment, daysUntilExpiration);
                    
                    // Atualiza o timestamp da última notificação
                    assignment.setLastNotificationSent(now);
                    assignmentRepository.save(assignment);
                    
                    notificationsSent++;
                }
                
            } catch (Exception e) {
                log.error("Erro ao enviar notificação para assignment ID: {}", assignment.getId(), e);
            }
        }
        
        log.info("Enviadas {} notificações para candidaturas que expiram em {} dia(s)", 
                notificationsSent, daysUntilExpiration);
    }
    
    /**
     * Verifica se deve enviar notificação (evita spam)
     */
    private boolean shouldSendNotification(ExamAssignment assignment) {
        if (assignment.getLastNotificationSent() == null) {
            return true; // Primeira notificação
        }
        
        LocalDateTime lastNotification = assignment.getLastNotificationSent();
        LocalDateTime now = LocalDateTime.now();
        
        // Não envia se já foi enviada nas últimas 23 horas
        return ChronoUnit.HOURS.between(lastNotification, now) >= 23;
    }
    
    /**
     * Envia aviso de candidatura prestes a expirar
     */
    private void sendExpirationWarning(ExamAssignment assignment, int daysUntilExpiration) {
        String userEmail = assignment.getUser().getEmail();
        String userName = assignment.getUser().getName();
        String certificationTitle = assignment.getCertification().getTitle();
        String expirationDate = assignment.getExpireDate().format(DATE_FORMATTER);
        String dashboardUrl = appProperties.getFrontend().getUrl() + "/app/my-applications";
        
        // Notificação no sistema
        String notificationTitle = String.format("Application expiring in %d day(s)", daysUntilExpiration);
        String notificationContent = String.format(
            "Your application for %s expires on %s. Schedule your exam to maintain your application.",
            certificationTitle, expirationDate
        );
        
        notificationService.sendNotification(
            assignment.getUser().getId(),
            notificationTitle,
            notificationContent,
            NotificationType.APPLICATION_STATUS,
            dashboardUrl,
            "View Applications",
            "EXAM_ASSIGNMENT",
            assignment.getId()
        );
        
        // Email (se habilitado)
        if (appProperties.getMail() != null && appProperties.getMail().isEnabled()) {
            String emailSubject = String.format("Application Expiring Soon - %d Day(s) Remaining - Global PMO Institute", 
                                               daysUntilExpiration);
            String emailContent = buildExpirationWarningEmail(userName, certificationTitle, 
                                                             daysUntilExpiration, expirationDate, dashboardUrl);
            
            mailService.sendHtml(userEmail, emailSubject, emailContent);
        }
        
        log.info("Notificação de expiração enviada para {} (Assignment ID: {}, {} dias)", 
                userEmail, assignment.getId(), daysUntilExpiration);
    }
    
    /**
     * Envia notificação de candidatura expirada
     */
    private void sendExpirationNotification(ExamAssignment assignment) {
        String userEmail = assignment.getUser().getEmail();
        String userName = assignment.getUser().getName();
        String certificationTitle = assignment.getCertification().getTitle();
        String expirationDate = assignment.getExpireDate().format(DATE_FORMATTER);
        String dashboardUrl = appProperties.getFrontend().getUrl() + "/app/certifications";
        
        // Construir conteúdo do email
        String emailContent = buildExpirationNotificationEmail(userName, certificationTitle, 
                                                              expirationDate, dashboardUrl);
        
        // Enviar email
        try {
            mailService.sendHtml(userEmail, "Application Expired - Global PMO Institute", emailContent);
            log.info("Email de expiração enviado para: {}", userEmail);
        } catch (Exception e) {
            log.error("Erro ao enviar email de expiração para {}: {}", userEmail, e.getMessage());
        }
        
        // Enviar notificação in-app
        String notificationTitle = "Application Expired";
        String notificationContent = String.format("Your application for %s has expired. You can submit a new application.", 
                                                  certificationTitle);
        
        notificationService.sendNotification(
            assignment.getUser().getId(),
            notificationTitle,
            notificationContent,
            NotificationType.APPLICATION_STATUS,
            dashboardUrl,
            "New Application",
            "EXAM_ASSIGNMENT",
            assignment.getId()
        );
        
        log.info("Notificação de expiração enviada para {} (Assignment ID: {})", 
                userEmail, assignment.getId());
    }
    
    /**
     * Constrói email de aviso de expiração seguindo o padrão do AuthService
     */
    private String buildExpirationWarningEmail(String userName, String certificationTitle, 
                                              int daysUntilExpiration, String expirationDate, String dashboardUrl) {
        // Extrair primeiro nome como no AuthService
        String firstName = extractFirstName(userName);
        
        String urgencyLevel = daysUntilExpiration == 1 ? "Urgent" : 
                            daysUntilExpiration <= 3 ? "Important" : "Notice";
        
        return String.format("""
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Application Expiring Soon - Global PMO Institute</title>
</head>
<body style="margin: 0; padding: 20px; font-family: -apple-system, BlinkMacSystemFont, 'Segoe UI', Roboto, sans-serif; background-color: #f5f5f5; color: #333;">
    <table width="100%%" cellpadding="0" cellspacing="0" style="max-width: 600px; margin: 0 auto; background-color: #ffffff; border-radius: 8px; overflow: hidden; box-shadow: 0 2px 4px rgba(0,0,0,0.1);">
        <!-- Header -->
        <tr>
            <td style="background-color: #ffc107; padding: 30px; text-align: center;">
                <h1 style="color: #ffffff; margin: 0; font-size: 24px; font-weight: 600;">Global PMO Institute</h1>
                <p style="color: rgba(255,255,255,0.9); margin: 8px 0 0 0; font-size: 14px;">Application Expiration Notice</p>
            </td>
        </tr>
        
        <!-- Content -->
        <tr>
            <td style="padding: 40px 30px;">
                <p style="font-size: 16px; margin: 0 0 20px 0; color: #2c3e50;">Hello, %s!</p>
                
                <p style="font-size: 14px; line-height: 1.6; margin: 0 0 20px 0; color: #555;">
                    Your application for the <strong>%s</strong> certification is expiring in <strong>%d day(s)</strong>, specifically on <strong>%s</strong>.
                </p>
                
                <p style="font-size: 14px; line-height: 1.6; margin: 0 0 20px 0; color: #555;">
                    To keep your application active, please proceed with the payment as soon as possible.
                </p>
                
                <!-- Button -->
                <table width="100%%" cellpadding="0" cellspacing="0" style="margin: 30px 0;">
                    <tr>
                        <td style="text-align: center;">
                            <a href="%s" style="display: inline-block; padding: 14px 28px; background-color: #667eea; color: #ffffff; text-decoration: none; border-radius: 6px; font-weight: 600; font-size: 14px;">Proceed with Payment</a>
                        </td>
                    </tr>
                </table>
                
                <!-- Alternative Link -->
                <table width="100%%" cellpadding="0" cellspacing="0" style="margin: 20px 0;">
                    <tr>
                        <td style="background-color: #f8f9fa; padding: 15px; border-radius: 6px; border-left: 4px solid #ffc107;">
                            <p style="margin: 0 0 8px 0; font-size: 12px; font-weight: 600; color: #2c3e50;">Can't click the button?</p>
                            <p style="margin: 0; font-size: 11px; color: #555;">Copy and paste this link into your browser:</p>
                            <p style="margin: 8px 0 0 0; font-size: 11px; word-break: break-all; color: #667eea;">%s</p>
                        </td>
                    </tr>
                </table>
                
                <!-- Warning Note -->
                <table width="100%%" cellpadding="0" cellspacing="0" style="margin: 20px 0;">
                    <tr>
                        <td style="background-color: #fff3cd; padding: 15px; border-radius: 6px; border: 1px solid #ffeaa7;">
                            <p style="margin: 0; font-size: 12px; color: #856404;">
                                <strong>%s:</strong> If payment is not completed by the deadline, your application will be automatically canceled and you will need to submit a new application.
                            </p>
                        </td>
                    </tr>
                </table>
            </td>
        </tr>
        
        <!-- Footer -->
        <tr>
            <td style="background-color: #f8f9fa; padding: 20px 30px; text-align: center; border-top: 1px solid #e9ecef;">
                <p style="margin: 0 0 8px 0; font-size: 12px; color: #6c757d;">This email was sent automatically. Please do not reply.</p>
                <p style="margin: 0; font-size: 11px; color: #6c757d;">© 2025 Global PMO Institute (GPMOi) - Project Management Certification Platform</p>
            </td>
        </tr>
    </table>
</body>
</html>
""", firstName, certificationTitle, daysUntilExpiration, expirationDate, dashboardUrl, dashboardUrl, urgencyLevel);
    }
    
    /**
     * Constrói email de notificação de expiração seguindo o padrão do AuthService
     */
    private String buildExpirationNotificationEmail(String userName, String certificationTitle, 
                                                   String expirationDate, String dashboardUrl) {
        // Extrair primeiro nome como no AuthService
        String firstName = extractFirstName(userName);
        
        return String.format("""
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Application Expired - Global PMO Institute</title>
</head>
<body style="margin: 0; padding: 20px; font-family: -apple-system, BlinkMacSystemFont, 'Segoe UI', Roboto, sans-serif; background-color: #f5f5f5; color: #333;">
    <table width="100%%" cellpadding="0" cellspacing="0" style="max-width: 600px; margin: 0 auto; background-color: #ffffff; border-radius: 8px; overflow: hidden; box-shadow: 0 2px 4px rgba(0,0,0,0.1);">
        <!-- Header -->
        <tr>
            <td style="background-color: #dc3545; padding: 30px; text-align: center;">
                <h1 style="color: #ffffff; margin: 0; font-size: 24px; font-weight: 600;">Global PMO Institute</h1>
                <p style="color: rgba(255,255,255,0.9); margin: 8px 0 0 0; font-size: 14px;">Application Expired</p>
            </td>
        </tr>
        
        <!-- Content -->
        <tr>
            <td style="padding: 40px 30px;">
                <p style="font-size: 16px; margin: 0 0 20px 0; color: #2c3e50;">Hello, %s!</p>
                
                <p style="font-size: 14px; line-height: 1.6; margin: 0 0 20px 0; color: #555;">
                    We regret to inform you that your application for the <strong>%s</strong> certification expired on <strong>%s</strong>.
                </p>
                
                <p style="font-size: 14px; line-height: 1.6; margin: 0 0 20px 0; color: #555;">
                    Don't worry! You can submit a new application at any time and continue your certification journey with us.
                </p>
                
                <!-- Button -->
                <table width="100%%" cellpadding="0" cellspacing="0" style="margin: 30px 0;">
                    <tr>
                        <td style="text-align: center;">
                            <a href="%s" style="display: inline-block; padding: 14px 28px; background-color: #667eea; color: #ffffff; text-decoration: none; border-radius: 6px; font-weight: 600; font-size: 14px;">New Application</a>
                        </td>
                    </tr>
                </table>
                
                <!-- Alternative Link -->
                <table width="100%%" cellpadding="0" cellspacing="0" style="margin: 20px 0;">
                    <tr>
                        <td style="background-color: #f8f9fa; padding: 15px; border-radius: 6px; border-left: 4px solid #dc3545;">
                            <p style="margin: 0 0 8px 0; font-size: 12px; font-weight: 600; color: #2c3e50;">Can't click the button?</p>
                            <p style="margin: 0; font-size: 11px; color: #555;">Copy and paste this link into your browser:</p>
                            <p style="margin: 8px 0 0 0; font-size: 11px; word-break: break-all; color: #667eea;">%s</p>
                        </td>
                    </tr>
                </table>
                
                <!-- Info Note -->
                <table width="100%%" cellpadding="0" cellspacing="0" style="margin: 20px 0;">
                    <tr>
                        <td style="background-color: #e7f3ff; padding: 15px; border-radius: 6px; border: 1px solid #b3d9ff;">
                            <p style="margin: 0; font-size: 12px; color: #004085;">
                                <strong>Next Steps:</strong> To continue your certification process, submit a new application and proceed with the applicable fees. If you have any questions, please don't hesitate to contact us.
                            </p>
                        </td>
                    </tr>
                </table>
            </td>
        </tr>
        
        <!-- Footer -->
        <tr>
            <td style="background-color: #f8f9fa; padding: 20px 30px; text-align: center; border-top: 1px solid #e9ecef;">
                <p style="margin: 0 0 8px 0; font-size: 12px; color: #6c757d;">This email was sent automatically. Please do not reply.</p>
                <p style="margin: 0; font-size: 11px; color: #6c757d;">© 2025 Global PMO Institute (GPMOi) - Project Management Certification Platform</p>
            </td>
        </tr>
    </table>
</body>
</html>
""", firstName, certificationTitle, expirationDate, dashboardUrl, dashboardUrl);
    }
    
    /**
     * Extrai o primeiro nome do nome completo, seguindo o padrão do AuthService
     */
    private String extractFirstName(String fullName) {
        if (fullName == null || fullName.trim().isEmpty()) {
            return "Candidate";
        }
        String[] parts = fullName.trim().split("\\s+");
        return parts[0];
    }
}