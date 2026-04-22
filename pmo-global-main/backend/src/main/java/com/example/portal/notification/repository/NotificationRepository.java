package com.example.portal.notification.repository;

import com.example.portal.notification.Notification;
import com.example.portal.notification.NotificationType;
import com.example.portal.user.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;

/**
 * Repositório para operações de CRUD e consultas personalizadas em notificações
 */
@Repository
public interface NotificationRepository extends JpaRepository<Notification, String> {
    
    /**
     * Busca notificações por usuário ordenadas por data de criação decrescente
     */
    List<Notification> findByUserOrderByCreatedAtDesc(User user);
    
    /**
     * Busca notificações não lidas por usuário
     */
    List<Notification> findByUserAndReadFalseOrderByCreatedAtDesc(User user);
    
    /**
     * Busca notificações por usuário e tipo
     */
    List<Notification> findByUserAndNotificationType(User user, NotificationType type);
    
    /**
     * Busca notificações não lidas por usuário e tipo
     */
    List<Notification> findByUserAndNotificationTypeAndReadFalse(User user, NotificationType type);
    
    /**
     * Busca notificações por referência
     */
    List<Notification> findByReferenceTypeAndReferenceId(String referenceType, String referenceId);
    
    /**
     * Busca notificações paginadas por usuário
     */
    Page<Notification> findByUserOrderByCreatedAtDesc(User user, Pageable pageable);
    
    /**
     * Busca notificações paginadas não lidas por usuário
     */
    Page<Notification> findByUserAndReadFalseOrderByCreatedAtDesc(User user, Pageable pageable);
    
    /**
     * Conta notificações não lidas por usuário
     */
    long countByUserAndReadFalse(User user);
    
    /**
     * Marca todas as notificações de um usuário como lidas
     */
    @Modifying
    @Transactional
    @Query("UPDATE Notification n SET n.read = true, n.readAt = :now " +
           "WHERE n.user = :user AND n.read = false")
    int markAllAsRead(@Param("user") User user, @Param("now") Instant now);
    
    /**
     * Marca notificações específicas como lidas
     */
    @Modifying
    @Transactional
    @Query("UPDATE Notification n SET n.read = true, n.readAt = :now " +
           "WHERE n.id IN :ids AND n.user = :user")
    int markAsRead(
            @Param("ids") List<String> notificationIds,
            @Param("user") User user,
            @Param("now") Instant now);
    
    /**
     * Exclui notificações antigas e lidas
     */
    @Modifying
    @Transactional
    @Query("DELETE FROM Notification n WHERE n.read = true " +
           "AND n.createdAt < :olderThan")
    int deleteOldReadNotifications(@Param("olderThan") Instant olderThan);
}