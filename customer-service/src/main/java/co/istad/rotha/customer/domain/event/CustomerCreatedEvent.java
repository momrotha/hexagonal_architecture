package co.istad.rotha.customer.domain.event;

import co.istad.rotha.common.domain.valueobject.CustomerId;
import co.istad.rotha.common.domain.valueobject.CustomerSegmentId;
import co.istad.rotha.customer.domain.valueobject.*;
import lombok.Builder;

import java.time.LocalDate;

@Builder
public record CustomerCreatedEvent(
        CustomerId customerId,
        CustomerName name,
        CustomerEmail email,
        CustomerGender gender,
        LocalDate dob,
        Kyc kyc,
        String phoneNumber,
        Address address,
        Contact contact,
        CustomerSegmentId customerSegmentId

) {
}
