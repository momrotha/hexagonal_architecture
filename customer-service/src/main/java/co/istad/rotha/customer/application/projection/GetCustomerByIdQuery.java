package co.istad.rotha.customer.application.projection;

import java.util.UUID;

public record GetCustomerByIdQuery(UUID customerId) {
}