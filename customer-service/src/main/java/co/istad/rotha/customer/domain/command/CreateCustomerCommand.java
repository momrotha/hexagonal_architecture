package co.istad.rotha.customer.domain.command;


import co.istad.rotha.common.domain.valueobject.CustomerId;
import co.istad.rotha.common.domain.valueobject.CustomerSegmentId;
import co.istad.rotha.customer.domain.valueobject.*;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

import java.time.LocalDate;

public record CreateCustomerCommand(
        @TargetAggregateIdentifier
        CustomerId  customerId,
        CustomerName name,
        CustomerEmail email,
        CustomerGender gender,
        LocalDate dob,
        String phoneNumber,
        Kyc kyc,
        Address address,
        Contact contact,
        CustomerSegmentId customerSegmentId

) {
}
