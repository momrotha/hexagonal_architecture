package co.istad.rotha.customer.application;

import co.istad.rotha.customer.application.dto.query.CustomerResponse;
import org.springframework.data.domain.Page;

import java.util.List;
import java.util.UUID;

public interface CustomerQueryService {
    Page<CustomerResponse> getAllCustomers(int pageNumber, int pageSize);
    List<?> getCustomerHistory(UUID customerId);
    CustomerResponse getCustomerById(UUID customerId);
}