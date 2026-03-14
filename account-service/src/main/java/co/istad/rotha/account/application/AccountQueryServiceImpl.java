package co.istad.rotha.account.application;

import co.istad.rotha.account.application.dto.query.AccountResponse;
import co.istad.rotha.account.application.projection.GetAccountByIdQuery;
import co.istad.rotha.account.application.projection.GetAccountsByCustomerIdQuery;
import co.istad.rotha.account.application.projection.GetAllAccountsQuery;
import co.istad.rotha.account.data.repository.AccountRepository;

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
public class AccountQueryServiceImpl implements AccountQueryService {

    private final QueryGateway queryGateway;
    private final AccountRepository accountRepository;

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
        return accountRepository.findByAccountNumber(accountNumber)
                .map(entity -> queryGateway
                        .query(new GetAccountByIdQuery(AccountId.of(entity.getAccountId())),
                                ResponseTypes.instanceOf(AccountResponse.class))
                        .join())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "Account not found with number: " + accountNumber));
    }

    @Override
    public List<AccountResponse> findByCustomerId(CustomerId customerId) {
        log.info("Service: findByCustomerId={}", customerId.value());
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