package com.example.portal.notification.dto;

import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO para resposta de pesquisa de notificações
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class NotificationSearchResponse {
    private List<NotificationResponse> content;
    private int pageNumber;
    private int pageSize;
    private long totalElements;
    private int totalPages;
    private boolean last;
}