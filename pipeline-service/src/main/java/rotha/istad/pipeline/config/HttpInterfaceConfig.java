package rotha.istad.pipeline.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;
import rotha.istad.pipeline.client.AccountClient;
import rotha.istad.pipeline.client.JsonPlaceholderClient;

@Configuration
public class HttpInterfaceConfig {


    @Bean
    public JsonPlaceholderClient jsonPlaceholderClient(HttpInterfaceFactory factory) {
        return factory.createNormalClient(
                "https://jsonplaceholder.typicode.com", JsonPlaceholderClient.class);
    }

    @Bean
    public AccountClient accountClient(HttpInterfaceFactory factory){
        return factory.createLoadbalancedClient("http://account", AccountClient.class);
    }


}

