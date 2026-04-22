package com.example.portal.exam.service;

import com.example.portal.exam.dto.AttemptDetailResponse;
import com.example.portal.exam.dto.AttemptResultResponse;
import com.example.portal.exam.dto.AttemptSearchRequest;
import com.example.portal.exam.dto.AttemptSearchResponse;
import com.example.portal.exam.dto.AttemptSummaryResponse;
import com.example.portal.exam.dto.QuestionAnswerRequest;
import com.example.portal.exam.dto.SimulationStatsResponse;
import com.example.portal.exam.dto.StartAttemptRequest;
import com.example.portal.exam.dto.StartAttemptResponse;
import com.example.portal.exam.dto.SubmitAttemptRequest;

import java.time.LocalDate;
import java.util.Map;

/**
 * Interface para o serviço de tentativas de exame
 */
public interface AttemptService {

    /**
     * Inicia uma nova tentativa (simulação ou exame oficial)
     * @param request DTO com dados para iniciar a tentativa
     * @param userId ID do usuário
     * @return DTO com dados da tentativa iniciada, incluindo questões
     */
    StartAttemptResponse startAttempt(StartAttemptRequest request, String userId);
    
    /**
     * Envia uma resposta para uma questão individual
     * @param attemptId ID da tentativa
     * @param request DTO com dados da resposta
     */
    /**
     * Salva a resposta de uma questão individual
     * 
     * @param attemptId ID da tentativa
     * @param request Dados da resposta
     * @param userId ID do usuário autenticado
     */
    void saveQuestionAnswer(String attemptId, QuestionAnswerRequest request, String userId);
    
    /**
     * Submete uma tentativa completa para avaliação
     * @param request DTO com respostas da tentativa
     * @param userId ID do usuário
     * @return DTO com resultados da tentativa
     */
    AttemptResultResponse submitAttempt(SubmitAttemptRequest request, String userId);
    
    /**
     * Marca uma tentativa como expirada quando o tempo limite é atingido
     * A avaliação será processada automaticamente pelo job agendado
     * @param attemptId ID da tentativa
     * @param userId ID do usuário
     */
    void expireAttempt(String attemptId, String userId);
    
    /**
     * Cancela uma tentativa em andamento
     * @param attemptId ID da tentativa
     * @param userId ID do usuário
     */
    void cancelAttempt(String attemptId, String userId);
    
    /**
     * Obtém detalhes de uma tentativa específica
     * @param attemptId ID da tentativa
     * @param userId ID do usuário
     * @return DTO com detalhes da tentativa
     */
    AttemptSummaryResponse getAttempt(String attemptId, String userId);
    
    /**
     * Obtém detalhes completos de uma tentativa para sessão de prática (com questões e opções)
     * @param attemptId ID da tentativa
     * @param userId ID do usuário
     * @return DTO com detalhes completos da tentativa incluindo questões
     */
    AttemptDetailResponse getAttemptDetail(String attemptId, String userId);
    
    /**
     * Obtém o resultado detalhado de uma tentativa finalizada
     * @param attemptId ID da tentativa
     * @param userId ID do usuário
     * @return DTO com resultado detalhado da tentativa
     */
    AttemptResultResponse getAttemptResult(String attemptId, String userId);
    
    /**
     * Pesquisa tentativas com filtros e paginação
     * @param request DTO com filtros para a pesquisa
     * @return Resultado paginado com tentativas
     */
    AttemptSearchResponse searchAttempts(AttemptSearchRequest request);
    
    /**
     * Lista tentativas de um usuário
     * @param userId ID do usuário
     * @param page Número da página
     * @param size Tamanho da página
     * @return Resultado paginado com tentativas do usuário
     */
    AttemptSearchResponse getUserAttempts(String userId, int page, int size);
    
    /**
     * Lista apenas tentativas de simulação de um usuário
     * @param userId ID do usuário
     * @param page Número da página
     * @param size Tamanho da página
     * @return Resultado paginado com tentativas de simulação do usuário
     */
    AttemptSearchResponse getUserSimulations(String userId, int page, int size);
    
    /**
     * Obtém estatísticas de simulação do usuário
     * @param userId ID do usuário
     * @return DTO com estatísticas consolidadas (total, média, aprovados, reprovados)
     */
    SimulationStatsResponse getSimulationStats(String userId);
    
    /**
     * Lista apenas tentativas oficiais de exame de um usuário
     * @param userId ID do usuário
     * @param page Número da página
     * @param size Tamanho da página
     * @return Resultado paginado com tentativas oficiais do usuário
     */
    AttemptSearchResponse getUserOfficialAttempts(String userId, int page, int size);
    
    /**
     * Lista tentativas de um usuário para uma certificação específica
     * @param userId ID do usuário
     * @param certificationId ID da certificação
     * @param page Número da página
     * @param size Tamanho da página
     * @return Resultado paginado com tentativas do usuário para a certificação
     */
    AttemptSearchResponse getUserAttemptsByCertification(String userId, String certificationId, int page, int size);
    
    /**
     * Verifica se o usuário possui uma tentativa aprovada para a certificação
     * @param userId ID do usuário
     * @param certificationId ID da certificação
     * @return true se o usuário tem uma tentativa aprovada, false caso contrário
     */
    boolean hasUserPassedCertification(String userId, String certificationId);
    
    /**
     * Marca tentativas expiradas (tempo esgotado)
     * Método para ser executado por um job agendado
     * @return Número de tentativas expiradas
     */
    int processExpiredAttempts();
    
    /**
     * Obtém estatísticas de tentativas entre datas
     * @param startDate Data inicial
     * @param endDate Data final
     * @return Mapa com estatísticas por data
     */
    Map<LocalDate, Map<String, Long>> getAttemptStatsByDateRange(LocalDate startDate, LocalDate endDate);
    
    /**
     * Obtém estatísticas de aprovação por certificação
     * @return Mapa com estatísticas por certificação
     */
    Map<String, Map<String, Object>> getPassRatesByCertification();
    
    /**
     * Obtém estatísticas de aprovação por domínio
     * @return Mapa com estatísticas por domínio
     */
    Map<String, Map<String, Object>> getPassRatesByDomain();
    
    /**
     * Calcula o tempo médio gasto por questão em tentativas recentes
     * @param certificationId ID da certificação
     * @param lastDays Número de dias para análise
     * @return Mapa com tempo médio por domínio
     */
    Map<String, Double> calculateAverageTimePerDomain(String certificationId, int lastDays);
    
    /**
     * Método administrativo para corrigir manualmente uma tentativa
     * @param attemptId ID da tentativa
     * @return DTO com resultado da tentativa
     */
    AttemptResultResponse gradeAttemptManually(String attemptId);
}