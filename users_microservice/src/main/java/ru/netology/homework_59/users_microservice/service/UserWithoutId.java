package ru.netology.homework_59.users_microservice.service;


import users.User;

import java.util.Objects;

public class UserWithoutId {
    private String fullName;
    private String deliveryAddress;
    private String phoneNumber;
    private String email;

    public UserWithoutId() {
        this("", "", "", "");
    }

    public UserWithoutId(User user) {
        this(user.getFullName(), user.getDeliveryAddress(), user.getPhoneNumber(), user.getEmail());
    }

    public UserWithoutId(String fullName, String deliveryAddress, String phoneNumber, String email) {
        this.fullName = fullName;
        this.deliveryAddress = deliveryAddress;
        this.phoneNumber = phoneNumber;
        this.email = email;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getDeliveryAddress() {
        return deliveryAddress;
    }

    public void setDeliveryAddress(String deliveryAddress) {
        this.deliveryAddress = deliveryAddress;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNimber) {
        this.phoneNumber = phoneNimber;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        UserWithoutId user = (UserWithoutId) o;
        return Objects.equals(fullName, user.fullName) && Objects.equals(deliveryAddress, user.deliveryAddress) && Objects.equals(phoneNumber, user.phoneNumber) && Objects.equals(email, user.email);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fullName, deliveryAddress, phoneNumber, email);
    }
}
