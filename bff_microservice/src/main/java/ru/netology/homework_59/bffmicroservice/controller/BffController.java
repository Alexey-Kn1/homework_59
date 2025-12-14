package ru.netology.homework_59.bffmicroservice.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.netology.homework_59.bffmicroservice.model.OrderWithUser;
import ru.netology.homework_59.bffmicroservice.model.OrdersListWithUser;
import ru.netology.homework_59.bffmicroservice.service.BffService;
import users.User;

import java.util.List;

@RestController
@RequestMapping("/api")
public class BffController {
    private final BffService service;

    public BffController(BffService service) {
        this.service = service;
    }

    @GetMapping("/site-bff/users/{id}")
    public ResponseEntity<User> getUserById(@PathVariable long id) throws Exception {
        return service.getUserById(id);
    }

    @GetMapping("/site-bff/orders/{id}")
    public ResponseEntity<OrderWithUser> getOrder(@PathVariable long id) throws Exception {
        return service.getOrder(id);
    }

    @GetMapping("/site-bff/orders")
    public ResponseEntity<List<OrderWithUser>> getOrders(@RequestBody(required = false) List<Long> ids) throws Exception {
        return service.getOrders(ids);
    }

    @GetMapping("/site-bff/user/{id}")
    public ResponseEntity<OrdersListWithUser> getOrdersByUser(@PathVariable long id) throws Exception {
        return service.getOrdersByUser(id);
    }
}
