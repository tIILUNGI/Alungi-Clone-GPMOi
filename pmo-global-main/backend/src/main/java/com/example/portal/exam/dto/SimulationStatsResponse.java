package com.example.portal.exam.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO para estatísticas de simulação do usuário
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SimulationStatsResponse {
    
    /**
     * Total de tentativas de simulação concluídas
     */
    private int totalAttempts;
    
    /**
     * Pontuação média das simulações
     */
    private double averageScore;
    
    /**
     * Total de simulações aprovadas
     */
    private int totalPassed;
    
    /**
     * Total de simulações reprovadas
     */
    private int totalFailed;
}
