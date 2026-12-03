package com.observability.order.service;

import com.observability.order.client.PaymentClient;
import com.observability.order.dto.OrderRequest;
import com.observability.order.dto.OrderResponse;
import com.observability.order.dto.PaymentRequest;
import com.observability.order.dto.PaymentResponse;
import com.observability.order.model.Order;
import com.observability.order.model.OrderStatus;
import com.observability.order.model.PaymentStatus;
import io.micrometer.core.instrument.MeterRegistry;
import io.micrometer.core.instrument.Timer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClientException;

import java.time.LocalDateTime;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class OrderService {

    private final MeterRegistry meterRegistry;
    private static final Logger log = LoggerFactory.getLogger(OrderService.class);
    private final PaymentClient paymentClient;
    private final ConcurrentHashMap<UUID, Order> orders = new ConcurrentHashMap<>();

    public OrderService(MeterRegistry meterRegistry, PaymentClient paymentClient) {
        this.meterRegistry = meterRegistry;
        this.paymentClient = paymentClient;
    }

    public OrderResponse createOrder(OrderRequest request) {
        Timer.Sample sample = Timer.start(meterRegistry);
        UUID orderId = UUID.randomUUID();
        log.info("Creating order with ID: {}", orderId);

        OrderStatus status = OrderStatus.PENDING;
        String paymentReference = null;
        String message;

        try {
            PaymentResponse payment = paymentClient.processPayment( new PaymentRequest(
                    orderId,
                    request.amount()
            ));
            if (PaymentStatus.SUCCESS.equals(payment.status())) {
                status = OrderStatus.CONFIRMED;
                paymentReference = payment.transactionReference();
                message = "Order created and payment successfully";
            } else {
                status = OrderStatus.FAILED;
                message = "Payment failed: " + payment.message();
            }
        } catch (RestClientException e) {
            status = OrderStatus.FAILED;
            message = "Payment Service Unavailable";
            log.error("Payment service communication failed for order {}", orderId, e);
        } finally {
            sample.stop(
                    Timer.builder("orders.processing.duration")
                            .description("Time taken to process order creation")
                            .register(meterRegistry)
            );
        }
        meterRegistry.counter("order.created","outcome",status.name().toString()).increment();
        Order order = new Order(orderId, request.customerId(), request.amount(), status, LocalDateTime.now());
        orders.put(orderId, order);

        log.info("Order {} completed with status {}", orderId, status);

        return new OrderResponse(order.id(), order.customerId(), order.amount(), order.status(), paymentReference, message, order.createdAt());
    }
}
