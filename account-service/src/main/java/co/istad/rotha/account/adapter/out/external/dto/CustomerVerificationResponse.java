package co.istad.rotha.account.adapter.out.external.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.UUID;

@JsonIgnoreProperties(ignoreUnknown = true)
public record CustomerVerificationResponse(
        UUID customerId,
        String fullName,
        String phoneNumber,
        String status
) {
    public boolean isActive() {
        return status == null || "ACTIVE".equalsIgnoreCase(status);
    }

    public boolean isEligibleForAccount() {
        return isActive();
    }
}