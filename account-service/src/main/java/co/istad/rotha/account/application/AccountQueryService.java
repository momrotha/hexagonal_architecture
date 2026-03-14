package co.istad.rotha.account.application;

import co.istad.rotha.account.application.dto.query.AccountResponse;

import co.istad.rotha.common.domain.valueobject.AccountId;
import co.istad.rotha.common.domain.valueobject.CustomerId;
import org.springframework.data.domain.Page;

import java.util.List;

public interface AccountQueryService {
    AccountResponse findById(AccountId accountId);
    AccountResponse findByAccountNumber(String accountNumber);
    List<AccountResponse> findByCustomerId(CustomerId customerId);  // ← CustomerId not UUID
    Page<AccountResponse> findAll(int pageNumber, int pageSize);
}