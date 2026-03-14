package co.istad.rotha.customer.domain.aggregate;

import co.istad.rotha.common.domain.valueobject.CustomerId;
import co.istad.rotha.common.domain.valueobject.CustomerSegmentId;
import co.istad.rotha.customer.domain.command.ChangePhoneNumberCommand;
import co.istad.rotha.customer.domain.command.CreateCustomerCommand;
import co.istad.rotha.customer.domain.event.CustomerCreatedEvent;
import co.istad.rotha.customer.domain.event.CustomerPhoneNumberChangedEvent;
import co.istad.rotha.customer.domain.valueobject.*;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

import java.time.LocalDate;
import java.util.List;

@Aggregate
@NoArgsConstructor
@Getter
@EqualsAndHashCode
@Slf4j
public class CustomerAggregate {

    @AggregateIdentifier
    private CustomerId customerId;
    private CustomerName name;
    private CustomerEmail email;
    private CustomerGender gender;
    private LocalDate dob;
    private Kyc kyc;
    private Address address;
    private Contact contact;
    private String phoneNumber;
    private CustomerSegmentId customerSegmentId;
    private List<String> failureMessages;



    @CommandHandler
    public CustomerAggregate(CreateCustomerCommand createCustomerCommand) {

//        validateEmail(createCustomerCommand.email());
//        validatePhoneNumber(createCustomerCommand.phoneNumber());

        CustomerCreatedEvent event = CustomerCreatedEvent.builder()
                .customerId(createCustomerCommand.customerId())
                .name(createCustomerCommand.name())
                .email(createCustomerCommand.email())
                .gender(createCustomerCommand.gender())
                .dob(createCustomerCommand.dob())
                .kyc(createCustomerCommand.kyc())
                .phoneNumber(createCustomerCommand.phoneNumber())
                .address(createCustomerCommand.address())
                .contact(createCustomerCommand.contact())
                .customerSegmentId(createCustomerCommand.customerSegmentId())
                .build();

        log.info("Creating customer with command: {}", createCustomerCommand);
        AggregateLifecycle.apply(event);
    }

    @CommandHandler
    public void handle(ChangePhoneNumberCommand changePhoneNumberCommand) {
        log.info("Handle change phone number command: {}", changePhoneNumberCommand);

        CustomerPhoneNumberChangedEvent customerPhoneNumberChangedEvent = CustomerPhoneNumberChangedEvent.builder()
                .customerId(changePhoneNumberCommand.customerId())
                .phoneNumber(changePhoneNumberCommand.phoneNumber())
                .build();

        AggregateLifecycle.apply(customerPhoneNumberChangedEvent);
    }

    @EventSourcingHandler
    public void on(CustomerCreatedEvent customerCreatedEvent) {
        this.customerId = customerCreatedEvent.customerId();
        this.name = customerCreatedEvent.name();
        this.email = customerCreatedEvent.email();
        this.gender = customerCreatedEvent.gender();
        this.dob = customerCreatedEvent.dob();
        this.kyc = customerCreatedEvent.kyc();
        this.address = customerCreatedEvent.address();
        this.contact = customerCreatedEvent.contact();
        this.customerSegmentId = customerCreatedEvent.customerSegmentId();
    }

    @EventSourcingHandler
    public void on(CustomerPhoneNumberChangedEvent customerPhoneNumberChangedEvent) {
        this.customerId = customerPhoneNumberChangedEvent.customerId();
        this.phoneNumber = customerPhoneNumberChangedEvent.phoneNumber();
    }
}