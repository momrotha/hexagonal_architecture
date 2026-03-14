package co.istad.rotha.account.domain.command;

import co.istad.rotha.common.domain.valueobject.BranchId;
import co.istad.rotha.common.domain.valueobject.Money;
import co.istad.rotha.common.domain.valueobject.AccountId;       // ✅ common
import co.istad.rotha.common.domain.valueobject.AccountTypeCode;
import co.istad.rotha.common.domain.valueobject.CustomerId;      // ✅ common
import lombok.Builder;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

import java.time.ZonedDateTime;

@Builder
public record CreateAccountCommand(
        @TargetAggregateIdentifier
        AccountId accountId,
        String accountNumber,
        String accountHolder,
        CustomerId customerId,
        AccountTypeCode accountTypeCode,
        BranchId branchId,
        Money initialBalance,
        ZonedDateTime createdAt,
        String createdBy
) {}