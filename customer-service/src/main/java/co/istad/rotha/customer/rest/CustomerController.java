package co.istad.rotha.customer.rest;

import co.istad.rotha.customer.application.CustomerService;
import co.istad.rotha.customer.application.dto.create.CreateCustomerRequest;
import co.istad.rotha.customer.application.dto.create.CreateCustomerResponse;
import co.istad.rotha.customer.application.dto.update.ChangePhoneNumberResponse;
import co.istad.rotha.customer.application.dto.update.ChangePhoneNumberResuest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("api/customers")
@RequiredArgsConstructor
@Slf4j
public class CustomerController {

    private final CustomerService customerService;

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping
    public CreateCustomerResponse createCustomer(@Valid @RequestBody CreateCustomerRequest createCustomerRequest) {
        log.info("Received request to create customer: {}", createCustomerRequest);
        return customerService.createCustomer(createCustomerRequest);
    }

    @PutMapping("/{customerId}/phone-number")
    public ChangePhoneNumberResponse changePhoneNumber(
            @PathVariable UUID customerId,
            @Valid @RequestBody ChangePhoneNumberResuest changePhoneNumberRequest) {
        log.info("Received request to change phone number: {}", changePhoneNumberRequest);
        return customerService.changePhoneNumber(customerId, changePhoneNumberRequest);
    }
}