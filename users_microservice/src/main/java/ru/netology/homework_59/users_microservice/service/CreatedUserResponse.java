package ru.netology.homework_59.users_microservice.service;

import java.util.Objects;

public class CreatedUserResponse {
    private long id;

    public CreatedUserResponse() {
        this(0);
    }

    public CreatedUserResponse(long id) {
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
        CreatedUserResponse that = (CreatedUserResponse) o;
        return id == that.id;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}
