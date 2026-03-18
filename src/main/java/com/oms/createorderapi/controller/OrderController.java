package com.oms.createorderapi.controller;



import com.oms.createorderapi.entity.Order;
import com.oms.createorderapi.service.OrderService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderService service;

    public OrderController(OrderService service) {
        this.service = service;
    }

    @PostMapping
    public Order createOrder(@RequestParam String productId,
                             @RequestParam Integer quantity) {
        return service.createOrder(productId, quantity);
    }
}
