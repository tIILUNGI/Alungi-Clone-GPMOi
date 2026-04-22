package com.example.portal.common.util;

import jakarta.servlet.http.HttpServletRequest;
import lombok.experimental.UtilityClass;

/**
 * Utilitário para obtenção do endereço IP do cliente
 */
@UtilityClass
public class IpAddressUtil {

    /**
     * Obtém o endereço IP real do cliente, levando em consideração headers de proxy
     * 
     * @param request O HttpServletRequest
     * @return O endereço IP do cliente
     */
    public static String getClientIp(HttpServletRequest request) {
        String ip = null;
        
        // Tentar obter o IP de headers de proxy comum
        String[] headerNames = {
            "X-Forwarded-For",
            "Proxy-Client-IP",
            "WL-Proxy-Client-IP",
            "HTTP_X_FORWARDED_FOR",
            "HTTP_X_FORWARDED",
            "HTTP_X_CLUSTER_CLIENT_IP",
            "HTTP_CLIENT_IP",
            "HTTP_FORWARDED_FOR",
            "HTTP_FORWARDED",
            "HTTP_VIA",
            "REMOTE_ADDR"
        };
        
        for (String header : headerNames) {
            ip = request.getHeader(header);
            if (isValidIp(ip)) {
                break;
            }
        }
        
        // Se não conseguiu obter o IP pelos headers, usar o remoteAddr
        if (!isValidIp(ip)) {
            ip = request.getRemoteAddr();
        }
        
        // Se o IP tiver múltiplos valores separados por vírgula (X-Forwarded-For pode conter vários IPs),
        // pegar apenas o primeiro que é o IP original do cliente
        if (ip != null && ip.contains(",")) {
            ip = ip.split(",")[0].trim();
        }
        
        return ip;
    }
    
    /**
     * Verifica se um endereço IP é válido (não nulo e não vazio)
     * 
     * @param ip O endereço IP
     * @return true se o IP for válido, false caso contrário
     */
    private static boolean isValidIp(String ip) {
        return ip != null && !ip.isEmpty() && !"unknown".equalsIgnoreCase(ip);
    }
}