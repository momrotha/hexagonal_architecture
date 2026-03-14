package co.istad.rotha.account.application.dto.create;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.util.UUID;

public record CreateAccountRequest(
        @NotBlank
        String accountHolder,
        @NotNull
        UUID customerId,
        @NotNull
        String accountTypeCode,
        @NotNull
        UUID branchId,
        @NotNull
        @DecimalMin(value = "0.0", message = "Initial balance must be non-negative")
        BigDecimal initialBalance,
        @NotBlank
        String currency
) {}
