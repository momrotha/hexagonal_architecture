package co.istad.rotha.account.application.listener;

import co.istad.rotha.account.application.mapper.AccountApplicationMapper;
import co.istad.rotha.account.data.entity.AccountEntity;
import co.istad.rotha.account.data.repository.AccountRepository;
import co.istad.rotha.common.domain.event.AccountCreatedEvent;
import co.istad.rotha.account.domain.event.AccountFrozenEvent;
import co.istad.rotha.account.domain.event.MoneyDepositedEvent;
import co.istad.rotha.account.domain.event.MoneyWithdrawnEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.axonframework.eventhandling.EventHandler;
import org.springframework.stereotype.Component;

import java.time.ZonedDateTime;

@Component
@RequiredArgsConstructor
@Slf4j
public class AccountListener {

    private final AccountRepository accountRepository;
    private final AccountApplicationMapper accountApplicationMapper;

    @EventHandler
    public void on(AccountCreatedEvent event) {
        log.info("Projecting AccountCreatedEvent for accountId: {}", event.accountId());
        AccountEntity entity = accountApplicationMapper.accountCreatedEventToAccountEntity(event);
        accountRepository.save(entity);
        log.info("Account saved to database: {}", entity.getAccountId());
    }

    @EventHandler
    public void on(MoneyDepositedEvent event) {
        log.info("Projecting MoneyDepositedEvent for accountId: {}", event.accountId());
        accountRepository.findById(event.accountId().value()).ifPresent(account -> {
            account.setBalance(event.newBalance().amount());
            account.setUpdatedAt(ZonedDateTime.now());
            accountRepository.save(account);
        });
    }

    @EventHandler
    public void on(MoneyWithdrawnEvent event) {
        log.info("Projecting MoneyWithdrawnEvent for accountId: {}", event.accountId());
        accountRepository.findById(event.accountId().value()).ifPresent(account -> {
            account.setBalance(event.newBalance().amount());
            account.setUpdatedAt(ZonedDateTime.now());
            accountRepository.save(account);
        });
    }

    @EventHandler
    public void on(AccountFrozenEvent event) {
        log.info("Projecting AccountFrozenEvent for accountId: {}", event.accountId());
        accountRepository.findById(event.accountId().value()).ifPresent(account -> {
            account.setAccountStatus(event.newStatus()); // ← enum directly, no .name()
            account.setUpdatedAt(ZonedDateTime.now());
            accountRepository.save(account);
        });
    }
}