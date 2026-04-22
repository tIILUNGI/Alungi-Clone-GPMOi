package com.example.portal.payment.controller;

import com.example.portal.common.dto.PageResponse;
import com.example.portal.payment.dto.PaymentCreateRequest;
import com.example.portal.payment.dto.PaymentResponse;
import com.example.portal.payment.dto.PaymentSessionResponse;
import com.example.portal.payment.dto.PaymentUpdateRequest;
import com.example.portal.payment.service.PaymentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

/**
 * Controlador REST para operações com pagamentos
 */
@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
@Tag(name = "Pagamentos", description = "Operações com pagamentos")
public class PaymentController {

    private final PaymentService paymentService;
    
    @Operation(summary = "Criar pagamento", description = "Inicia uma nova sessão de pagamento")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Sessão de pagamento criada",
                content = @Content(schema = @Schema(implementation = PaymentSessionResponse.class))),
        @ApiResponse(responseCode = "400", description = "Dados inválidos"),
        @ApiResponse(responseCode = "404", description = "Usuário não encontrado")
    })
    @PostMapping("/payments")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public ResponseEntity<PaymentSessionResponse> createPayment(
            @Valid @RequestBody PaymentCreateRequest request) {
        
        PaymentSessionResponse response = paymentService.createPaymentSession(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }
    
    @Operation(summary = "Atualizar pagamento", description = "Atualiza o status de um pagamento")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Pagamento atualizado",
                content = @Content(schema = @Schema(implementation = PaymentResponse.class))),
        @ApiResponse(responseCode = "400", description = "Dados inválidos"),
        @ApiResponse(responseCode = "404", description = "Pagamento não encontrado"),
        @ApiResponse(responseCode = "403", description = "Sem permissão para atualizar o pagamento")
    })
    @PatchMapping("/admin/payments/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<PaymentResponse> updatePayment(
            @PathVariable("id") String paymentId,
            @Valid @RequestBody PaymentUpdateRequest request) {
        
        PaymentResponse response = paymentService.updatePaymentStatus(paymentId, request);
        return ResponseEntity.ok(response);
    }
    
    @Operation(summary = "Buscar pagamento", description = "Retorna detalhes de um pagamento específico")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Pagamento encontrado",
                content = @Content(schema = @Schema(implementation = PaymentResponse.class))),
        @ApiResponse(responseCode = "404", description = "Pagamento não encontrado"),
        @ApiResponse(responseCode = "403", description = "Sem permissão para acessar o pagamento")
    })
    @GetMapping("/payments/{id}")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public ResponseEntity<PaymentResponse> getPaymentById(
            @PathVariable("id") String paymentId) {
        
        PaymentResponse response = paymentService.getPaymentById(paymentId);
        return ResponseEntity.ok(response);
    }
    
    @Operation(summary = "Verificar status", description = "Verifica o status atual de um pagamento no provedor")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Status verificado",
                content = @Content(schema = @Schema(implementation = PaymentResponse.class))),
        @ApiResponse(responseCode = "404", description = "Pagamento não encontrado"),
        @ApiResponse(responseCode = "403", description = "Sem permissão para verificar o pagamento")
    })
    @GetMapping("/payments/{id}/check-status")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public ResponseEntity<PaymentResponse> checkPaymentStatus(
            @PathVariable("id") String paymentId) {
        
        PaymentResponse response = paymentService.checkPaymentStatus(paymentId);
        return ResponseEntity.ok(response);
    }
    
    @Operation(summary = "Listar pagamentos do usuário", description = "Retorna os pagamentos do usuário especificado")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Consulta realizada com sucesso",
                content = @Content(schema = @Schema(implementation = PageResponse.class))),
        @ApiResponse(responseCode = "404", description = "Usuário não encontrado"),
        @ApiResponse(responseCode = "403", description = "Sem permissão para acessar os pagamentos")
    })
    @GetMapping("/users/{id}/payments")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public ResponseEntity<PageResponse<PaymentResponse>> getUserPayments(
            @PathVariable("id") @Parameter(description = "ID do usuário") String userId,
            @RequestParam(defaultValue = "0") @Parameter(description = "Número da página") int page,
            @RequestParam(defaultValue = "10") @Parameter(description = "Itens por página") int size,
            @RequestParam(defaultValue = "createdAt") @Parameter(description = "Campo para ordenação") String sort,
            @RequestParam(defaultValue = "desc") @Parameter(description = "Direção da ordenação (asc/desc)") String direction) {
        
        Sort.Direction sortDirection = "asc".equalsIgnoreCase(direction) ? Sort.Direction.ASC : Sort.Direction.DESC;
        PageRequest pageRequest = PageRequest.of(page, size, Sort.by(sortDirection, sort));
        
        Page<PaymentResponse> payments = paymentService.getUserPayments(userId, pageRequest);
        
        return ResponseEntity.ok(new PageResponse<>(payments));
    }
    
    @Operation(summary = "Listar todos os pagamentos", description = "Retorna todos os pagamentos (somente para administradores)")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Consulta realizada com sucesso",
                content = @Content(schema = @Schema(implementation = PageResponse.class))),
        @ApiResponse(responseCode = "403", description = "Sem permissão para listar pagamentos")
    })
    @GetMapping("/admin/payments")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<PageResponse<PaymentResponse>> getAllPayments(
            @RequestParam(defaultValue = "0") @Parameter(description = "Número da página") int page,
            @RequestParam(defaultValue = "10") @Parameter(description = "Itens por página") int size,
            @RequestParam(defaultValue = "createdAt") @Parameter(description = "Campo para ordenação") String sort,
            @RequestParam(defaultValue = "desc") @Parameter(description = "Direção da ordenação (asc/desc)") String direction) {
        
        Sort.Direction sortDirection = "asc".equalsIgnoreCase(direction) ? Sort.Direction.ASC : Sort.Direction.DESC;
        PageRequest pageRequest = PageRequest.of(page, size, Sort.by(sortDirection, sort));
        
        Page<PaymentResponse> payments = paymentService.getAllPayments(pageRequest);
        
        return ResponseEntity.ok(new PageResponse<>(payments));
    }
    
    @Operation(summary = "Webhook de pagamento", description = "Endpoint para receber callbacks de provedores de pagamento")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Webhook processado com sucesso"),
        @ApiResponse(responseCode = "400", description = "Dados do webhook inválidos"),
        @ApiResponse(responseCode = "404", description = "Provedor não encontrado")
    })
    @PostMapping("/webhooks/payment/{provider}")
    public ResponseEntity<String> paymentWebhook(
            @PathVariable("provider") @Parameter(description = "Nome do provedor (stripe, paypal, etc.)") String provider,
            @RequestBody String payload) {
        
        String paymentId = paymentService.processPaymentWebhook(provider, payload);
        
        if (paymentId == null) {
            return ResponseEntity.ok("Webhook processado, mas pagamento não encontrado");
        }
        
        return ResponseEntity.ok("Webhook processado com sucesso para pagamento " + paymentId);
    }
}