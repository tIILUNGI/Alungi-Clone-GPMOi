package com.example.portal.partner.api;

import com.example.portal.partner.dto.PartnerApplicationRequest;
import com.example.portal.partner.dto.PartnerApplicationResponse;
import com.example.portal.partner.service.PartnerApplicationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import com.example.portal.common.error.ApiError;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/partners/applications")
@RequiredArgsConstructor
@Validated
@Tag(name = "Partner Applications", description = "Public partner application submission")
public class PartnerApplicationPublicController {

    private final PartnerApplicationService service;

    @PostMapping
    @Operation(summary = "Submit a new partner application")
    @ApiResponse(responseCode = "201", description = "Application received", content = @Content(schema = @Schema(implementation = PartnerApplicationResponse.class)))
    @ApiResponse(responseCode = "400", description = "Validation error", content = @Content(schema = @Schema(implementation = ApiError.class)))
    public ResponseEntity<PartnerApplicationResponse> submit(@Valid @RequestBody PartnerApplicationRequest request) {
        PartnerApplicationResponse response = service.submitApplication(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}
