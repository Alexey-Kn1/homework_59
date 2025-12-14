package ru.netology.homework_59.orders_microservice.controller;

import orders.Order;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.netology.homework_59.orders_microservice.repository.OrderCreationResponse;
import ru.netology.homework_59.orders_microservice.repository.OrderWithoutId;
import ru.netology.homework_59.orders_microservice.service.OrdersService;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrdersController {
    private final OrdersService service;

    public OrdersController(OrdersService service) {
        this.service = service;
    }

    @GetMapping("/by-user/{user}")
    public List<Order> getOrdersByUser(@PathVariable("user") long userId) {
        return service.searchOrdersByUser(userId);
    }

    @GetMapping
    public List<Order> getOrders(@RequestBody(required = false) List<Long> ids) {
        return service.getOrders(ids);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Order> getOrderById(@PathVariable("id") long orderId) {
        return service.findOrder(orderId);
    }

    @PostMapping
    public OrderCreationResponse addOrder(@RequestBody OrderWithoutId orderData) {
        return service.saveOrder(orderData);
    }
}
