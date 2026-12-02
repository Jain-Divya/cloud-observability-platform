package com.observability.order.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public record Order(
        UUID id,
        String customerId,
        BigDecimal amount,
        OrderStatus status,
        LocalDateTime createdAt
) {
}
