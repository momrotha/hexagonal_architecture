package co.istad.rotha.account.application.service;

import co.istad.rotha.account.adapter.out.external.CustomerServiceClient;
import co.istad.rotha.account.adapter.out.external.dto.CustomerVerificationResponse;
import co.istad.rotha.account.application.dto.create.CreateAccountRequest;
import co.istad.rotha.account.application.dto.create.CreateAccountResponse;
import co.istad.rotha.account.application.dto.update.*;
import co.istad.rotha.account.application.port.input.AccountCommandUseCase;
import co.istad.rotha.account.domain.command.*;
import co.istad.rotha.account.domain.valueobject.TransactionId;
import co.istad.rotha.common.domain.valueobject.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.math.BigDecimal;
import java.time.ZonedDateTime;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@Service
@RequiredArgsConstructor
@Slf4j
public class AccountCommandService implements AccountCommandUseCase {

    private final CommandGateway commandGateway;
    private final CustomerServiceClient customerServiceClient;

    @Override
    public Mono<CreateAccountResponse> createAccount(CreateAccountRequest request) {
        log.info("Creating account for customerId: {}", request.customerId());

        return customerServiceClient.verifyCustomer(request.customerId())
                .flatMap(customer -> {
                    if (!customer.isEligibleForAccount()) {
                        return Mono.error(new IllegalStateException(
                                "Customer is not eligible to open an account. Status: " + customer.status()));
                    }
                    log.info("Customer verified and eligible. Dispatching CreateAccountCommand.");
                    return dispatchCreateAccountCommand(request, customer);
                });
    }

    private Mono<CreateAccountResponse> dispatchCreateAccountCommand(
            CreateAccountRequest request, CustomerVerificationResponse customer) {

        AccountId accountId = AccountId.generate();
        String accountNumber = generateAccountNumber();

        // Build Money from request — Money(BigDecimal amount, java.util.Currency currency)
        Money initialBalance = Money.of(
                request.initialBalance(),
                java.util.Currency.getInstance(request.currency())  // "USD" → Currency
        );

        CreateAccountCommand command = CreateAccountCommand.builder()
                .accountId(accountId)
                .accountNumber(accountNumber)
                .accountHolder(request.accountHolder())
                .customerId(CustomerId.of(request.customerId()))
                .accountTypeCode(AccountTypeCode.valueOf(request.accountTypeCode()))
                .branchId(BranchId.of(request.branchId()))
                .initialBalance(initialBalance)
                .createdAt(ZonedDateTime.now())
                .createdBy(request.accountHolder())
                .build();

        return Mono.fromFuture(commandGateway.<Void>send(command))
                .thenReturn(new CreateAccountResponse(
                        accountId.value(),
                        accountNumber,
                        "Account created successfully"
                ));
    }

    @Override
    public CompletableFuture<TransactionResponse> deposit(UUID accountId, DepositMoneyRequest request) {
        String currencyStr = request.currency() != null ? request.currency() : "USD";
        TransactionId transactionId = TransactionId.generate();

        // Build Money for deposit amount
        Money amount = Money.of(
                request.amount(),
                java.util.Currency.getInstance(currencyStr)
        );

        DepositMoneyCommand command = DepositMoneyCommand.builder()
                .accountId(AccountId.of(accountId))
                .transactionId(transactionId)
                .amount(amount)                         // ← now set correctly
                .remark(request.remark())
                .build();

        return commandGateway.send(command)
                .thenApply(result -> new TransactionResponse(
                        transactionId.value(),
                        accountId,
                        request.amount(),
                        null,
                        currencyStr,
                        request.remark(),
                        "Deposit successful"
                ));
    }

    @Override
    public CompletableFuture<TransactionResponse> withdraw(UUID accountId, WithdrawMoneyRequest request) {
        String currencyStr = request.currency() != null ? request.currency() : "USD";
        TransactionId transactionId = TransactionId.generate();

        // Build Money for withdraw amount
        Money amount = Money.of(
                request.amount(),
                java.util.Currency.getInstance(currencyStr)
        );

        WithdrawMoneyCommand command = WithdrawMoneyCommand.builder()
                .accountId(AccountId.of(accountId))
                .transactionId(transactionId)
                .amount(amount)                         // ← now set correctly
                .remark(request.remark())
                .build();

        return commandGateway.send(command)
                .thenApply(result -> new TransactionResponse(
                        transactionId.value(),
                        accountId,
                        request.amount(),
                        null,
                        currencyStr,
                        request.remark(),
                        "Withdrawal successful"
                ));
    }

    @Override
    public CompletableFuture<String> freezeAccount(UUID accountId, FreezeAccountRequest request) {
        FreezeAccountCommand command = FreezeAccountCommand.builder()
                .accountId(AccountId.of(accountId))
                .remark(request.remark())
                .requestedBy(request.requestedBy())
                .build();

        return commandGateway.send(command)
                .thenApply(result -> "Account frozen successfully");
    }

    private String generateAccountNumber() {
        return "ACC" + System.currentTimeMillis();
    }
}