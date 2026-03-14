package co.rotha.account_query_service.dataaccess.entity;

//import co.istad.account.data.entity.AccountTypeEntity;
//import co.istad.account.domain.valueobject.AccountStatus;
//import co.istad.account.domain.valueobject.Money;


import co.istad.rotha.common.domain.valueobject.AccountStatus;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.Version;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;
//import org.springframework.data.annotation.Id;
//import org.springframework.data.relational.core.mapping.Table;

import java.math.BigDecimal;
import java.time.ZonedDateTime;
import java.util.UUID;

////@Entity
//@Table(name="accounts")
//@Getter
//@Setter
//@NoArgsConstructor
//public class AccountEntity {
//
//    @Id
//    private UUID accountId;
//    private String accountNumber;
//    private String accountHolder;
//
//    private UUID customerId;
//    private UUID branchId;
//
////    @Embedded(onEmpty = Embedded.OnEmpty.USE_EMPTY)
////    private Money balance;
//
//    private BigDecimal balance;
//    private Currency currency;
//    private AccountStatus status;
//
////    @ManyToOne
////    @JoinColumn(name="account_type_id")
//    private UUID accountTypeId;
//
////    @Enumerated(EnumType.STRING)
//    private AccountTypeCode accountStatus;
//
//    private ZonedDateTime createdAt;
//    private ZonedDateTime updatedAt;
//    private String createdBy;
//    private String updatedBy;
//}
@Table(name = "accounts")
@Getter
@Setter
@NoArgsConstructor
public class AccountEntity {

    @Id
    private UUID accountId;

    private String accountNumber;
    private String accountHolder;

    private UUID customerId;
    private UUID branchId;

    private BigDecimal balance;

    private String currency;

    @Column("account_status")
    private AccountStatus status;

    @Column("account_type_id")
    private UUID accountTypeId;

//    private AccountTypeCode accountTypeCode;

    private ZonedDateTime createdAt;
    private ZonedDateTime updatedAt;

    private String createdBy;
    private String updatedBy;

    @Version
    private Long version;


}