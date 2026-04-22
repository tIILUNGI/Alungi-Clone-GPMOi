package com.example.portal.security;

import java.lang.annotation.*;

import org.springframework.security.core.annotation.AuthenticationPrincipal;

/**
 * Anotação para injetar o usuário autenticado atual nos controladores.
 * Abstrai a implementação específica de segurança para facilitar os testes e manter o código limpo.
 */
@Target({ElementType.PARAMETER, ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
@Documented
@AuthenticationPrincipal
public @interface CurrentUser {
}