package co.istad.rotha.account.application.projection;


import co.istad.rotha.common.domain.valueobject.CustomerId;

public record GetAccountsByCustomerIdQuery(
        CustomerId customerId
) {
}
