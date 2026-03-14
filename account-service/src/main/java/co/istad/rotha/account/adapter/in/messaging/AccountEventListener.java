package co.istad.rotha.account.adapter.in.messaging;

import co.istad.rotha.account.application.mapper.AccountApplicationMapper;
import co.istad.rotha.account.application.port.output.AccountRepositoryPort;
import co.istad.rotha.account.adapter.out.persistence.repository.AccountJpaRepository;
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
public class AccountEventListener {

    private final AccountJpaRepository accountJpaRepository;
    private final AccountApplicationMapper accountApplicationMapper;

    @EventHandler
    public void on(AccountCreatedEvent event) {
        log.info("Projecting AccountCreatedEvent for accountId: {}", event.accountId());
        var entity = accountApplicationMapper.accountCreatedEventToAccountEntity(event);
        accountJpaRepository.save(entity);
        log.info("Account saved to database: {}", entity.getAccountId());
    }

    @EventHandler
    public void on(MoneyDepositedEvent event) {
        log.info("Projecting MoneyDepositedEvent for accountId: {}", event.accountId());
        accountJpaRepository.findById(event.accountId().value()).ifPresent(account -> {
            account.setBalance(event.newBalance().amount());
            account.setUpdatedAt(ZonedDateTime.now());
            accountJpaRepository.save(account);
        });
    }

    @EventHandler
    public void on(MoneyWithdrawnEvent event) {
        log.info("Projecting MoneyWithdrawnEvent for accountId: {}", event.accountId());
        accountJpaRepository.findById(event.accountId().value()).ifPresent(account -> {
            account.setBalance(event.newBalance().amount());
            account.setUpdatedAt(ZonedDateTime.now());
            accountJpaRepository.save(account);
        });
    }

    @EventHandler
    public void on(AccountFrozenEvent event) {
        log.info("Projecting AccountFrozenEvent for accountId: {}", event.accountId());
        accountJpaRepository.findById(event.accountId().value()).ifPresent(account -> {
            account.setAccountStatus(event.newStatus());
            account.setUpdatedAt(ZonedDateTime.now());
            accountJpaRepository.save(account);
        });
    }
}