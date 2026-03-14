package co.istad.rotha.account.adapter.out.persistence.entity;


import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Entity
@Getter
@Setter
@NoArgsConstructor
@Table(name = "branches")
public class BranchEntity {

    @Id
    private UUID branchId;
    private String name;
    private boolean isOpening;

}

