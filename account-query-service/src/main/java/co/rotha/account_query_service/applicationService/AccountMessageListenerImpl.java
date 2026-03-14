package co.rotha.account_query_service.applicationService;


import co.istad.rotha.common.domain.event.AccountCreatedEvent;
import co.rotha.account_query_service.applicationService.mapper.AccountAppDataMapper;
import co.rotha.account_query_service.applicationService.ports.input.message.listener.AccountMessageListener;
import co.rotha.account_query_service.applicationService.ports.output.repository.AccountQueryRepository;
import co.rotha.account_query_service.domain.entity.Account;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class AccountMessageListenerImpl implements AccountMessageListener {

    private final AccountQueryRepository accountQueryRepository;
    private final AccountAppDataMapper accountAppDataMapper;

    @Override
    public void onAccountCreatedEvent(AccountCreatedEvent accountCreatedEvent) {
        Account account = accountAppDataMapper.accountCreatedEventToAccount(accountCreatedEvent);
        accountQueryRepository.save(account)
                .doOnSuccess(data -> log.info("Saved account successfully: {}", data.getAccountId()))
                .doOnError(error -> log.error("Failed to save account", error))
                .subscribe();
    }
}