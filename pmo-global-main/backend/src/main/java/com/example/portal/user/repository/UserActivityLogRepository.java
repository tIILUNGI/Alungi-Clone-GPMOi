package com.example.portal.user.repository;

import java.time.Instant;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.example.portal.user.User;
import com.example.portal.user.UserActivityLog;

/**
 * Repositório para gerenciar logs de atividade
 */
public interface UserActivityLogRepository extends JpaRepository<UserActivityLog, String> {

    /**
     * Busca logs por usuário
     */
    Page<UserActivityLog> findByUser(User user, Pageable pageable);
    
    /**
     * Busca logs por tipo de atividade
     */
    Page<UserActivityLog> findByActivityType(UserActivityLog.ActivityType activityType, Pageable pageable);
    
    /**
     * Busca logs por usuário e tipo de atividade
     */
    Page<UserActivityLog> findByUserAndActivityType(User user, UserActivityLog.ActivityType activityType, Pageable pageable);
    
    /**
     * Busca logs por período
     */
    Page<UserActivityLog> findByTimestampBetween(Instant startDate, Instant endDate, Pageable pageable);
    
    /**
     * Busca logs por usuário e período
     */
    Page<UserActivityLog> findByUserAndTimestampBetween(
        User user, Instant startDate, Instant endDate, Pageable pageable);
    
    /**
     * Conta atividades por tipo e período
     */
    long countByActivityTypeAndTimestampBetween(
        UserActivityLog.ActivityType activityType, Instant startDate, Instant endDate);
    
    /**
     * Busca últimas atividades de um usuário
     */
    List<UserActivityLog> findTop10ByUserOrderByTimestampDesc(User user);
}