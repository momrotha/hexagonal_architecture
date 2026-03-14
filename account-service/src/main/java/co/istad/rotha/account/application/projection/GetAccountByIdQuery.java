package co.istad.rotha.account.application.projection;


import co.istad.rotha.common.domain.valueobject.AccountId;

public record GetAccountByIdQuery(
        AccountId accountId
) {
}
