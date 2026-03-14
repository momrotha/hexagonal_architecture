package co.istad.rotha.account.domain.command;


import co.istad.rotha.common.domain.valueobject.Money;
import co.istad.rotha.account.domain.valueobject.TransactionId;
import co.istad.rotha.common.domain.valueobject.AccountId;
import lombok.Builder;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

@Builder
public record WithdrawMoneyCommand(
        @TargetAggregateIdentifier
        AccountId accountId,
        TransactionId transactionId,
        Money amount,
        String remark
) {}
