package co.rotha.account_query_service.applicationService.mapper;

import co.istad.rotha.common.domain.event.AccountCreatedEvent;
import co.rotha.account_query_service.applicationService.dto.AccountQueryResponse;
import co.rotha.account_query_service.domain.entity.Account;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface AccountAppDataMapper {
    AccountQueryResponse accountToAccountQueryResponse(Account account);

    @Mapping(target = "accountId", source = "accountId.value")
    @Mapping(target = "customerId", source = "customerId.value")
    @Mapping(target = "branchId", source = "branchId.value")
    Account accountCreatedEventToAccount(AccountCreatedEvent accountCreatedEvent);
}
