package com.example.portal.exam.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * DTO para requisição de cancelamento em lote de sessões de exame
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Dados para cancelamento em lote de sessões")
public class BulkCancelRequest {

    @Schema(description = "IDs das sessões a serem canceladas", 
            example = "[\"session-1\", \"session-2\", \"session-3\"]")
    @NotNull(message = "Lista de IDs das sessões não pode ser nula")
    @NotEmpty(message = "Lista de IDs das sessões não pode ser vazia")
    @Size(min = 1, max = 50, message = "Deve conter entre 1 e 50 IDs de sessões")
    private List<String> sessionIds;

    @Schema(description = "Motivo do cancelamento em lote", 
            example = "Cancelamento administrativo devido a mudanças na programação")
    @Size(max = 500, message = "Motivo não pode exceder 500 caracteres")
    private String reason = "Cancelado pelo administrador";
}