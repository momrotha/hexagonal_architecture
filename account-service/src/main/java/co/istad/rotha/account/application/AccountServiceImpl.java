package co.istad.rotha.account.application;

import co.istad.rotha.account.acl.CustomerServiceClient;
import co.istad.rotha.account.acl.dto.CustomerVerificationResponse;
import co.istad.rotha.account.application.dto.create.CreateAccountRequest;
import co.istad.rotha.account.application.dto.create.CreateAccountResponse;
import co.istad.rotha.account.application.dto.update.DepositMoneyRequest;
import co.istad.rotha.account.application.dto.update.FreezeAccountRequest;
import co.istad.rotha.account.application.dto.update.TransactionResponse;
import co.istad.rotha.account.application.dto.update.WithdrawMoneyRequest;
import co.istad.rotha.account.domain.command.CreateAccountCommand;
import co.istad.rotha.account.domain.command.DepositMoneyCommand;
import co.istad.rotha.account.domain.command.FreezeAccountCommand;
import co.istad.rotha.account.domain.command.WithdrawMoneyCommand;
import co.istad.rotha.common.domain.valueobject.BranchId;
import co.istad.rotha.account.domain.valueobject.Currency;
import co.istad.rotha.common.domain.valueobject.Money;
import co.istad.rotha.account.domain.valueobject.TransactionId;
import co.istad.rotha.common.domain.valueobject.AccountId;       // ✅ common
import co.istad.rotha.common.domain.valueobject.AccountTypeCode;
import co.istad.rotha.common.domain.valueobject.CustomerId;      // ✅ common
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@Service
@RequiredArgsConstructor
@Slf4j
public class AccountServiceImpl implements AccountService {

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
                    log.info("ACL: Customer verified and eligible. Dispatching CreateAccountCommand.");
                    return dispatchCreateAccountCommand(request, customer);
                });
    }

    private Mono<CreateAccountResponse> dispatchCreateAccountCommand(
            CreateAccountRequest request, CustomerVerificationResponse customer) {

        AccountId accountId = AccountId.generate();  // ✅ common.AccountId
        String accountNumber = generateAccountNumber();

        CreateAccountCommand command = CreateAccountCommand.builder()
                .accountId(accountId)                // ✅ common.AccountId
                .accountNumber(accountNumber)
                .accountHolder(request.accountHolder())
                .customerId(CustomerId.of(request.customerId()))  // ✅ common.CustomerId
                .accountTypeCode(AccountTypeCode.valueOf(request.accountTypeCode()))
                .branchId(BranchId.of(request.branchId()))

                .createdAt(java.time.ZonedDateTime.now())
                .createdBy(request.accountHolder())  // or from security context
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

        DepositMoneyCommand command = DepositMoneyCommand.builder()
                .accountId(AccountId.of(accountId))  // ✅ common.AccountId
                .transactionId(transactionId)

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

        WithdrawMoneyCommand command = WithdrawMoneyCommand.builder()
                .accountId(AccountId.of(accountId))  // ✅ common.AccountId
                .transactionId(transactionId)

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
                .accountId(AccountId.of(accountId))  // ✅ common.AccountId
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