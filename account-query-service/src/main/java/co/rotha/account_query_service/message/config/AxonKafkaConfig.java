package co.rotha.account_query_service.message.config;

import lombok.extern.slf4j.Slf4j;
import org.axonframework.config.EventProcessingConfigurer;
import org.axonframework.extensions.kafka.eventhandling.consumer.streamable.StreamableKafkaMessageSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;

@Configuration
@Slf4j
public class AxonKafkaConfig {

    public static final String PROCESSOR_NAME = "account-group";

    @Autowired
    public void configurationStreamableKafkaSource(EventProcessingConfigurer eventProcessingConfigurer,
                                                   StreamableKafkaMessageSource<String, byte[]> streamableKafkaMessageSource) {
        log.info("configureStreamableKafkaSource for AxonKafkaConfig");
        eventProcessingConfigurer.registerPooledStreamingEventProcessor(PROCESSOR_NAME,
                configuration -> streamableKafkaMessageSource);
    }
}
