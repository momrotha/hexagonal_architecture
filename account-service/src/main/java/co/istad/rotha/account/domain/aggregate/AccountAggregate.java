package co.istad.rotha.account.domain.aggregate;

import co.istad.rotha.account.domain.command.CreateAccountCommand;
import co.istad.rotha.account.domain.command.DepositMoneyCommand;
import co.istad.rotha.account.domain.command.FreezeAccountCommand;
import co.istad.rotha.account.domain.command.WithdrawMoneyCommand;
import co.istad.rotha.common.domain.event.AccountCreatedEvent;
import co.istad.rotha.account.domain.event.AccountFrozenEvent;
import co.istad.rotha.account.domain.event.MoneyDepositedEvent;
import co.istad.rotha.account.domain.event.MoneyWithdrawnEvent;
import co.istad.rotha.common.domain.valueobject.BranchId;
import co.istad.rotha.common.domain.valueobject.Money;
import co.istad.rotha.common.domain.valueobject.AccountId;
import co.istad.rotha.common.domain.valueobject.AccountStatus;
import co.istad.rotha.common.domain.valueobject.AccountTypeCode;
import co.istad.rotha.common.domain.valueobject.CustomerId;
import lombok.extern.slf4j.Slf4j;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

import java.time.ZonedDateTime;

@Aggregate
@Slf4j
public class AccountAggregate {

    @AggregateIdentifier
    private AccountId accountId;
    private String accountNumber;
    private String accountHolder;
    private CustomerId customerId;
    private AccountTypeCode accountTypeCode;
    private BranchId branchId;
    private Money balance;
    private AccountStatus status;
    private ZonedDateTime createdAt;
    private String createdBy;
    private ZonedDateTime updatedAt;
    private String updatedBy;

    protected AccountAggregate() {}

    @CommandHandler
    public AccountAggregate(CreateAccountCommand command) {
        log.info("Handling CreateAccountCommand for accountId: {}", command.accountId());

        AggregateLifecycle.apply(AccountCreatedEvent.builder()
                .accountId(command.accountId())
                .accountNumber(command.accountNumber())
                .accountHolder(command.accountHolder())
                .customerId(command.customerId())
                .accountTypeCode(command.accountTypeCode())
                // .branchId(command.branchId())          // uncomment when ready
                // .initialBalance(command.initialBalance()) // uncomment when ready
                .createdAt(command.createdAt())
                .createdBy(command.createdBy())
                .accountStatus(AccountStatus.ACTIVE)
                .build());
    }

    @CommandHandler
    public void handle(DepositMoneyCommand command) {
        log.info("Handling DepositMoneyCommand for accountId: {}", command.accountId());

        if (status != AccountStatus.ACTIVE) {
            throw new IllegalStateException("Cannot deposit to a non-active account");
        }

        Money newBalance = balance.add(command.amount());

        AggregateLifecycle.apply(MoneyDepositedEvent.builder()
                .accountId(command.accountId())
                .customerId(customerId)
                .transactionId(command.transactionId())
                .amount(command.amount())
                .newBalance(newBalance)
                .remark(command.remark())
                .createdAt(ZonedDateTime.now())
                .build());
    }

    @CommandHandler
    public void handle(WithdrawMoneyCommand command) {
        log.info("Handling WithdrawMoneyCommand for accountId: {}", command.accountId());

        if (status != AccountStatus.ACTIVE) {
            throw new IllegalStateException("Cannot withdraw from a non-active account");
        }

        if (!balance.isGreaterThanOrEqualTo(command.amount())) {
            throw new IllegalStateException("Insufficient balance");
        }

        Money newBalance = balance.subtract(command.amount());

        AggregateLifecycle.apply(MoneyWithdrawnEvent.builder()
                .accountId(command.accountId())
                .customerId(customerId)
                .transactionId(command.transactionId())
                .amount(command.amount())
                .newBalance(newBalance)
                .remark(command.remark())
                .createdAt(ZonedDateTime.now())
                .build());
    }

    @CommandHandler
    public void handle(FreezeAccountCommand command) {
        log.info("Handling FreezeAccountCommand for accountId: {}", command.accountId());

        if (status == AccountStatus.FREEZE) {
            throw new IllegalStateException("Account is already frozen");
        }

        AggregateLifecycle.apply(AccountFrozenEvent.builder()
                .accountId(command.accountId())
                .customerId(customerId)
                .previousStatus(status)
                .newStatus(AccountStatus.FREEZE)
                .reason(command.remark())
                .requestedBy(command.requestedBy())
                .createdAt(ZonedDateTime.now())
                .build());
    }

    @EventSourcingHandler
    public void on(AccountCreatedEvent event) {
        this.accountId = event.accountId();
        this.accountNumber = event.accountNumber();
        this.accountHolder = event.accountHolder();
        this.customerId = event.customerId();
        this.accountTypeCode = event.accountTypeCode();
        // this.branchId = event.branchId();       // uncomment when ready
        // this.balance = event.initialBalance();  // uncomment when ready
        this.status = AccountStatus.ACTIVE;
        this.createdAt = event.createdAt();
        this.createdBy = event.createdBy();
    }

    @EventSourcingHandler
    public void on(MoneyDepositedEvent event) {
        this.balance = event.newBalance();
        this.updatedAt = event.createdAt();
    }

    @EventSourcingHandler
    public void on(MoneyWithdrawnEvent event) {
        this.balance = event.newBalance();
        this.updatedAt = event.createdAt();
    }

    @EventSourcingHandler
    public void on(AccountFrozenEvent event) {
        this.status = event.newStatus();
        this.updatedAt = event.createdAt();
    }
}