package com.example.portal.partner.api;

import com.example.portal.partner.dto.PartnerApplicationResponse;
import com.example.portal.partner.dto.PartnerApplicationSummaryResponse;
import com.example.portal.partner.service.PartnerApplicationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import com.example.portal.common.error.ApiError;
import jakarta.validation.constraints.NotBlank;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/admin/partners/applications")
@RequiredArgsConstructor
@Validated
@Tag(name = "Partner Applications Admin", description = "Administrative access to partner applications")
public class PartnerApplicationAdminController {

    private final PartnerApplicationService service;

    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "List all partner applications")
    @ApiResponse(responseCode = "200", description = "List of applications", content = @Content(schema = @Schema(implementation = PartnerApplicationSummaryResponse.class)))
    public ResponseEntity<List<PartnerApplicationSummaryResponse>> list() {
        return ResponseEntity.ok(service.listApplications());
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Get partner application details")
    @ApiResponse(responseCode = "200", description = "Application details", content = @Content(schema = @Schema(implementation = PartnerApplicationResponse.class)))
    @ApiResponse(responseCode = "404", description = "Application not found", content = @Content(schema = @Schema(implementation = ApiError.class)))
    public ResponseEntity<PartnerApplicationResponse> detail(@PathVariable @NotBlank String id) {
        return ResponseEntity.ok(service.getApplication(id));
    }
}
