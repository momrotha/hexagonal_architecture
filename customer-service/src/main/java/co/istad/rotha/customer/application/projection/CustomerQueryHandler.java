package co.istad.rotha.customer.application.projection;

import co.istad.rotha.customer.application.dto.query.CustomerResponse;
import co.istad.rotha.customer.application.mapper.CustomerApplicationMapper;
import co.istad.rotha.customer.data.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Component
@RequiredArgsConstructor
@Slf4j
public class CustomerQueryHandler {

    private final CustomerRepository customerRepository;
    private final CustomerApplicationMapper customerApplicationMapper;

    @QueryHandler
    public List<CustomerResponse> handle(GetCustomerQuery getCustomerQuery) {
        log.info("QueryHandler: page={}, size={}",
                getCustomerQuery.getPageNumber(), getCustomerQuery.getPageSize());

        Pageable pageable = PageRequest.of(
                getCustomerQuery.getPageNumber(),
                getCustomerQuery.getPageSize(),
                Sort.by(Sort.Direction.DESC, "dob")
        );

        return customerRepository
                .findAll(pageable)
                .map(customerApplicationMapper::customerEntityToCustomerResponse)
                .getContent();
    }

    @QueryHandler
    public CustomerResponse handle(GetCustomerByIdQuery query) {
        log.info("QueryHandler: fetching customer by id={}", query.customerId());

        return customerRepository.findById(query.customerId())
                .map(customerApplicationMapper::customerEntityToCustomerResponse)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "Customer not found with id: " + query.customerId()));
    }
}