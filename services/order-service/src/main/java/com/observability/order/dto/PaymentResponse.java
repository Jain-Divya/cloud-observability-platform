package com.observability.order.dto;

import com.observability.order.model.PaymentStatus;

import java.util.UUID;

public record PaymentResponse(
        UUID paymentId,
        UUID orderId,
        PaymentStatus status,
        String transactionReference,
        String message
) {
}
