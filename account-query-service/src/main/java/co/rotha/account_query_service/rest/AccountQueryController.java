package co.rotha.account_query_service.rest;


import co.rotha.account_query_service.applicationService.dto.AccountQueryResponse;
import co.rotha.account_query_service.applicationService.ports.input.service.AccountQueryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

import java.util.UUID;

@RestController
@RequestMapping("/api/accounts")
@RequiredArgsConstructor
public class AccountQueryController {

    private final AccountQueryService accountQueryService;

    @GetMapping
    Mono<AccountQueryResponse> getAccountById(@PathVariable UUID accountId){
        return accountQueryService.getByAccountId(accountId);
    }
}
