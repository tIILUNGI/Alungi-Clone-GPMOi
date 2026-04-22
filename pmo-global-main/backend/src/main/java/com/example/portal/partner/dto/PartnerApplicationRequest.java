package com.example.portal.partner.dto;

import com.example.portal.partner.OrganizationType;
import com.example.portal.partner.PartnershipBenefit;
import com.example.portal.partner.PartnershipCategory;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.Set;

@Schema(name = "PartnerApplicationRequest", description = "Payload for submitting a new GPMOi partner application")
public record PartnerApplicationRequest(
        @NotBlank
        @Size(max = 200)
        @Schema(description = "Legal organization name", example = "Global Skills Academy LLC")
        String legalOrganizationName,

        @Size(max = 200)
        @Schema(description = "Trading or brand name", example = "GSA Training")
        String tradingName,

        @NotBlank
        @Size(max = 120)
        @Schema(description = "Country of registration", example = "Portugal")
        String countryOfRegistration,

        @Schema(description = "Year the organization was established", example = "2012")
        Integer yearEstablished,

        @NotNull
        @Schema(description = "Type of organization")
        OrganizationType organizationType,

        @Size(max = 255)
        @Schema(description = "Organization website", example = "https://example.org")
        String website,

        @Size(max = 500)
        @Schema(description = "Headquarters address", example = "Av. Liberdade 100, Lisboa")
        String headquartersAddress,

        @Size(max = 60)
        @Schema(description = "Primary phone number", example = "+351 21 000 0000")
        String phoneNumber,

        @Email
        @Size(max = 180)
        @Schema(description = "General contact email", example = "info@example.org")
        String generalEmailContact,

        @NotBlank
        @Size(max = 150)
        @Schema(description = "Primary contact full name", example = "Ana Marques")
        String primaryContactName,

        @Size(max = 120)
        @Schema(description = "Primary contact title", example = "Director of Training")
        String primaryContactTitle,

        @Size(max = 60)
        @Schema(description = "Direct phone number", example = "+351 91 222 3333")
        String primaryContactPhone,

        @NotBlank
        @Email
        @Size(max = 180)
        @Schema(description = "Primary contact email", example = "ana.marques@example.org")
        String primaryContactEmail,

        @NotNull
        @Schema(description = "Requested partnership category")
        PartnershipCategory partnershipCategory,

        @NotBlank
        @Size(min = 50, max = 4000)
        @Schema(description = "Rationale for partnership", example = "We aim to integrate the GPMO Framework...")
        String partnershipRationale,

        @NotEmpty
        @Schema(description = "Selected partnership benefits")
        Set<PartnershipBenefit> benefits,

        @NotBlank
        @Size(max = 150)
        @Schema(description = "Authorized representative name", example = "Carlos Silva")
        String authorizedRepresentativeName,

        @NotBlank
        @Size(max = 120)
        @Schema(description = "Authorized representative title", example = "CEO")
        String authorizedRepresentativeTitle,

        @Schema(description = "Confirmation that the applicant agrees with the terms")
        @AssertTrue(message = "Terms must be acknowledged")
        boolean acknowledgedTerms
) {
}
