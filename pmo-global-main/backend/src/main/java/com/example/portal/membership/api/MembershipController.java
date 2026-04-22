package com.example.portal.membership.api;

import com.example.portal.common.dto.PageResponse;
import com.example.portal.membership.dto.MembershipDtos.*;
import com.example.portal.membership.service.MembershipService;
import com.example.portal.security.CurrentUser;
import com.example.portal.security.UserPrincipal;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controlador REST para operações de Membership
 */
@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
@Tag(name = "Membership", description = "Membership management operations")
public class MembershipController {

    private final MembershipService membershipService;

    // ===== User endpoints =====

    @Operation(summary = "Get available membership plans", description = "Returns the list of available membership plans with pricing and benefits")
    @ApiResponse(responseCode = "200", description = "Plans retrieved successfully")
    @GetMapping("/membership/plans")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public ResponseEntity<List<MembershipPlanResponse>> getPlans() {
        return ResponseEntity.ok(membershipService.getAvailablePlans());
    }

    @Operation(summary = "Get my membership status", description = "Returns the current user's membership status")
    @ApiResponse(responseCode = "200", description = "Membership status retrieved")
    @GetMapping("/membership/me")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public ResponseEntity<MyMembershipResponse> getMyMembership(@CurrentUser UserPrincipal principal) {
        return ResponseEntity.ok(membershipService.getMyMembership(principal.getId()));
    }

    @Operation(summary = "Request a membership plan", description = "Submit a request for a membership plan. Status will be PENDING until admin approves.")
    @ApiResponse(responseCode = "201", description = "Membership request created")
    @ApiResponse(responseCode = "400", description = "Invalid request or already has active/pending membership")
    @PostMapping("/membership/request")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public ResponseEntity<MembershipResponse> requestMembership(
            @CurrentUser UserPrincipal principal,
            @Valid @RequestBody MembershipRequest request) {
        MembershipResponse response = membershipService.requestMembership(principal.getId(), request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @Operation(summary = "Cancel pending membership request", description = "Cancel the current user's pending membership request")
    @ApiResponse(responseCode = "200", description = "Request cancelled")
    @ApiResponse(responseCode = "404", description = "No pending request found")
    @PostMapping("/membership/cancel")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public ResponseEntity<MembershipResponse> cancelMembershipRequest(@CurrentUser UserPrincipal principal) {
        return ResponseEntity.ok(membershipService.cancelMembershipRequest(principal.getId()));
    }

    // ===== Admin endpoints =====

    @Operation(summary = "List all memberships", description = "List all membership requests with filtering and pagination (admin only)")
    @ApiResponse(responseCode = "200", description = "Memberships listed")
    @GetMapping("/admin/memberships")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<PageResponse<MembershipSummaryResponse>> getAllMemberships(
            @RequestParam(required = false) @Parameter(description = "Search term") String search,
            @RequestParam(required = false) @Parameter(description = "Filter by status") String status,
            @RequestParam(defaultValue = "0") @Parameter(description = "Page number") int page,
            @RequestParam(defaultValue = "10") @Parameter(description = "Page size") int size,
            @RequestParam(defaultValue = "createdAt") @Parameter(description = "Sort field") String sort,
            @RequestParam(defaultValue = "desc") @Parameter(description = "Sort direction") String direction) {
        
        Sort.Direction sortDirection = "asc".equalsIgnoreCase(direction) ? Sort.Direction.ASC : Sort.Direction.DESC;
        PageRequest pageRequest = PageRequest.of(page, size, Sort.by(sortDirection, sort));
        
        return ResponseEntity.ok(membershipService.getAllMemberships(search, status, pageRequest));
    }

    @Operation(summary = "Get membership details", description = "Get detailed information about a specific membership (admin only)")
    @ApiResponse(responseCode = "200", description = "Membership found")
    @ApiResponse(responseCode = "404", description = "Membership not found")
    @GetMapping("/admin/memberships/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<MembershipResponse> getMembershipById(@PathVariable("id") String membershipId) {
        return ResponseEntity.ok(membershipService.getMembershipById(membershipId));
    }

    @Operation(summary = "Approve or reject membership", description = "Process a membership request - approve or reject (admin only)")
    @ApiResponse(responseCode = "200", description = "Action processed")
    @ApiResponse(responseCode = "400", description = "Invalid action or membership not pending")
    @ApiResponse(responseCode = "404", description = "Membership not found")
    @PostMapping("/admin/memberships/{id}/action")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<MembershipResponse> processMembershipAction(
            @PathVariable("id") String membershipId,
            @CurrentUser UserPrincipal principal,
            @Valid @RequestBody MembershipAdminAction action) {
        return ResponseEntity.ok(membershipService.processMembershipAction(membershipId, principal.getId(), action));
    }

    @Operation(summary = "Get membership statistics", description = "Get aggregated membership statistics (admin only)")
    @ApiResponse(responseCode = "200", description = "Stats retrieved")
    @GetMapping("/admin/memberships/stats")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<MembershipStatsResponse> getMembershipStats() {
        return ResponseEntity.ok(membershipService.getMembershipStats());
    }
}
