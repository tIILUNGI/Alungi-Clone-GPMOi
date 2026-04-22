package com.example.portal.membership.service.impl;

import com.example.portal.common.dto.PageResponse;
import com.example.portal.exception.BadRequestException;
import com.example.portal.exception.NotFoundException;
import com.example.portal.membership.Membership;
import com.example.portal.membership.MembershipStatus;
import com.example.portal.membership.MembershipType;
import com.example.portal.membership.dto.MembershipDtos.*;
import com.example.portal.membership.repository.MembershipRepository;
import com.example.portal.membership.service.MembershipService;
import com.example.portal.notification.NotificationService;
import com.example.portal.notification.NotificationType;
import com.example.portal.user.User;
import com.example.portal.user.UserRole;
import com.example.portal.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.Duration;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.List;

/**
 * Implementação do serviço de gerenciamento de memberships
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class MembershipServiceImpl implements MembershipService {

    private final MembershipRepository membershipRepository;
    private final UserRepository userRepository;
    private final NotificationService notificationService;

    // Preços fixos dos planos
    private static final BigDecimal INDIVIDUAL_PRICE = new BigDecimal("120.00");
    private static final BigDecimal CORPORATE_PRICE = new BigDecimal("950.00");
    private static final String DEFAULT_CURRENCY = "USD";

    @Override
    @Transactional(readOnly = true)
    public MyMembershipResponse getMyMembership(String userId) {
        log.info("Fetching membership status for user {}", userId);

        // Verifica membership ativo
        var activeMembership = membershipRepository.findActiveByUserId(userId, Instant.now());
        if (activeMembership.isPresent()) {
            return MyMembershipResponse.builder()
                    .isMember(true)
                    .membershipType(activeMembership.get().getType())
                    .membershipStatus(MembershipStatus.ACTIVE)
                    .currentMembership(mapToResponse(activeMembership.get()))
                    .hasPendingRequest(false)
                    .build();
        }

        // Verifica membership pendente
        var pendingMembership = membershipRepository.findPendingByUserId(userId);
        if (pendingMembership.isPresent()) {
            return MyMembershipResponse.builder()
                    .isMember(false)
                    .membershipType(pendingMembership.get().getType())
                    .membershipStatus(MembershipStatus.PENDING)
                    .currentMembership(mapToResponse(pendingMembership.get()))
                    .hasPendingRequest(true)
                    .build();
        }

        // Não é membro
        return MyMembershipResponse.builder()
                .isMember(false)
                .membershipType(MembershipType.NONE)
                .membershipStatus(null)
                .currentMembership(null)
                .hasPendingRequest(false)
                .build();
    }

    @Override
    @Transactional
    public MembershipResponse requestMembership(String userId, MembershipRequest request) {
        log.info("User {} requesting membership type {}", userId, request.getType());

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new NotFoundException("User not found"));

        // Validações
        if (request.getType() == MembershipType.NONE) {
            throw new BadRequestException("Cannot request NONE membership type");
        }

        if (request.getType() == MembershipType.CORPORATE && 
            (request.getCompanyName() == null || request.getCompanyName().isBlank())) {
            throw new BadRequestException("Company name is required for Corporate membership");
        }

        // Verifica se já tem membership ativo ou pendente
        if (membershipRepository.hasActiveOrPendingMembership(userId)) {
            throw new BadRequestException("You already have an active or pending membership");
        }

        BigDecimal price = request.getType() == MembershipType.INDIVIDUAL ? INDIVIDUAL_PRICE : CORPORATE_PRICE;

        Membership membership = Membership.builder()
                .user(user)
                .type(request.getType())
                .status(MembershipStatus.PENDING)
                .price(price)
                .currency(DEFAULT_CURRENCY)
                .companyName(request.getType() == MembershipType.CORPORATE ? request.getCompanyName() : null)
                .build();

        membership = membershipRepository.save(membership);

        log.info("Membership request created: {} for user {}", membership.getId(), userId);

        // Notificar o usuário
        notificationService.sendNotification(
                userId,
                "Membership Request Submitted",
                "Your " + request.getType().name().toLowerCase() + " membership request has been submitted. " +
                        "Please make the payment of " + price + " " + DEFAULT_CURRENCY + " and send the proof to the responsible area. " +
                        "Your membership will be activated after payment confirmation.",
                NotificationType.INFO,
                "/app/membership",
                "View Membership",
                "MEMBERSHIP",
                membership.getId()
        );

        // Notificar administradores
        notifyAdministratorsNewRequest(user, membership);

        return mapToResponse(membership);
    }

    @Override
    @Transactional
    public MembershipResponse cancelMembershipRequest(String userId) {
        log.info("User {} cancelling pending membership request", userId);

        Membership membership = membershipRepository.findPendingByUserId(userId)
                .orElseThrow(() -> new NotFoundException("No pending membership request found"));

        membership.setStatus(MembershipStatus.CANCELLED);
        membership = membershipRepository.save(membership);

        log.info("Membership request {} cancelled", membership.getId());

        return mapToResponse(membership);
    }

    @Override
    public List<MembershipPlanResponse> getAvailablePlans() {
        return List.of(
                MembershipPlanResponse.builder()
                        .type(MembershipType.INDIVIDUAL)
                        .name("Individual Membership")
                        .description("Designed for professionals seeking certifications, ongoing learning, and a global professional identity.")
                        .price(INDIVIDUAL_PRICE)
                        .currency(DEFAULT_CURRENCY)
                        .period("year")
                        .benefits(List.of(
                                "Access whitepapers, case studies, and global benchmark surveys",
                                "Unlock reduced pricing for all GPMOi certifications",
                                "Join regional chapters, global conferences, and online forums",
                                "Earn a verifiable digital badge showcasing your membership",
                                "Digital badge highlighting member status",
                                "Access to mentoring and job boards"
                        ))
                        .build(),
                MembershipPlanResponse.builder()
                        .type(MembershipType.CORPORATE)
                        .name("Corporate Membership")
                        .description("Tailored for organizations aiming to certify and develop PMO teams with a scalable governance model.")
                        .price(CORPORATE_PRICE)
                        .currency(DEFAULT_CURRENCY)
                        .period("year")
                        .benefits(List.of(
                                "Access whitepapers, case studies, and global benchmark surveys",
                                "Unlock reduced pricing for all GPMOi certifications",
                                "Join regional chapters, global conferences, and online forums",
                                "Earn a verifiable digital badge showcasing your membership",
                                "10 transferable individual memberships",
                                "Corporate logo featured as a partner member",
                                "Access to group training rates and maturity tools"
                        ))
                        .build()
        );
    }

    // ===== Admin operations =====

    @Override
    @Transactional(readOnly = true)
    public MembershipResponse getMembershipById(String membershipId) {
        Membership membership = membershipRepository.findById(membershipId)
                .orElseThrow(() -> new NotFoundException("Membership not found"));
        return mapToResponse(membership);
    }

    @Override
    @Transactional
    public MembershipResponse processMembershipAction(String membershipId, String adminUserId, MembershipAdminAction action) {
        log.info("Admin {} processing action {} on membership {}", adminUserId, action.getAction(), membershipId);

        Membership membership = membershipRepository.findById(membershipId)
                .orElseThrow(() -> new NotFoundException("Membership not found"));

        if (membership.getStatus() != MembershipStatus.PENDING) {
            throw new BadRequestException("Only pending memberships can be approved or rejected");
        }

        if (action.getAction() == AdminAction.APPROVE) {
            // Aprovar membership
            Instant now = Instant.now();
            membership.setStatus(MembershipStatus.ACTIVE);
            membership.setStartDate(now);
            membership.setEndDate(now.plus(365, ChronoUnit.DAYS));
            membership.setApprovedBy(adminUserId);
            membership.setApprovedAt(now);

            // Atualizar o tipo de membership no user
            User user = membership.getUser();
            user.setMembershipType(membership.getType());
            userRepository.save(user);

            // Notificar o usuário
            notificationService.sendNotification(
                    membership.getUser().getId(),
                    "Membership Approved!",
                    "Your " + membership.getType().name().toLowerCase() + " membership has been activated. " +
                            "Welcome to GPMOi! You now have access to all member benefits.",
                    NotificationType.SUCCESS,
                    "/app/membership",
                    "View Membership",
                    "MEMBERSHIP",
                    membership.getId()
            );

            log.info("Membership {} approved by admin {}", membershipId, adminUserId);

        } else if (action.getAction() == AdminAction.REJECT) {
            if (action.getRejectionReason() == null || action.getRejectionReason().isBlank()) {
                throw new BadRequestException("Rejection reason is required");
            }

            membership.setStatus(MembershipStatus.REJECTED);
            membership.setRejectionReason(action.getRejectionReason());

            // Notificar o usuário
            notificationService.sendNotification(
                    membership.getUser().getId(),
                    "Membership Request Rejected",
                    "Your membership request has been rejected. Reason: " + action.getRejectionReason(),
                    NotificationType.WARNING,
                    "/app/membership",
                    "View Details",
                    "MEMBERSHIP",
                    membership.getId()
            );

            log.info("Membership {} rejected by admin {}", membershipId, adminUserId);
        }

        membership = membershipRepository.save(membership);
        return mapToResponse(membership);
    }

    @Override
    @Transactional(readOnly = true)
    public PageResponse<MembershipSummaryResponse> getAllMemberships(String search, String status, Pageable pageable) {
        Page<Membership> page;

        MembershipStatus statusFilter = null;
        if (status != null && !status.isBlank()) {
            try {
                statusFilter = MembershipStatus.valueOf(status.toUpperCase());
            } catch (IllegalArgumentException e) {
                // Ignora status inválido
            }
        }

        if (search != null && !search.isBlank() && statusFilter != null) {
            page = membershipRepository.searchMembershipsByStatus(search, statusFilter, pageable);
        } else if (search != null && !search.isBlank()) {
            page = membershipRepository.searchMemberships(search, pageable);
        } else if (statusFilter != null) {
            page = membershipRepository.findByStatus(statusFilter, pageable);
        } else {
            page = membershipRepository.findAll(pageable);
        }

        List<MembershipSummaryResponse> content = page.getContent().stream()
                .map(this::mapToSummaryResponse)
                .toList();

        return PageResponse.<MembershipSummaryResponse>builder()
                .content(content)
                .number(page.getNumber())
                .size(page.getSize())
                .totalElements(page.getTotalElements())
                .totalPages(page.getTotalPages())
                .isFirst(page.isFirst())
                .isLast(page.isLast())
                .build();
    }

    @Override
    @Transactional(readOnly = true)
    public MembershipStatsResponse getMembershipStats() {
        var activeAndPending = List.of(MembershipStatus.ACTIVE, MembershipStatus.PENDING);
        return MembershipStatsResponse.builder()
                .totalMembers(membershipRepository.countByStatus(MembershipStatus.ACTIVE))
                .activeMembers(membershipRepository.countByStatus(MembershipStatus.ACTIVE))
                .pendingMembers(membershipRepository.countByStatus(MembershipStatus.PENDING))
                .individualMembers(membershipRepository.countByTypeAndStatusIn(MembershipType.INDIVIDUAL, activeAndPending))
                .corporateMembers(membershipRepository.countByTypeAndStatusIn(MembershipType.CORPORATE, activeAndPending))
                .expiredMembers(membershipRepository.countByStatus(MembershipStatus.EXPIRED))
                .build();
    }

    @Override
    @Transactional
    public int expireOverdueMemberships() {
        List<Membership> expired = membershipRepository.findExpiredMemberships(Instant.now());
        int count = 0;
        for (Membership m : expired) {
            m.setStatus(MembershipStatus.EXPIRED);

            // Resetar o tipo no user
            User user = m.getUser();
            // Verificar se não tem outro membership ativo
            var otherActive = membershipRepository.findActiveByUserId(user.getId(), Instant.now());
            if (otherActive.isEmpty()) {
                user.setMembershipType(MembershipType.NONE);
                userRepository.save(user);
            }

            membershipRepository.save(m);

            // Notificar o usuário
            notificationService.sendNotification(
                    user.getId(),
                    "Membership Expired",
                    "Your " + m.getType().name().toLowerCase() + " membership has expired. " +
                            "Renew your membership to continue enjoying member benefits.",
                    NotificationType.WARNING,
                    "/app/membership",
                    "Renew Membership",
                    "MEMBERSHIP",
                    m.getId()
            );

            count++;
        }
        if (count > 0) {
            log.info("Expired {} memberships", count);
        }
        return count;
    }

    // ===== Mappers =====

    private MembershipResponse mapToResponse(Membership membership) {
        Long daysRemaining = null;
        boolean expired = false;

        if (membership.getEndDate() != null) {
            long days = Duration.between(Instant.now(), membership.getEndDate()).toDays();
            daysRemaining = Math.max(0, days);
            expired = days < 0;
        }

        return MembershipResponse.builder()
                .id(membership.getId())
                .userId(membership.getUser().getId())
                .userName(membership.getUser().getName())
                .userEmail(membership.getUser().getEmail())
                .type(membership.getType())
                .status(membership.getStatus())
                .price(membership.getPrice())
                .currency(membership.getCurrency())
                .startDate(membership.getStartDate())
                .endDate(membership.getEndDate())
                .companyName(membership.getCompanyName())
                .companyLogoUrl(membership.getCompanyLogoUrl())
                .rejectionReason(membership.getRejectionReason())
                .approvedBy(membership.getApprovedBy())
                .approvedAt(membership.getApprovedAt())
                .createdAt(membership.getCreatedAt())
                .updatedAt(membership.getUpdatedAt())
                .daysRemaining(daysRemaining)
                .expired(expired)
                .build();
    }

    private MembershipSummaryResponse mapToSummaryResponse(Membership membership) {
        Long daysRemaining = null;
        if (membership.getEndDate() != null) {
            long days = Duration.between(Instant.now(), membership.getEndDate()).toDays();
            daysRemaining = Math.max(0, days);
        }

        return MembershipSummaryResponse.builder()
                .id(membership.getId())
                .userId(membership.getUser().getId())
                .userName(membership.getUser().getName())
                .userEmail(membership.getUser().getEmail())
                .type(membership.getType())
                .status(membership.getStatus())
                .price(membership.getPrice())
                .currency(membership.getCurrency())
                .startDate(membership.getStartDate())
                .endDate(membership.getEndDate())
                .companyName(membership.getCompanyName())
                .createdAt(membership.getCreatedAt())
                .daysRemaining(daysRemaining)
                .build();
    }

    /**
     * Notifica todos os administradores sobre uma nova solicitação de membership
     */
    private void notifyAdministratorsNewRequest(User user, Membership membership) {
        List<User> admins = userRepository.findByRoleAndDeletedFalse(UserRole.ADMIN);
        if (admins.isEmpty()) {
            log.warn("No admins found to notify about new membership request {}", membership.getId());
            return;
        }

        String typeName = membership.getType().name().toLowerCase();
        String title = "New Membership Request - " + user.getName();
        String content = "A new " + typeName + " membership request was submitted by " + user.getName() +
                " (" + user.getEmail() + "). " +
                "Plan: " + membership.getType().name() + " — Price: " + membership.getPrice() + " " + membership.getCurrency() + ". " +
                (membership.getCompanyName() != null ? "Company: " + membership.getCompanyName() + ". " : "") +
                "Please review and take action.";

        admins.forEach(admin -> notificationService.sendNotification(
                admin.getId(),
                title,
                content,
                NotificationType.INFO,
                "/admin/memberships",
                "Review Request",
                "MEMBERSHIP",
                membership.getId()
        ));

        log.info("Notified {} admins about new membership request {}", admins.size(), membership.getId());
    }
}
