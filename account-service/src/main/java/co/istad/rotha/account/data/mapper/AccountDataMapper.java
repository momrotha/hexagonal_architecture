package co.istad.rotha.account.data.mapper;

import co.istad.rotha.account.data.entity.AccountEntity;
import co.istad.rotha.common.domain.event.AccountCreatedEvent;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface AccountDataMapper {

    @Mapping(target = "accountId",       expression = "java(event.accountId().value())")
    @Mapping(target = "customerId",      expression = "java(event.customerId().value())")
    @Mapping(target = "branchId",        ignore = true)
    @Mapping(target = "accountTypeCode", expression = "java(event.accountTypeCode().name())")
    @Mapping(target = "balance",         ignore = true)
    @Mapping(target = "currency",        ignore = true)
    @Mapping(target = "accountStatus",   expression = "java(co.istad.rotha.common.domain.valueobject.AccountStatus.ACTIVE)")
    @Mapping(target = "updatedAt",       ignore = true)
    AccountEntity toEntity(AccountCreatedEvent event);
}