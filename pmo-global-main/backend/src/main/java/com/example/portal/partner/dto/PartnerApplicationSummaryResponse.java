package com.example.portal.partner.dto;

import com.example.portal.partner.PartnershipCategory;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.Instant;

@Schema(name = "PartnerApplicationSummaryResponse", description = "Summary view of partner applications")
public record PartnerApplicationSummaryResponse(
        String id,
        String legalOrganizationName,
        String tradingName,
        String countryOfRegistration,
        PartnershipCategory partnershipCategory,
        String primaryContactName,
        String primaryContactEmail,
        String primaryContactPhone,
        Instant submittedAt
) {
}
