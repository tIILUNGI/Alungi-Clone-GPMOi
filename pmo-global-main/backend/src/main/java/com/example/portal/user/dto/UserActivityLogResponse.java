package com.example.portal.user.dto;

import com.example.portal.user.UserActivityLog;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

/**
 * DTO para resposta de logs de atividade
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserActivityLogResponse {
    private String id;
    private String userId;
    private String userName;
    private UserActivityLog.ActivityType activityType;
    private String description;
    private String ipAddress;
    private String details;
    private Instant timestamp;
}