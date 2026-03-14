package co.istad.rotha.account.application.port.input;

import co.istad.rotha.account.application.dto.query.AccountResponse;
import co.istad.rotha.common.domain.valueobject.AccountId;
import co.istad.rotha.common.domain.valueobject.CustomerId;
import org.springframework.data.domain.Page;

import java.util.List;

public interface AccountQueryUseCase {
    AccountResponse findById(AccountId accountId);
    AccountResponse findByAccountNumber(String accountNumber);
    List<AccountResponse> findByCustomerId(CustomerId customerId);
    Page<AccountResponse> findAll(int pageNumber, int pageSize);
}