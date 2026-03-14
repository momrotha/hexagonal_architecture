package co.istad.rotha.customer.application.mapper;


import co.istad.rotha.common.domain.valueobject.CustomerId;
import co.istad.rotha.customer.application.dto.create.CreateCustomerRequest;
import co.istad.rotha.customer.application.dto.query.CustomerResponse;
import co.istad.rotha.customer.data.entity.CustomerEntity;
import co.istad.rotha.customer.domain.command.CreateCustomerCommand;
import co.istad.rotha.customer.domain.event.CustomerCreatedEvent;
import co.istad.rotha.customer.domain.event.CustomerPhoneNumberChangedEvent;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface CustomerApplicationMapper {
    CreateCustomerCommand createCustomerRequestToCreateCustomerCommand(CustomerId customerId, CreateCustomerRequest createCustomerRequest);

    @Mapping(source = "customerId.value", target = "customerId")
    CustomerEntity customerCreatedEventToCustomerEntity(CustomerCreatedEvent customerCreatedEvent);

    @Mapping(source = "customerId.value", target = "customerId")
    CustomerEntity customerPhoneNumberChangedEventToCustomerEntity(CustomerPhoneNumberChangedEvent customerPhoneNumberChangedEvent);

    CustomerResponse customerEntityToCustomerResponse(CustomerEntity customerEntity);

}
