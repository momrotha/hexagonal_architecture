package rotha.istad.pipeline.controller;


import io.github.resilience4j.circuitbreaker.CallNotPermittedException;
import io.github.resilience4j.circuitbreaker.CircuitBreaker;
import io.github.resilience4j.circuitbreaker.CircuitBreakerRegistry;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import rotha.istad.pipeline.client.AccountClient;

import java.util.Map;

@Slf4j
@RestController
@RequestMapping("/client/accounts")
//@RequiredArgsConstructor
public class AccountClientController {

    private final AccountClient accountClient;
    private final CircuitBreaker circuitBreaker;

    public AccountClientController(AccountClient accountClient,
                                   CircuitBreakerRegistry registry){
        this.accountClient = accountClient;
        circuitBreaker = registry.circuitBreaker("account");
    }


    @GetMapping("/secured")
    public Map<String, Object> getSecuredData(){
        log.debug("getSecuredData");
        try{
            return circuitBreaker.executeSupplier(accountClient::getSecureData);
        } catch (CallNotPermittedException e) {
            return Map.of("data: ", e.getMessage());
        } catch (Exception e){
            System.out.println("Error: " + e.getMessage());
            return Map.of("data: ", e.getMessage());
        }
    }
}
