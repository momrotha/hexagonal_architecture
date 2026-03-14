package co.istad.rotha.account.application.dto.query;

import java.math.BigDecimal;
import java.time.ZonedDateTime;
import java.util.UUID;

public record AccountResponse(
        UUID accountId,
        String accountNumber,
        String accountHolder,
        UUID customerId,
        String accountTypeCode,
        UUID branchId,
        BigDecimal balance,
        String currency,
        String status,
        ZonedDateTime createdAt,
        ZonedDateTime updatedAt
) {}
