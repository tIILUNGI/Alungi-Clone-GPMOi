package com.example.portal.user.service.impl;

import com.example.portal.exception.ResourceNotFoundException;
import com.example.portal.user.User;
import com.example.portal.user.UserActivityLog;
import com.example.portal.user.dto.UserActivityLogResponse;
import com.example.portal.user.repository.UserActivityLogRepository;
import com.example.portal.user.repository.UserRepository;
import com.example.portal.user.service.UserActivityService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Implementação do serviço de logs de atividade de usuários
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class UserActivityServiceImpl implements UserActivityService {

    private final UserActivityLogRepository activityLogRepository;
    private final UserRepository userRepository;

    @Override
    @Transactional
    public UserActivityLogResponse logActivity(
            String userId,
            UserActivityLog.ActivityType activityType,
            String description,
            String ipAddress,
            String details) {
        
        log.info("Registrando atividade: {} para usuário {}: {}", activityType, userId, description);
        
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("Usuário não encontrado"));
        
        // Se o endereço IP for nulo, definir como "sistema"
        String finalIpAddress = (ipAddress != null) ? ipAddress : "sistema";
        
        UserActivityLog activityLog = UserActivityLog.builder()
                .user(user)
                .activityType(activityType)
                .description(description)
                .ipAddress(finalIpAddress)
                .details(details)
                .build();
        
        UserActivityLog savedLog = activityLogRepository.save(activityLog);
        
        return mapToResponse(savedLog);
    }
    
    @Override
    public Page<UserActivityLogResponse> getUserActivityLogs(String userId, Pageable pageable) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("Usuário não encontrado"));
                
        return activityLogRepository.findByUser(user, pageable)
                .map(this::mapToResponse);
    }
    
    @Override
    public Page<UserActivityLogResponse> getActivityLogsByType(
            UserActivityLog.ActivityType activityType, Pageable pageable) {
        return activityLogRepository.findByActivityType(activityType, pageable)
                .map(this::mapToResponse);
    }
    
    @Override
    public Page<UserActivityLogResponse> getActivityLogsByDateRange(
            Instant startDate, 
            Instant endDate, 
            Pageable pageable) {
        
        return activityLogRepository.findByTimestampBetween(startDate, endDate, pageable)
                .map(this::mapToResponse);
    }
    
    @Override
    public List<UserActivityLogResponse> getRecentUserActivity(String userId, int limit) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("Usuário não encontrado"));
        
        // Se o repositório tiver um método específico com limite, use-o
        // Caso contrário, obtenha os itens e limite na memória
        List<UserActivityLog> activities = activityLogRepository.findTop10ByUserOrderByTimestampDesc(user);
        return activities.stream()
                .limit(limit)
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }
    
    // Mapper
    private UserActivityLogResponse mapToResponse(UserActivityLog activityLog) {
        return UserActivityLogResponse.builder()
                .id(activityLog.getId())
                .userId(activityLog.getUser().getId())
                .userName(activityLog.getUser().getName())
                .activityType(activityLog.getActivityType())
                .description(activityLog.getDescription())
                .ipAddress(activityLog.getIpAddress())
                .details(activityLog.getDetails())
                .timestamp(activityLog.getTimestamp())
                .build();
    }
}