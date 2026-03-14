package co.rotha.account_query_service.dataaccess.mapper;


import co.rotha.account_query_service.dataaccess.entity.AccountEntity;
import co.rotha.account_query_service.domain.entity.Account;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface AccountDataAccessMapper {

    @Mapping(target = "status", source = "status")
    AccountEntity accountToAccountEntity(Account account);
    Account accountEntityToAccount(AccountEntity accountEntity);
}
