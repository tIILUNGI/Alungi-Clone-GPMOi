package com.example.portal.notification.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO para resposta de marcação de leitura
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MarkReadResponse {
    private int markedCount;
    private int unreadCount;
}