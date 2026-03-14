package co.istad.rotha.customer.application;

import co.istad.rotha.common.domain.valueobject.CustomerId;
import co.istad.rotha.customer.application.dto.create.CreateCustomerRequest;
import co.istad.rotha.customer.application.dto.create.CreateCustomerResponse;
import co.istad.rotha.customer.application.dto.update.ChangePhoneNumberResponse;
import co.istad.rotha.customer.application.dto.update.ChangePhoneNumberResuest;
import co.istad.rotha.customer.application.mapper.CustomerApplicationMapper;
import co.istad.rotha.customer.domain.command.ChangePhoneNumberCommand;
import co.istad.rotha.customer.domain.command.CreateCustomerCommand;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService {

    private final CustomerApplicationMapper customerMapper;
    private final CommandGateway commandGateway;


    @Override
    public ChangePhoneNumberResponse changePhoneNumber(UUID customerId, ChangePhoneNumberResuest changePhoneNumberRequest) {

        // 1. Transfer data from request to command
        ChangePhoneNumberCommand changePhoneNumberCommand = ChangePhoneNumberCommand.builder()
                .customerId(new CustomerId(customerId))
                .phoneNumber(changePhoneNumberRequest.phoneNumber())
                .build();
        log.info("ChangePhoneNumberCommand: {}", changePhoneNumberCommand);

//        UUID result = commandGateway.sendAndWait(changePhoneNumberCommand);
        CustomerId result = commandGateway.sendAndWait(changePhoneNumberCommand);

        return ChangePhoneNumberResponse.builder()
                .customerId(changePhoneNumberCommand.customerId().getValue())
                .phoneNumber(changePhoneNumberCommand.phoneNumber())
                .message("Phone number changed successfully")
                .build();
    }


    @Override
    public CreateCustomerResponse createCustomer(CreateCustomerRequest createCustomerRequest) {

        // 1. Transfer data from request to command
        CreateCustomerCommand createCustomerCommand = customerMapper
                .createCustomerRequestToCreateCustomerCommand(new CustomerId(UUID.randomUUID()), createCustomerRequest);
        log.info("CreateCustomerCommand: {}", createCustomerCommand);

        // 2. Invoke and handle Axon command gateway
        CustomerId result = commandGateway.sendAndWait(createCustomerCommand);
        log.info("CommandGateway Result: {}", result);

        return CreateCustomerResponse.builder()
                .customerId(createCustomerCommand.customerId().getValue())
                .message("Customer saved successfully")
                .build();
    }

}
