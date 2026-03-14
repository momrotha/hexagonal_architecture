package co.istad.rotha.account.adapter.in.rest;

import co.istad.rotha.account.application.dto.create.CreateAccountRequest;
import co.istad.rotha.account.application.dto.create.CreateAccountResponse;
import co.istad.rotha.account.application.dto.update.*;
import co.istad.rotha.account.application.port.input.AccountCommandUseCase;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/api/accounts")
@RequiredArgsConstructor
public class AccountController {

    private final AccountCommandUseCase accountCommandUseCase;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Mono<CreateAccountResponse> createAccount(
            @Valid @RequestBody CreateAccountRequest request) {
        return accountCommandUseCase.createAccount(request);
    }

    @PostMapping("/{accountId}/deposit")
    public CompletableFuture<TransactionResponse> deposit(
            @PathVariable UUID accountId,
            @Valid @RequestBody DepositMoneyRequest request) {
        return accountCommandUseCase.deposit(accountId, request);
    }

    @PostMapping("/{accountId}/withdraw")
    public CompletableFuture<TransactionResponse> withdraw(
            @PathVariable UUID accountId,
            @Valid @RequestBody WithdrawMoneyRequest request) {
        return accountCommandUseCase.withdraw(accountId, request);
    }

    @PatchMapping("/{accountId}/freeze")
    public CompletableFuture<String> freezeAccount(
            @PathVariable UUID accountId,
            @Valid @RequestBody FreezeAccountRequest request) {
        return accountCommandUseCase.freezeAccount(accountId, request);
    }
}