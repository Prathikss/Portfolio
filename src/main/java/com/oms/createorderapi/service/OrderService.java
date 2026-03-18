package com.oms.createorderapi.service;

import com.oms.createorderapi.entity.Order;
import com.oms.createorderapi.event.OrderCreatedEvent;
import com.oms.createorderapi.exception.InventoryNotFoundException;
import com.oms.createorderapi.repository.OrderRepository;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import java.util.UUID;

@Service
public class OrderService {

    private final OrderRepository repository;
    private final KafkaTemplate<String, Object> kafkaTemplate;
    private final WebClient webClient;

    public OrderService(OrderRepository repository,
                        KafkaTemplate<String, Object> kafkaTemplate,
                        WebClient webClient) {
        this.repository = repository;
        this.kafkaTemplate = kafkaTemplate;
        this.webClient = webClient;
    }

    public Order createOrder(String productId, Integer quantity) {
        // 1. Synchronous check
        Boolean isAvailable = webClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/inventory/{productId}/check")
                        .queryParam("quantity", quantity)
                        .build(productId))
                .retrieve()
                .bodyToMono(Boolean.class)
                .block();

        // 2. Throw Custom Exception if check fails
        if (isAvailable == null || !isAvailable) {
            throw new InventoryNotFoundException("Inventory check failed: Stock not available for " + productId);
        }

        // 3. Logic proceeds only if stock is found
        Order order = new Order();
        order.setOrderId(UUID.randomUUID().toString());
        order.setProductId(productId);
        order.setQuantity(quantity);
        order.setStatus("SUCCESS");

        repository.save(order);

        OrderCreatedEvent event = new OrderCreatedEvent();
        event.setOrderId(order.getOrderId());
        event.setProductId(productId);
        event.setQuantity(quantity);

        kafkaTemplate.send("order-created", event);

        return order;
    }
}