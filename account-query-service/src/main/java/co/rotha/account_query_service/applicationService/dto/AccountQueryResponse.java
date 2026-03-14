package co.rotha.account_query_service.applicationService.dto;

import java.util.UUID;

public record AccountQueryResponse(
        UUID accountId,
        String accountNo
) {
}
