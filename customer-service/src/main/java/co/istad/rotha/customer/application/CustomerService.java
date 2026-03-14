package co.istad.rotha.customer.application;

import co.istad.rotha.customer.application.dto.create.CreateCustomerRequest;
import co.istad.rotha.customer.application.dto.create.CreateCustomerResponse;
import co.istad.rotha.customer.application.dto.update.ChangePhoneNumberResponse;
import co.istad.rotha.customer.application.dto.update.ChangePhoneNumberResuest;

import java.util.UUID;

public interface CustomerService {
    ChangePhoneNumberResponse changePhoneNumber(UUID customerId, ChangePhoneNumberResuest changePhoneNumberRequest);
    CreateCustomerResponse createCustomer(CreateCustomerRequest createCustomerRequest);
}