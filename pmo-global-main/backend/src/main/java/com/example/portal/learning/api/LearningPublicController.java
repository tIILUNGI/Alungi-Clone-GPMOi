package com.example.portal.learning.api;

import com.example.portal.common.error.ApiError;
import com.example.portal.learning.dto.LearningInquiryResponse;
import com.example.portal.learning.dto.LearningProgrammeRequest;
import com.example.portal.learning.dto.LearningSessionRequest;
import com.example.portal.learning.service.LearningInquiryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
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
@RequestMapping("/api/learning")
@RequiredArgsConstructor
@Validated
@Tag(name = "Learning Public", description = "Endpoints públicos para captação de interessados em formações")
public class LearningPublicController {

    private final LearningInquiryService inquiryService;

    @PostMapping("/request-sessions")
    @Operation(summary = "Solicitar informações sobre sessões de treinamento", description = "Recebe dados de contacto e encaminha um email para a equipa do Global PMO Institute.")
    @ApiResponse(responseCode = "202", description = "Solicitação recebida", content = @Content(schema = @Schema(implementation = LearningInquiryResponse.class)))
    @ApiResponse(responseCode = "400", description = "Dados inválidos", content = @Content(schema = @Schema(implementation = ApiError.class)))
    public ResponseEntity<LearningInquiryResponse> requestSessions(@Valid @RequestBody LearningSessionRequest request) {
        LearningInquiryResponse response = inquiryService.handleSessionRequest(request);
        return ResponseEntity.status(HttpStatus.ACCEPTED).body(response);
    }

    @PostMapping("/request-programmes")
    @Operation(summary = "Solicitar informações sobre programas de pós-graduação", description = "Recebe dados de contacto e encaminha um email para a equipa do Global PMO Institute.")
    @ApiResponse(responseCode = "202", description = "Solicitação recebida", content = @Content(schema = @Schema(implementation = LearningInquiryResponse.class)))
    @ApiResponse(responseCode = "400", description = "Dados inválidos", content = @Content(schema = @Schema(implementation = ApiError.class)))
    public ResponseEntity<LearningInquiryResponse> requestProgrammes(@Valid @RequestBody LearningProgrammeRequest request) {
        LearningInquiryResponse response = inquiryService.handleProgrammeRequest(request);
        return ResponseEntity.status(HttpStatus.ACCEPTED).body(response);
    }
}
