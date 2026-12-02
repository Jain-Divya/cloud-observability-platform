package com.observability.order.client;

import com.observability.order.dto.PaymentRequest;
import com.observability.order.dto.PaymentResponse;
import org.slf4j.MDC;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class PaymentClient {

    private final RestClient paymentRestClient;

    public PaymentClient(RestClient paymentRestClient) {
        this.paymentRestClient = paymentRestClient;
    }

    public PaymentResponse processPayment(PaymentRequest paymentRequest) {
        String correlationId = MDC.get("correlationId");
        return paymentRestClient.post()
                .uri("/api/payments")
                .header("X-Correlation-ID", correlationId)
                .body(paymentRequest)
                .retrieve()
                .body(PaymentResponse.class);
    }
}
