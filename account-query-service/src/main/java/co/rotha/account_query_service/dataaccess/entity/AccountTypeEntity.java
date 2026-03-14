package co.rotha.account_query_service.dataaccess.entity;



import co.istad.rotha.common.domain.valueobject.AccountTypeCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

import java.util.UUID;

//@Entity
@Table(name="account_types")
@Getter
@Setter
@NoArgsConstructor
public class AccountTypeEntity {

    @Id
    private UUID id;

//    @Enumerated(EnumType.STRING)
    private AccountTypeCode accountTypeCode;

////    @OneToMany(mappedBy = "accountType", cascade = CascadeType.ALL)
//    private List<AccountEntity> accounts;

}
