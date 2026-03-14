package co.rotha.account_query_service.dataaccess.adapter;


import co.rotha.account_query_service.applicationService.ports.output.repository.AccountQueryRepository;
import co.rotha.account_query_service.dataaccess.entity.AccountEntity;
import co.rotha.account_query_service.dataaccess.mapper.AccountDataAccessMapper;
import co.rotha.account_query_service.dataaccess.repository.AccountQueryReactiveRepository;
import co.rotha.account_query_service.domain.entity.Account;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Mono;

import java.util.UUID;

@Repository
@RequiredArgsConstructor
public class AccountQueryRepositoryImpl implements AccountQueryRepository {

    private final AccountQueryReactiveRepository accountQueryReactiveRepository;
    private final AccountDataAccessMapper accountDataAccessMapper;

    @Override
    public Mono<Account> save(Account account) {

        AccountEntity accountEntity = accountDataAccessMapper.accountToAccountEntity(account);


        return accountQueryReactiveRepository
                .save(accountEntity)
                .map(accountDataAccessMapper::accountEntityToAccount);
    }

    @Override
    public Mono<Account> findById(UUID id) {
        return accountQueryReactiveRepository.findById(id)
                .map(accountDataAccessMapper::accountEntityToAccount);
    }
}
