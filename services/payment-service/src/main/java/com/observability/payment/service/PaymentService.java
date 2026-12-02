package com.observability.payment.service;

import com.observability.payment.dto.PaymentRequest;
import com.observability.payment.dto.PaymentResponse;
import com.observability.payment.model.PaymentStatus;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.UUID;

@Service
public class PaymentService {

    private static final Logger log = LoggerFactory.getLogger(PaymentService.class);

    public PaymentResponse processPayment(PaymentRequest paymentRequest) {
        log.info("Processing payment for orderId: {}", paymentRequest.orderId());
        // Simulate payment failure
        if (paymentRequest.amount().compareTo( new BigDecimal("10000")) > 0) {
            log.warn("Payment failed for orderId: {}", paymentRequest.orderId());
            return new PaymentResponse(
                    UUID.randomUUID(),
                    paymentRequest.orderId(),
                    PaymentStatus.FAILED,
                    null,
                    "Payment declined: amount exceeds demo limit"
            );
        }
        String transactionReference = "TXN-" + UUID.randomUUID();
        log.info("Payment Successful. Transaction: {}", transactionReference);
        return new PaymentResponse(
                UUID.randomUUID(),
                paymentRequest.orderId(),
                PaymentStatus.SUCCESS,
                transactionReference,
                "Payment processed successfully"
        );
    }
}
