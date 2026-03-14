package co.istad.rotha.account.adapter.out.persistence.entity;



import co.istad.rotha.common.domain.valueobject.AccountStatus;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.ZonedDateTime;
import java.util.UUID;

@Entity
@Table(name = "accounts")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class AccountEntity {
    @Id private UUID accountId;
    private UUID customerId;
    private UUID branchId;
    private String accountNumber;
    private String accountHolder;
    private String accountTypeCode;
    private BigDecimal balance;
    private String currency;
    @Enumerated(EnumType.STRING)
    private AccountStatus accountStatus;
    private ZonedDateTime createdAt;
    private ZonedDateTime updatedAt;
}
