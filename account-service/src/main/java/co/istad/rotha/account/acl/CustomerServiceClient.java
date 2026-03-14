package co.istad.rotha.account.acl;

import co.istad.rotha.account.acl.dto.CustomerVerificationResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;
import reactor.core.publisher.Mono;

import java.util.UUID;

@Component
@RequiredArgsConstructor
@Slf4j
public class CustomerServiceClient {

    private final WebClient customerWebClient;

    public Mono<CustomerVerificationResponse> verifyCustomer(UUID customerId) {
        log.info("ACL: Verifying customer existence for customerId: {}", customerId);


        return customerWebClient.get()
                .uri("/api/customers/{customerId}", customerId)
                .retrieve()
                .bodyToMono(CustomerVerificationResponse.class)
                .doOnSuccess(response ->
                        log.info("ACL: Customer verified - customerId: {}", customerId))
                .onErrorResume(WebClientResponseException.NotFound.class, ex -> {
                    log.warn("ACL: Customer not found for customerId: {}", customerId);
                    return Mono.error(new CustomerNotFoundException(
                            "Customer not found with id: " + customerId));
                })
                .onErrorResume(WebClientResponseException.class, ex -> {
                    log.error("ACL: Customer service error - status: {}", ex.getStatusCode());
                    return Mono.error(new CustomerServiceUnavailableException(
                            "Customer service is unavailable. Please try again later."));
                });
    }

    public Mono<Boolean> isCustomerEligible(UUID customerId) {
        return verifyCustomer(customerId)
                .map(customer -> "ACTIVE".equalsIgnoreCase(customer.status()))
                .onErrorReturn(false);
    }
}