package co.istad.rotha.account.rest;

import co.istad.rotha.account.application.AccountService;
import co.istad.rotha.account.application.dto.create.CreateAccountRequest;
import co.istad.rotha.account.application.dto.create.CreateAccountResponse;
import co.istad.rotha.account.application.dto.update.DepositMoneyRequest;
import co.istad.rotha.account.application.dto.update.FreezeAccountRequest;
import co.istad.rotha.account.application.dto.update.TransactionResponse;
import co.istad.rotha.account.application.dto.update.WithdrawMoneyRequest;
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

    private final AccountService accountService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Mono<CreateAccountResponse> createAccount(
            @Valid @RequestBody CreateAccountRequest request) {
        return accountService.createAccount(request);
    }

    @PostMapping("/{accountId}/deposit")
    public CompletableFuture<TransactionResponse> deposit(
            @PathVariable UUID accountId,
            @Valid @RequestBody DepositMoneyRequest request) {
        return accountService.deposit(accountId, request);
    }

    @PostMapping("/{accountId}/withdraw")
    public CompletableFuture<TransactionResponse> withdraw(
            @PathVariable UUID accountId,
            @Valid @RequestBody WithdrawMoneyRequest request) {
        return accountService.withdraw(accountId, request);
    }

    @PatchMapping("/{accountId}/freeze")
    public CompletableFuture<String> freezeAccount(
            @PathVariable UUID accountId,
            @Valid @RequestBody FreezeAccountRequest request) {
        return accountService.freezeAccount(accountId, request);
    }

}
