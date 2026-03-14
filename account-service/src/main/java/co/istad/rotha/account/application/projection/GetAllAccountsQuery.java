package co.istad.rotha.account.application.projection;

public record GetAllAccountsQuery(
        int pageNumber,
        int pageSize
) {
}
