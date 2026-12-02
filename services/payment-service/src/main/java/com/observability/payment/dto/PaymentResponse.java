package com.observability.payment.dto;

import com.observability.payment.model.PaymentStatus;

import java.util.UUID;

public record PaymentResponse(
        UUID paymentId,
        UUID orderId,
        PaymentStatus status,
        String transactionReference,
        String message
) {
}
