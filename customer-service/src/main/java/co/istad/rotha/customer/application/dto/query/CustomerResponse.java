package co.istad.rotha.customer.application.dto.query;

import co.istad.rotha.common.domain.valueobject.CustomerSegmentId;
import co.istad.rotha.customer.domain.valueobject.*;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;
import java.util.UUID;

public record CustomerResponse(
        UUID customerId,
        @NotNull
        CustomerName name,
        @NotNull
        CustomerEmail email,
        @NotNull
        LocalDate dob,
        @NotNull
        CustomerGender gender,
        @NotNull
        Kyc kyc,
        @NotNull
        Address address,
        @NotNull
        Contact contact,
        @NotNull
        String phoneNumber,
        @NotNull
        CustomerSegmentResponse customerSegment
) {
}
