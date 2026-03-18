package com.oms.createorderapi.service;

import com.oms.createorderapi.entity.Order;
import com.oms.createorderapi.event.InventoryResultEvent;
import com.oms.createorderapi.repository.OrderRepository;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class InventoryResultListener {

    private final OrderRepository repository;

    public InventoryResultListener(OrderRepository repository) {

        this.repository = repository;
    }

    @KafkaListener(topics = "inventory-result", groupId = "order-group")
    public void listenInventoryResult(InventoryResultEvent event) {

        Order order = repository.findById(event.getOrderId()).orElse(null);

        if (order != null) {
            order.setStatus(event.getStatus());
            repository.save(order);
        }
    }
}
