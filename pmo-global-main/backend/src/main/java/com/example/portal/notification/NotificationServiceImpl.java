package com.example.portal.notification;

import java.util.ArrayList;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.portal.exception.ResourceNotFoundException;
import com.example.portal.notification.dto.NotificationResponse;
import com.example.portal.notification.repository.NotificationRepository;
import com.example.portal.security.UserPrincipal;
import com.example.portal.user.User;
import com.example.portal.user.repository.UserRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * Implementação do serviço de notificações
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class NotificationServiceImpl implements NotificationService {

    private final NotificationRepository notificationRepository;
    private final UserRepository userRepository;
    
    @Override
    @Transactional
    public NotificationResponse sendNotification(
            String userId, 
            String title, 
            String content, 
            NotificationType type, 
            String actionUrl, 
            String actionText, 
            String referenceType, 
            String referenceId) {
        
        log.info("Enviando notificação para usuário {}: {}", userId, title);
        
        User user = userRepository.findById(userId)
            .orElseThrow(() -> new ResourceNotFoundException("Usuário não encontrado"));
            
        Notification notification = Notification.builder()
            .user(user)
            .title(title)
            .content(content)
            .notificationType(type)
            .actionUrl(actionUrl)
            .actionText(actionText)
            .referenceType(referenceType)
            .referenceId(referenceId)
            .build();
            
        Notification savedNotification = notificationRepository.save(notification);
        
        // Aqui pode ser implementado o envio em tempo real via WebSocket
        
        return mapToResponse(savedNotification);
    }
    
    @Override
    @Transactional(readOnly = true)
    public NotificationResponse getNotificationById(String notificationId) {
        log.info("Buscando notificação {}", notificationId);
        
        Notification notification = notificationRepository.findById(notificationId)
            .orElseThrow(() -> new ResourceNotFoundException("Notificação não encontrada"));
        
        // Verifica se a notificação pertence ao usuário atual
        String currentUserId = getCurrentUserId();
        if (!notification.getUser().getId().equals(currentUserId)) {
            throw new AccessDeniedException("Você não tem permissão para acessar esta notificação");
        }
            
        return mapToResponse(notification);
    }
    
    @Override
    @Transactional(readOnly = true)
    public Page<NotificationResponse> getUserNotifications(
            String userId, boolean onlyUnread, Pageable pageable) {
        log.info("Listando notificações do usuário {}, apenas não lidas: {}", userId, onlyUnread);
        
        User user = userRepository.findById(userId)
            .orElseThrow(() -> new ResourceNotFoundException("Usuário não encontrado"));
            
        Page<Notification> notifications;
        if (onlyUnread) {
            notifications = notificationRepository.findByUserAndReadFalseOrderByCreatedAtDesc(user, pageable);
        } else {
            notifications = notificationRepository.findByUserOrderByCreatedAtDesc(user, pageable);
        }
        
        return notifications.map(this::mapToResponse);
    }
    
    @Override
    @Transactional
    public NotificationResponse markAsRead(String notificationId) {
        log.info("Marcando notificação {} como lida", notificationId);
        
        Notification notification = notificationRepository.findById(notificationId)
            .orElseThrow(() -> new ResourceNotFoundException("Notificação não encontrada"));
        
        // Verifica se a notificação pertence ao usuário atual
        String currentUserId = getCurrentUserId();
        if (!notification.getUser().getId().equals(currentUserId)) {
            throw new AccessDeniedException("Você não tem permissão para acessar esta notificação");
        }
            
        notification.markAsRead();
        
        Notification savedNotification = notificationRepository.save(notification);
        
        return mapToResponse(savedNotification);
    }
    
    @Override
    @Transactional
    public int markAllAsRead(String userId) {
        log.info("Marcando todas as notificações do usuário {} como lidas", userId);
        
        User user = userRepository.findById(userId)
            .orElseThrow(() -> new ResourceNotFoundException("Usuário não encontrado"));
        
        return notificationRepository.markAllAsRead(user, java.time.Instant.now());
    }
    
    @Override
    @Transactional
    public void deleteNotification(String notificationId) {
        log.info("Excluindo notificação {}", notificationId);
        
        Notification notification = notificationRepository.findById(notificationId)
            .orElseThrow(() -> new ResourceNotFoundException("Notificação não encontrada"));
        
        // Verifica se a notificação pertence ao usuário atual
        String currentUserId = getCurrentUserId();
        if (!notification.getUser().getId().equals(currentUserId)) {
            throw new AccessDeniedException("Você não tem permissão para excluir esta notificação");
        }
        
        notificationRepository.deleteById(notificationId);
    }
    
    @Override
    public long countUnreadNotifications(String userId) {
        log.info("Contando notificações não lidas do usuário {}", userId);
        
        User user = userRepository.findById(userId)
            .orElseThrow(() -> new ResourceNotFoundException("Usuário não encontrado"));
            
        return notificationRepository.countByUserAndReadFalse(user);
    }
    
    @Override
    @Transactional
    public int sendBulkNotifications(
            List<String> userIds, 
            String title, 
            String content, 
            NotificationType type, 
            String actionUrl, 
            String actionText, 
            String referenceType, 
            String referenceId) {
        
        log.info("Enviando notificações em lote para {} usuários: {}", userIds.size(), title);
        
        List<Notification> notifications = new ArrayList<>();
        
        for (String userId : userIds) {
            try {
                User user = userRepository.findById(userId).orElse(null);
                if (user != null) {
                    notifications.add(Notification.builder()
                        .user(user)
                        .title(title)
                        .content(content)
                        .notificationType(type)
                        .actionUrl(actionUrl)
                        .actionText(actionText)
                        .referenceType(referenceType)
                        .referenceId(referenceId)
                        .build());
                }
            } catch (Exception e) {
                log.error("Erro ao preparar notificação para usuário {}: {}", userId, e.getMessage());
            }
        }
        
        if (!notifications.isEmpty()) {
            notificationRepository.saveAll(notifications);
            
            // Aqui pode ser implementado o envio em tempo real via WebSocket
        }
        
        return notifications.size();
    }
    
    // Mapper
    
    private NotificationResponse mapToResponse(Notification notification) {
        return NotificationResponse.builder()
            .id(notification.getId())
            .userId(notification.getUser().getId())
            .userName(notification.getUser().getName())
            .title(notification.getTitle())
            .content(notification.getContent())
            .notificationType(notification.getNotificationType())
            .read(notification.getRead())
            .actionUrl(notification.getActionUrl())
            .actionText(notification.getActionText())
            .referenceType(notification.getReferenceType())
            .referenceId(notification.getReferenceId())
            .metadata(notification.getMetadata())
            .createdAt(notification.getCreatedAt())
            .readAt(notification.getReadAt())
            .build();
    }
    
    // Helper para obter ID do usuário autenticado
    private String getCurrentUserId() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication != null && authentication.getPrincipal() instanceof UserPrincipal) {
            UserPrincipal userPrincipal = (UserPrincipal) authentication.getPrincipal();
            return userPrincipal.getId();
        }
        throw new IllegalStateException("Usuário não autenticado");
    }
}