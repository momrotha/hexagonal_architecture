package co.istad.rotha.account.rest;

import co.istad.rotha.account.application.AccountQueryService;
import co.istad.rotha.account.application.dto.query.AccountResponse;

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

    private final AccountQueryService accountQueryService;

    @GetMapping
    public Page<AccountResponse> findAll(
            @RequestParam(defaultValue = "0") int pageNumber,
            @RequestParam(defaultValue = "5") int pageSize) {
        return accountQueryService.findAll(pageNumber, pageSize);
    }

    @GetMapping("/{accountId}")
    public AccountResponse findById(@PathVariable UUID accountId) {
        return accountQueryService.findById(AccountId.of(accountId));
    }

    @GetMapping("/number/{accountNumber}")
    public AccountResponse findByAccountNumber(@PathVariable String accountNumber) {
        return accountQueryService.findByAccountNumber(accountNumber);
    }

    @GetMapping("/customer/{customerId}")
    public List<AccountResponse> findByCustomerId(@PathVariable UUID customerId) {
        return accountQueryService.findByCustomerId(CustomerId.of(customerId));
    }
}