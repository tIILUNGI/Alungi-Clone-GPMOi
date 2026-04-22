package com.example.portal.security;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import com.example.portal.security.UserPrincipal;

/**
 * Helper component to retrieve information about the authenticated user.
 */
@Component
public class CurrentUserProvider {

    public String getCurrentUserIdOrNull() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null) {
            return null;
        }
        Object principal = authentication.getPrincipal();
        if (principal instanceof UserPrincipal userPrincipal) {
            return userPrincipal.getId();
        }
        return null;
    }

    public String requireCurrentUserId() {
        String userId = getCurrentUserIdOrNull();
        if (StringUtils.hasText(userId)) {
            return userId;
        }
        throw new IllegalStateException("Usuário autenticado não encontrado no contexto de segurança");
    }
}
