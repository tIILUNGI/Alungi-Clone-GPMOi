package com.example.portal.admin.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO para atualização de configurações administrativas de certificações.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(name = "AdminCertificationSettingsRequest", description = "Requisição para atualização de configurações administrativas de certificações")
public class AdminCertificationSettingsRequest {

    @Schema(description = "Define se a certificação está ativa", example = "true")
    private Boolean active;

    @Schema(description = "Define se a certificação aparece em destaque", example = "true")
    private Boolean featured;

    @Schema(description = "Define se a certificação está visível publicamente", example = "false")
    private Boolean publiclyVisible;

    @AssertTrue(message = "É necessário informar pelo menos um campo para atualização")
    private boolean isAnyFieldPresent() {
        return active != null || featured != null || publiclyVisible != null;
    }
}
