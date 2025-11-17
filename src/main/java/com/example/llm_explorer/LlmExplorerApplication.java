package com.example.llm_explorer;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.reactive.function.client.WebClient;

@SpringBootApplication
public class LlmExplorerApplication {

	public static void main(String[] args) {
		SpringApplication.run(LlmExplorerApplication.class, args);
	}

	// This @Bean annotation tells Spring to create a WebClient.Builder
	// instance and make it available for other parts of our application to use.
	@Bean
	public WebClient.Builder webClientBuilder() {
		return WebClient.builder();
	}
}