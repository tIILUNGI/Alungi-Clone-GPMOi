package com.example.portal.common.error;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.util.Map;

/**
 * Representação padronizada de erros da API para documentação Swagger/OpenAPI
 * Esta classe é usada apenas para documentação e deve refletir a estrutura de
 * com.example.portal.exception.GlobalExceptionHandler.ErrorResponse
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "Representação padronizada de erros da API")
public class ApiError {

    @Schema(description = "Timestamp do erro", example = "2023-09-21T02:30:45Z")
    private Instant timestamp;

    @Schema(description = "Código de status HTTP", example = "400")
    private int status;

    @Schema(description = "Tipo de erro", example = "Bad Request")
    private String error;

    @Schema(description = "Mensagem principal do erro", example = "Requisição inválida ou dados incorretos")
    private String message;

    @Schema(description = "Detalhes adicionais do erro, como erros de validação", nullable = true)
    private Map<String, Object> details;
}