package co.istad.rotha.account.adapter.out.persistence;

import co.istad.rotha.account.adapter.out.persistence.mapper.AccountPersistenceMapper;
import co.istad.rotha.account.adapter.out.persistence.repository.AccountJpaRepository;
import co.istad.rotha.account.application.dto.query.AccountResponse;
import co.istad.rotha.account.application.port.output.AccountRepositoryPort;
import co.istad.rotha.common.domain.valueobject.AccountId;
import co.istad.rotha.common.domain.valueobject.CustomerId;  // ← common
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class AccountPersistenceAdapter implements AccountRepositoryPort {

    private final AccountJpaRepository accountJpaRepository;
    private final AccountPersistenceMapper accountPersistenceMapper;

    @Override
    public Optional<AccountResponse> findById(AccountId accountId) {
        return accountJpaRepository.findById(accountId.value())
                .map(accountPersistenceMapper::toAccountResponse);
    }

    @Override
    public Optional<AccountResponse> findByAccountNumber(String accountNumber) {
        return accountJpaRepository.findByAccountNumber(accountNumber)
                .map(accountPersistenceMapper::toAccountResponse);
    }

    @Override
    public List<AccountResponse> findByCustomerId(CustomerId customerId) {
        return accountJpaRepository.findByCustomerId(customerId.getValue())
                .stream()
                .map(accountPersistenceMapper::toAccountResponse)
                .toList();
    }

    @Override
    public Page<AccountResponse> findAll(int pageNumber, int pageSize) {
        var page = accountJpaRepository.findAll(PageRequest.of(pageNumber, pageSize));
        var responses = page.getContent()
                .stream()
                .map(accountPersistenceMapper::toAccountResponse)
                .toList();
        return new PageImpl<>(responses, page.getPageable(), page.getTotalElements());
    }
}