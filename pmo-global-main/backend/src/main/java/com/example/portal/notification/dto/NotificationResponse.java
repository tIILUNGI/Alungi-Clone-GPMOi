package com.example.portal.notification.dto;

import com.example.portal.notification.NotificationType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

/**
 * DTO para resposta contendo informações de uma notificação
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class NotificationResponse {
    private String id;
    private String userId;
    private String userName;
    private String title;
    private String content;
    private NotificationType notificationType;
    private Boolean read;
    private String actionUrl;
    private String actionText;
    private String referenceType;
    private String referenceId;
    private String metadata;
    private Instant createdAt;
    private Instant readAt;
}