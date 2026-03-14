package co.istad.rotha.account.application.mapper;

import co.istad.rotha.account.application.dto.query.AccountResponse;
import co.istad.rotha.account.data.entity.AccountEntity;
import co.istad.rotha.common.domain.event.AccountCreatedEvent;
import co.istad.rotha.account.domain.event.MoneyDepositedEvent;
import co.istad.rotha.account.domain.event.MoneyWithdrawnEvent;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface AccountApplicationMapper {

    @Mapping(source = "accountId.value",  target = "accountId")
    @Mapping(source = "customerId.value", target = "customerId")
    @Mapping(target = "branchId",         ignore = true)
    @Mapping(source = "accountTypeCode",  target = "accountTypeCode")
    @Mapping(target = "balance",          ignore = true)
    @Mapping(target = "currency",         ignore = true)
    @Mapping(source = "accountStatus",    target = "accountStatus")
    @Mapping(target = "updatedAt",        ignore = true)
    AccountEntity accountCreatedEventToAccountEntity(AccountCreatedEvent accountCreatedEvent);

    @Mapping(source = "accountId.value",     target = "accountId")
    @Mapping(source = "newBalance.amount",   target = "balance")
    @Mapping(source = "newBalance.currency", target = "currency")
    @Mapping(source = "createdAt",           target = "updatedAt")
    @Mapping(target = "accountNumber",       ignore = true)
    @Mapping(target = "accountHolder",       ignore = true)
    @Mapping(target = "customerId",          ignore = true)
    @Mapping(target = "accountTypeCode",     ignore = true)
    @Mapping(target = "branchId",            ignore = true)
    @Mapping(target = "accountStatus",       ignore = true)
    @Mapping(target = "createdAt",           ignore = true)
    AccountEntity moneyDepositedEventToAccountEntity(MoneyDepositedEvent moneyDepositedEvent);

    @Mapping(source = "accountId.value",     target = "accountId")
    @Mapping(source = "newBalance.amount",   target = "balance")
    @Mapping(source = "newBalance.currency", target = "currency")
    @Mapping(source = "createdAt",           target = "updatedAt")
    @Mapping(target = "accountNumber",       ignore = true)
    @Mapping(target = "accountHolder",       ignore = true)
    @Mapping(target = "customerId",          ignore = true)
    @Mapping(target = "accountTypeCode",     ignore = true)
    @Mapping(target = "branchId",            ignore = true)
    @Mapping(target = "accountStatus",       ignore = true)
    @Mapping(target = "createdAt",           ignore = true)
    AccountEntity moneyWithdrawnEventToAccountEntity(MoneyWithdrawnEvent moneyWithdrawnEvent);

    AccountResponse accountEntityToAccountResponse(AccountEntity accountEntity);

}  // ✅ only one closing brace at the very end