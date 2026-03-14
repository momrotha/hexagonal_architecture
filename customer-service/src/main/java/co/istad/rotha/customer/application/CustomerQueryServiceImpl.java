package co.istad.rotha.customer.application;

import co.istad.rotha.customer.application.dto.query.CustomerResponse;
import co.istad.rotha.customer.application.projection.GetCustomerByIdQuery;
import co.istad.rotha.customer.application.projection.GetCustomerQuery;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.axonframework.eventsourcing.eventstore.EventStore;
import org.axonframework.messaging.Message;
import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.UUID;

@Service
@Slf4j
@RequiredArgsConstructor
public class CustomerQueryServiceImpl implements CustomerQueryService {

    private final QueryGateway queryGateway;
    private final EventStore eventStore;

    @Override
    public List<?> getCustomerHistory(UUID customerId) {
        return eventStore.readEvents(customerId.toString())
                .asStream()
                .map(Message::getPayload)
                .toList();
    }

    @Override
    public Page<CustomerResponse> getAllCustomers(int pageNumber, int pageSize) {
        log.info("Service: Fetching all customers pageNumber={}, pageSize={}", pageNumber, pageSize);

        GetCustomerQuery getCustomerQuery = new GetCustomerQuery(pageNumber, pageSize);

        List<CustomerResponse> result = queryGateway
                .query(getCustomerQuery, ResponseTypes.multipleInstancesOf(CustomerResponse.class))
                .join();

        return new PageImpl<>(
                result,
                PageRequest.of(pageNumber, pageSize, Sort.by(Sort.Direction.DESC, "dob")),
                result.size()
        );
    }

    @Override
    public CustomerResponse getCustomerById(UUID customerId) {
        log.info("Service: Fetching customer by id={}", customerId);

        GetCustomerByIdQuery query = new GetCustomerByIdQuery(customerId);

        CustomerResponse result = queryGateway
                .query(query, ResponseTypes.instanceOf(CustomerResponse.class))
                .join();

        if (result == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,
                    "Customer not found with id: " + customerId);
        }

        return result;
    }
}