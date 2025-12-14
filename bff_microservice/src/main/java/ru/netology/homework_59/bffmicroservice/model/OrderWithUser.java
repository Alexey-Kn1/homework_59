package ru.netology.homework_59.bffmicroservice.model;

import orders.Order;
import orders.OrderProductsLine;
import users.User;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class OrderWithUser {
    private long id;
    private User user;
    private double sum;
    private String currency;
    private List<OrderProductsLine> products;

    public OrderWithUser() {
        this(0, new User(), 0, "", new ArrayList<>());
    }

    public OrderWithUser(Order order, User user) {
        this(order.getId(), user, order.getSum(), order.getCurrency(), order.getProducts());
    }

    public OrderWithUser(long id, User user, double sum, String currency, List<OrderProductsLine> products) {
        this.id = id;
        this.user = user;
        this.sum = sum;
        this.currency = currency;
        this.products = products;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public double getSum() {
        return sum;
    }

    public void setSum(double sum) {
        this.sum = sum;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public List<OrderProductsLine> getProducts() {
        return products;
    }

    public void setProducts(List<OrderProductsLine> products) {
        this.products = products;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        OrderWithUser that = (OrderWithUser) o;
        return id == that.id && Double.compare(sum, that.sum) == 0 && Objects.equals(user, that.user) && Objects.equals(currency, that.currency) && Objects.equals(products, that.products);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, user, sum, currency, products);
    }
}
