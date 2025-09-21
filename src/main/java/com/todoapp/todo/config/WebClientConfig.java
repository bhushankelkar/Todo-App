package com.todoapp.todo.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class WebClientConfig {

    @Value("${partner.service.base-url}")
    private String partnerServiceBaseUrl;

    @Bean
    public WebClient partnerServiceWebClient() {
        return WebClient.builder()
                .baseUrl(partnerServiceBaseUrl)
                .build();
    }
}
