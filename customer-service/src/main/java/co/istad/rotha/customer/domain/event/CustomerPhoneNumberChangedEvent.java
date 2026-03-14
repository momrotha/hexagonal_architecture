package co.istad.rotha.customer.domain.event;

import co.istad.rotha.common.domain.valueobject.CustomerId;
import lombok.Builder;

@Builder
public record CustomerPhoneNumberChangedEvent(
        CustomerId customerId,
        String phoneNumber

) {
}
