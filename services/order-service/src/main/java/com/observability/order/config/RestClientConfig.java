package com.observability.order.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class RestClientConfig {

    @Bean
    public RestClient.Builder restClientBuilder() {
        return RestClient.builder();
    }

    @Bean
    public RestClient paymentRestClient(RestClient.Builder builder, @Value("${services.payment.base-url}") String paymentUrl) {
        return builder.baseUrl(paymentUrl).build();
    }
}
