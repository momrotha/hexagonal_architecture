package co.istad.rotha.account.application;

import co.istad.rotha.account.application.dto.create.CreateAccountRequest;
import co.istad.rotha.account.application.dto.create.CreateAccountResponse;
import co.istad.rotha.account.application.dto.update.DepositMoneyRequest;
import co.istad.rotha.account.application.dto.update.FreezeAccountRequest;
import co.istad.rotha.account.application.dto.update.TransactionResponse;
import co.istad.rotha.account.application.dto.update.WithdrawMoneyRequest;
import reactor.core.publisher.Mono;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;


public interface AccountService {

    Mono<CreateAccountResponse> createAccount(CreateAccountRequest request);
    CompletableFuture<TransactionResponse> deposit(UUID accountId, DepositMoneyRequest request);
    CompletableFuture<TransactionResponse> withdraw(UUID accountId, WithdrawMoneyRequest request);
    CompletableFuture<String> freezeAccount(UUID accountId, FreezeAccountRequest request);
}
