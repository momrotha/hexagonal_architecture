package co.istad.rotha.account.application.dto.update;

import java.math.BigDecimal;
import java.util.UUID;

public record TransactionResponse(
        UUID transactionId,
        UUID accountId,
        BigDecimal amount,
        BigDecimal newBalance,
        String currency,
        String remark,
        String message
) {}
