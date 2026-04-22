package com.example.portal.notification;

import com.example.portal.notification.dto.NotificationResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

/**
 * Interface para o serviço de notificações
 */
public interface NotificationService {

    /**
     * Envia uma notificação para um usuário
     * 
     * @param userId ID do usuário
     * @param title Título da notificação
     * @param content Conteúdo da notificação
     * @param type Tipo da notificação
     * @param actionUrl URL de ação (opcional)
     * @param actionText Texto do botão de ação (opcional)
     * @param referenceType Tipo da entidade de referência (opcional)
     * @param referenceId ID da entidade de referência (opcional)
     * @return Notificação criada
     */
    NotificationResponse sendNotification(
        String userId,
        String title,
        String content,
        NotificationType type,
        String actionUrl,
        String actionText,
        String referenceType,
        String referenceId
    );
    
    /**
     * Busca uma notificação pelo ID
     * 
     * @param notificationId ID da notificação
     * @return Notificação encontrada
     */
    NotificationResponse getNotificationById(String notificationId);
    
    /**
     * Lista notificações de um usuário
     * 
     * @param userId ID do usuário
     * @param onlyUnread Filtra apenas notificações não lidas
     * @param pageable Configurações de paginação
     * @return Página de notificações
     */
    Page<NotificationResponse> getUserNotifications(String userId, boolean onlyUnread, Pageable pageable);
    
    /**
     * Marca uma notificação como lida
     * 
     * @param notificationId ID da notificação
     * @return Notificação atualizada
     */
    NotificationResponse markAsRead(String notificationId);
    
    /**
     * Marca todas as notificações de um usuário como lidas
     * 
     * @param userId ID do usuário
     * @return Número de notificações atualizadas
     */
    int markAllAsRead(String userId);
    
    /**
     * Exclui uma notificação
     * 
     * @param notificationId ID da notificação
     */
    void deleteNotification(String notificationId);
    
    /**
     * Conta o número de notificações não lidas de um usuário
     * 
     * @param userId ID do usuário
     * @return Número de notificações não lidas
     */
    long countUnreadNotifications(String userId);
    
    /**
     * Envia notificações em lote para múltiplos usuários
     * 
     * @param userIds Lista de IDs de usuários
     * @param title Título da notificação
     * @param content Conteúdo da notificação
     * @param type Tipo da notificação
     * @param actionUrl URL de ação (opcional)
     * @param actionText Texto do botão de ação (opcional)
     * @param referenceType Tipo da entidade de referência (opcional)
     * @param referenceId ID da entidade de referência (opcional)
     * @return Número de notificações enviadas
     */
    int sendBulkNotifications(
        List<String> userIds,
        String title,
        String content,
        NotificationType type,
        String actionUrl,
        String actionText,
        String referenceType,
        String referenceId
    );
}