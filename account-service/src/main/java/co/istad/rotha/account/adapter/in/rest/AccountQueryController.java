package co.istad.rotha.account.adapter.in.rest;

import co.istad.rotha.account.application.dto.query.AccountResponse;
import co.istad.rotha.account.application.port.input.AccountQueryUseCase;
import co.istad.rotha.common.domain.valueobject.AccountId;
import co.istad.rotha.common.domain.valueobject.CustomerId;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/accounts")
@RequiredArgsConstructor
public class AccountQueryController {

    private final AccountQueryUseCase accountQueryUseCase;

    @GetMapping
    public Page<AccountResponse> findAll(
            @RequestParam(defaultValue = "0") int pageNumber,
            @RequestParam(defaultValue = "5") int pageSize) {
        return accountQueryUseCase.findAll(pageNumber, pageSize);
    }

    @GetMapping("/{accountId}")
    public AccountResponse findById(@PathVariable UUID accountId) {
        return accountQueryUseCase.findById(new AccountId(accountId));
    }

    @GetMapping("/number/{accountNumber}")
    public AccountResponse findByAccountNumber(@PathVariable String accountNumber) {
        return accountQueryUseCase.findByAccountNumber(accountNumber);
    }

    @GetMapping("/customer/{customerId}")
    public List<AccountResponse> findByCustomerId(@PathVariable UUID customerId) {
        return accountQueryUseCase.findByCustomerId(new CustomerId(customerId));
    }
}