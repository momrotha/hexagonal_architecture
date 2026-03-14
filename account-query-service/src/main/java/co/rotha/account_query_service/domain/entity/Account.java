package co.rotha.account_query_service.domain.entity;


import co.istad.rotha.common.domain.valueobject.AccountStatus;
import co.istad.rotha.common.domain.valueobject.Money;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.ZonedDateTime;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
public class Account {
    private UUID accountId;
    private String accountNumber;
    private String accountHolder;

    private UUID customerId;
    private UUID branchId;

//    private BigDecimal balance;
//
//    private String currency;
    private Money money;

    private AccountStatus status;

    private UUID accountTypeId;

//    private AccountTypeCode accountTypeCode;

    private ZonedDateTime createdAt;
    private ZonedDateTime updatedAt;

    private String createdBy;
    private String updatedBy;
}
