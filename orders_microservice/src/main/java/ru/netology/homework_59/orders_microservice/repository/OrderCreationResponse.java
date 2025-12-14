package ru.netology.homework_59.orders_microservice.repository;

import java.util.Objects;

public class OrderCreationResponse {
    private long id;

    public OrderCreationResponse() {
        this(0);
    }

    public OrderCreationResponse(long id) {
        this.id = id;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        OrderCreationResponse that = (OrderCreationResponse) o;
        return id == that.id;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}
