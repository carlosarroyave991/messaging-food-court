package com.foodCourt.Messaging;

import com.foodCourt.Messaging.infraestructure.configuration.DotenvConfiguration;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class MessagingApplication {

	public static void main(String[] args) {
		SpringApplication app = new SpringApplication(MessagingApplication.class);
		app.addInitializers(new DotenvConfiguration());
		app.run(args);
	}

}
