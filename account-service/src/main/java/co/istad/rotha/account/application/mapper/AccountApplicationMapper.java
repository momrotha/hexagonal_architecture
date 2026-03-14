package co.istad.rotha.account.application.mapper;

import co.istad.rotha.account.adapter.out.persistence.entity.AccountEntity;
import co.istad.rotha.account.application.dto.query.AccountResponse;
import co.istad.rotha.common.domain.event.AccountCreatedEvent;
import co.istad.rotha.account.domain.event.MoneyDepositedEvent;
import co.istad.rotha.account.domain.event.MoneyWithdrawnEvent;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface AccountApplicationMapper {

    @Mapping(target = "accountId",       expression = "java(event.accountId().value())")
    @Mapping(target = "customerId",      expression = "java(event.customerId().getValue())")
    @Mapping(target = "accountTypeCode", expression = "java(event.accountTypeCode().name())")
    @Mapping(target = "accountStatus",   expression = "java(co.istad.rotha.common.domain.valueobject.AccountStatus.ACTIVE)")
    @Mapping(target = "balance",         expression = "java(event.initialBalance() != null ? event.initialBalance().amount() : java.math.BigDecimal.ZERO)")
    @Mapping(target = "currency",        expression = "java(event.initialBalance() != null ? event.initialBalance().currency().getCurrencyCode() : \"USD\")")
    @Mapping(target = "branchId",        ignore = true)
    @Mapping(target = "updatedAt",       ignore = true)
    AccountEntity accountCreatedEventToAccountEntity(AccountCreatedEvent event);

}