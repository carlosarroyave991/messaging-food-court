package com.foodCourt.Messaging.infraestructure.configuration;

import com.foodCourt.Messaging.domain.api.IMessagingServicePort;
import com.foodCourt.Messaging.domain.spi.ISmsService;
import com.foodCourt.Messaging.domain.usecase.MessagingUseCase;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeanConfiguration {
    
    @Bean
    public IMessagingServicePort messagingServicePort(ISmsService smsService) {
        return new MessagingUseCase(smsService);
    }
}