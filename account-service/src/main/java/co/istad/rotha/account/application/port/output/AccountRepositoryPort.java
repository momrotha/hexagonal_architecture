//package co.istad.rotha.account.application.port.output;
//
//import co.istad.rotha.account.application.dto.query.AccountResponse;
//import co.istad.rotha.common.domain.valueobject.AccountId;
//import co.istad.rotha.common.domain.valueobject.CustomerId;
//import org.springframework.data.domain.Page;
//
//import java.util.List;
//import java.util.Optional;
//
//public interface AccountRepositoryPort {
//    Optional<AccountResponse> findById(AccountId accountId);
//    Optional<AccountResponse> findByAccountNumber(String accountNumber);
//    List<AccountResponse> findByCustomerId(CustomerId customerId);
//    Page<AccountResponse> findAll(int pageNumber, int pageSize);
//}

package co.istad.rotha.account.application.port.output;

import co.istad.rotha.account.application.dto.query.AccountResponse;
import co.istad.rotha.common.domain.valueobject.AccountId;
import co.istad.rotha.common.domain.valueobject.CustomerId;
import org.springframework.data.domain.Page;

import java.util.List;
import java.util.Optional;

public interface AccountRepositoryPort {
    Optional<AccountResponse> findById(AccountId accountId);
    Optional<AccountResponse> findByAccountNumber(String accountNumber);
    List<AccountResponse> findByCustomerId(CustomerId customerId);
    Page<AccountResponse> findAll(int pageNumber, int pageSize);
}