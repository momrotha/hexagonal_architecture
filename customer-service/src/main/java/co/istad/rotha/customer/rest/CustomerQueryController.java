package co.istad.rotha.customer.rest;

import co.istad.rotha.customer.application.CustomerQueryService;
import co.istad.rotha.customer.application.dto.query.CustomerResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("api/customers")
@RequiredArgsConstructor
@Slf4j
public class CustomerQueryController {

    private final CustomerQueryService customerQueryService;

    @GetMapping
    public Page<CustomerResponse> getAllCustomers(
            @RequestParam(defaultValue = "0") int pageNumber,
            @RequestParam(defaultValue = "5") int pageSize
    ) {
        log.info("REST: GET /api/customers?pageNumber={}&pageSize={}", pageNumber, pageSize);
        return customerQueryService.getAllCustomers(pageNumber, pageSize);
    }

    @GetMapping("/{customerId}")
    public CustomerResponse getCustomerById(@PathVariable UUID customerId) {
        log.info("REST: GET /api/customers/{}", customerId);
        return customerQueryService.getCustomerById(customerId);
    }

    @GetMapping("/{customerId}/history")
    public List<?> getCustomerHistory(@PathVariable UUID customerId) {
        log.info("REST: GET /api/customers/{}/history", customerId);
        return customerQueryService.getCustomerHistory(customerId);
    }
}