package com.example.portal.security;

import java.time.LocalDateTime;

import org.springframework.stereotype.Service;

/**
 * Serviço para geração e validação de tokens para recursos específicos da aplicação.
 */
@Service
public class TokenService {
    
    /**
     * Gera um token para controlar o tempo de um exame.
     * 
     * @param attemptId ID da tentativa de exame
     * @param expiryTime Data/hora de expiração da tentativa
     * @return Token codificado
     */
    public String generateTimerToken(String attemptId, LocalDateTime expiryTime) {
        // Implementação simples apenas para resolver o erro de compilação
        // Em produção, deve implementar uma solução mais segura com JWT ou similar
        String expiryTimeStr = expiryTime.toString();
        String token = attemptId + ":" + expiryTimeStr;
        
        // Em uma implementação real, isso seria criptografado e assinado
        return java.util.Base64.getEncoder().encodeToString(token.getBytes());
    }
    
    /**
     * Valida um token de timer e extrai o ID da tentativa.
     * 
     * @param token Token a ser validado
     * @return ID da tentativa se válido, ou null caso contrário
     */
    public String validateTimerToken(String token) {
        try {
            String decoded = new String(java.util.Base64.getDecoder().decode(token));
            String[] parts = decoded.split(":");
            if (parts.length != 2) {
                return null;
            }
            
            String attemptId = parts[0];
            String expiryTimeStr = parts[1];
            LocalDateTime expiryTime = LocalDateTime.parse(expiryTimeStr);
            
            if (LocalDateTime.now().isAfter(expiryTime)) {
                return null;  // Token expirado
            }
            
            return attemptId;
        } catch (Exception e) {
            return null;  // Token inválido
        }
    }
}