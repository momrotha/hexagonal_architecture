package co.istad.rotha.account.application.service;

import co.istad.rotha.account.application.dto.query.AccountResponse;
import co.istad.rotha.account.application.port.input.AccountQueryUseCase;
import co.istad.rotha.account.application.port.output.AccountRepositoryPort;
import co.istad.rotha.account.application.projection.*;
import co.istad.rotha.common.domain.valueobject.AccountId;
import co.istad.rotha.common.domain.valueobject.CustomerId;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class AccountQueryService implements AccountQueryUseCase {

    private final QueryGateway queryGateway;
    private final AccountRepositoryPort accountRepositoryPort;  // ← port, not JPA repo directly

    @Override
    public AccountResponse findById(AccountId accountId) {
        log.info("Service: findById={}", accountId.value());
        AccountResponse result = queryGateway
                .query(new GetAccountByIdQuery(accountId),
                        ResponseTypes.instanceOf(AccountResponse.class))
                .join();
        if (result == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,
                    "Account not found with id: " + accountId.value());
        }
        return result;
    }

    @Override
    public AccountResponse findByAccountNumber(String accountNumber) {
        log.info("Service: findByAccountNumber={}", accountNumber);
        return accountRepositoryPort.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "Account not found with number: " + accountNumber));
    }

    @Override
    public List<AccountResponse> findByCustomerId(CustomerId customerId) {
        log.info("Service: findByCustomerId={}", customerId.getValue());
        return queryGateway
                .query(new GetAccountsByCustomerIdQuery(customerId),
                        ResponseTypes.multipleInstancesOf(AccountResponse.class))
                .join();
    }

    @Override
    public Page<AccountResponse> findAll(int pageNumber, int pageSize) {
        log.info("Service: findAll page={}, size={}", pageNumber, pageSize);
        List<AccountResponse> result = queryGateway
                .query(new GetAllAccountsQuery(pageNumber, pageSize),
                        ResponseTypes.multipleInstancesOf(AccountResponse.class))
                .join();
        return new PageImpl<>(result, PageRequest.of(pageNumber, pageSize), result.size());
    }
}