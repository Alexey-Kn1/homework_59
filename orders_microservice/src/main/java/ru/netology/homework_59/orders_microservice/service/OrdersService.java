package ru.netology.homework_59.orders_microservice.service;

import orders.Order;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import ru.netology.homework_59.orders_microservice.repository.OrderCreationResponse;
import ru.netology.homework_59.orders_microservice.repository.OrderWithoutId;
import ru.netology.homework_59.orders_microservice.repository.OrdersRepository;

import java.util.List;

@Service
public class OrdersService {
    private final OrdersRepository repo;

    public OrdersService(OrdersRepository repo) {
        this.repo = repo;
    }

    public List<Order> getOrders(List<Long> ids) {
        return repo.readOrders(ids);
    }

    public List<Order> searchOrdersByUser(long userId) {
        return repo.searchOrdersByUser(userId);
    }

    public ResponseEntity<Order> findOrder(long id) {
        var asList = repo.readOrders(List.of(id));

        if (asList.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        return new ResponseEntity<>(asList.getFirst(), HttpStatus.OK);
    }

    public OrderCreationResponse saveOrder(OrderWithoutId orderData) {
        var id = repo.saveOrder(new Order(0, orderData.getUserId(), orderData.getSum(), orderData.getCurrency(), orderData.getProducts()));

        return new OrderCreationResponse(id);
    }
}
