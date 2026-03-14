package co.istad.rotha.customer.application.dto.update;

import jakarta.validation.constraints.NotBlank;

public record ChangePhoneNumberResuest(
        @NotBlank
        String phoneNumber
) {
}
