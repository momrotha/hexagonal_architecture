package co.rotha.account_query_service.applicationService.ports.input.service;


import co.rotha.account_query_service.applicationService.dto.AccountQueryResponse;
import reactor.core.publisher.Mono;

import java.util.UUID;

//Input port for app service
public interface AccountQueryService {
    Mono<AccountQueryResponse> getByAccountId(UUID accountId);
}
