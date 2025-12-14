package ru.netology.homework_59.orders_microservice.repository;

import orders.Order;
import orders.OrderProductsLine;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class OrderWithoutId {
    private long userId;
    private double sum;
    private String currency;
    private List<OrderProductsLine> products;

    public OrderWithoutId() {
        this(0, 0, "", new ArrayList<>());
    }

    public OrderWithoutId(Order o) {
        this(o.getUserId(), o.getSum(), o.getCurrency(), o.getProducts());
    }

    public OrderWithoutId(long userId, double sum, String currency, List<OrderProductsLine> products) {
        this.userId = userId;
        this.sum = sum;
        this.currency = currency;
        this.products = products;
    }

    public long getUserId() {
        return userId;
    }

    public void setUserId(long userId) {
        this.userId = userId;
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
        OrderWithoutId order = (OrderWithoutId) o;
        return userId == order.userId && Double.compare(sum, order.sum) == 0 && Objects.equals(currency, order.currency) && Objects.equals(products, order.products);
    }

    @Override
    public int hashCode() {
        return Objects.hash(userId, sum, currency, products);
    }
}
