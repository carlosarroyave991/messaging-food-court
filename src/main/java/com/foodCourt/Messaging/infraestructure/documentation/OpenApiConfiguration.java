package com.foodCourt.Messaging.infraestructure.documentation;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfiguration {
    
    @Bean
    public OpenAPI messagingOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Messaging Service API")
                        .description("Microservicio para envío de mensajes SMS via Twilio")
                        .version("1.0.0"));
    }
}