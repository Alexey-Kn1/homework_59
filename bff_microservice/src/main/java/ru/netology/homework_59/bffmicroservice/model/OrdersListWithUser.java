package ru.netology.homework_59.bffmicroservice.model;

import orders.Order;
import users.User;

import java.util.List;
import java.util.Objects;

public class OrdersListWithUser {
    private User user;
    private List<Order> orders;

    public OrdersListWithUser(User user, List<Order> orders) {
        this.user = user;
        this.orders = orders;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public List<Order> getOrders() {
        return orders;
    }

    public void setOrders(List<Order> orders) {
        this.orders = orders;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        OrdersListWithUser that = (OrdersListWithUser) o;
        return Objects.equals(user, that.user) && Objects.equals(orders, that.orders);
    }

    @Override
    public int hashCode() {
        return Objects.hash(user, orders);
    }
}
