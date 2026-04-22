package com.example.portal.partner.dto;

import com.example.portal.partner.OrganizationType;
import com.example.portal.partner.PartnershipBenefit;
import com.example.portal.partner.PartnershipCategory;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.Instant;
import java.util.Set;

@Schema(name = "PartnerApplicationResponse", description = "Detailed information about a partner application")
public record PartnerApplicationResponse(
        String id,
        String legalOrganizationName,
        String tradingName,
        String countryOfRegistration,
        Integer yearEstablished,
        OrganizationType organizationType,
        String website,
        String headquartersAddress,
        String phoneNumber,
        String generalEmailContact,
        String primaryContactName,
        String primaryContactTitle,
        String primaryContactPhone,
        String primaryContactEmail,
        PartnershipCategory partnershipCategory,
        String partnershipRationale,
        Set<PartnershipBenefit> benefits,
        String authorizedRepresentativeName,
        String authorizedRepresentativeTitle,
        boolean acknowledgedTerms,
        Instant submittedAt,
        Instant updatedAt
) {
}
