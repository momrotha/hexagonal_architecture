package co.rotha.account_query_service.applicationService.ports.output.repository;


import co.rotha.account_query_service.domain.entity.Account;
import reactor.core.publisher.Mono;

import java.util.UUID;

//Output port for data access technology
public interface AccountQueryRepository {

    //save account
    Mono<Account> save(Account account);
    Mono<Account> findById(UUID id);
}
