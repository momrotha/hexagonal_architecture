package co.istad.rotha.account.application.port.input;

import co.istad.rotha.account.application.dto.create.CreateAccountRequest;
import co.istad.rotha.account.application.dto.create.CreateAccountResponse;
import co.istad.rotha.account.application.dto.update.*;
import reactor.core.publisher.Mono;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

public interface AccountCommandUseCase {
    Mono<CreateAccountResponse> createAccount(CreateAccountRequest request);
    CompletableFuture<TransactionResponse> deposit(UUID accountId, DepositMoneyRequest request);
    CompletableFuture<TransactionResponse> withdraw(UUID accountId, WithdrawMoneyRequest request);
    CompletableFuture<String> freezeAccount(UUID accountId, FreezeAccountRequest request);
}