package com.example.portal.mail;

import lombok.RequiredArgsConstructor;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import java.util.concurrent.ExecutorService;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class MailService {
    private final JavaMailSender mailSender;
    private final ExecutorService mailExecutor;

    public void send(String to, String subject, String text){
        mailExecutor.submit(() -> {
            try {
                SimpleMailMessage msg = new SimpleMailMessage();
                msg.setTo(to);
                msg.setSubject(subject);
                msg.setText(text);
                msg.setFrom("noreply@gpmoi.org");
                mailSender.send(msg);
                log.info("mail.send.success to={}", to);
            } catch (Exception e) {
                log.error("mail.send.failure to={} error={}", to, e.getMessage(), e);
            }
        });
    }

    public void sendHtml(String to, String subject, String htmlContent){
        log.info("*** MailService.sendHtml CALLED: to={} subject={}", to, subject);
        mailExecutor.submit(() -> {
            log.info("*** MailService.sendHtml EXECUTOR STARTED: to={}", to);
            try {
                log.info("*** Creating MimeMessage...");
                var mimeMessage = mailSender.createMimeMessage();
                log.info("*** MimeMessage created successfully");
                
                log.info("*** Creating MimeMessageHelper...");
                var helper = new MimeMessageHelper(mimeMessage, true, "UTF-8");
                log.info("*** MimeMessageHelper created successfully");
                
                log.info("*** Setting email properties: to={} subject={}", to, subject);
                helper.setTo(to);
                helper.setSubject(subject);
                helper.setText(htmlContent, true); // true means HTML
                helper.setFrom("Global PMO Institute <noreply@gpmoi.org>");
                log.info("*** Email properties set successfully");
                
                // Add headers to improve email deliverability and avoid spam filters
                log.info("*** Adding email headers...");
                mimeMessage.addHeader("X-Mailer", "Global PMO Institute Certification Platform");
                mimeMessage.addHeader("X-Priority", "3"); // Normal priority
                mimeMessage.addHeader("Importance", "Normal");
                mimeMessage.addHeader("List-Unsubscribe", "<mailto:support@gpmoi.org?subject=unsubscribe>");
                mimeMessage.addHeader("X-Auto-Response-Suppress", "OOF, DR, RN, NRN, AutoReply");
                helper.setReplyTo("support@gpmoi.org");
                log.info("*** Headers added successfully");
                
                log.info("*** Attempting to SEND email via JavaMailSender...");
                mailSender.send(mimeMessage);
                log.info("*** EMAIL SENT SUCCESSFULLY to={}", to);
                log.info("mail.send.html.success to={}", to);
            } catch (Exception e) {
                log.error("*** EMAIL SEND FAILED! to={} errorType={} errorMessage={}", 
                    to, e.getClass().getSimpleName(), e.getMessage());
                log.error("*** Full error details:", e);
                log.error("mail.send.html.failure to={} error={}", to, e.getMessage(), e);
            }
        });
        log.info("*** MailService.sendHtml submitted to executor (async)");
    }


}