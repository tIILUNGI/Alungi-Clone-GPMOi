package com.example.portal.exam.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * DTO para resposta de atribuição de sessão
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SessionAssignmentResponse {
    private int totalUsers;
    private int successfulAssignments;
    private int failedAssignments;
    private List<String> errors;
}