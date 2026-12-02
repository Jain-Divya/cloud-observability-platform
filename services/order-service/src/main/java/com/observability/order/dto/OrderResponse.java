package com.observability.order.dto;

import com.observability.order.model.OrderStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public record OrderResponse(
        UUID orderId,
        String customerId,
        BigDecimal amount,
        OrderStatus status,
        String paymentReference,
        String message,
        LocalDateTime createdAt
) {
}
