package co.istad.rotha.account.adapter.out.external;

import co.istad.rotha.account.adapter.out.external.dto.CustomerVerificationResponse;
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
        log.info("Verifying customer for customerId: {}", customerId);
        return customerWebClient.get()
                .uri("/api/customers/{customerId}", customerId)
                .retrieve()
                .bodyToMono(CustomerVerificationResponse.class)
                .doOnSuccess(r -> log.info("Customer verified - customerId: {}", customerId))
                .onErrorResume(WebClientResponseException.NotFound.class, ex -> {
                    log.warn("Customer not found for customerId: {}", customerId);
                    return Mono.error(new CustomerNotFoundException(
                            "Customer not found with id: " + customerId));
                })
                .onErrorResume(WebClientResponseException.class, ex -> {
                    log.error("Customer service error - status: {}", ex.getStatusCode());
                    return Mono.error(new CustomerServiceUnavailableException(
                            "Customer service is unavailable. Please try again later."));
                });
    }
}