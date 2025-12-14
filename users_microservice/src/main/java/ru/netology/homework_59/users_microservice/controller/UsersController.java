package ru.netology.homework_59.users_microservice.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.netology.homework_59.users_microservice.service.CreatedUserResponse;
import ru.netology.homework_59.users_microservice.service.UserWithoutId;
import ru.netology.homework_59.users_microservice.service.UsersService;
import users.User;

import java.util.List;

@RestController
@RequestMapping("/api")
public class UsersController {
    private final UsersService service;

    public UsersController(UsersService service) {
        this.service = service;
    }

    @GetMapping("/users/{id}")
    public ResponseEntity<User> getUserById(@PathVariable long id) {
        return service.readUser(id);
    }

    @GetMapping("/users")
    public List<User> getUsers(@RequestBody(required = false) List<Long> ids) {
        return service.getUsers(ids);
    }

    @PostMapping("/users")
    public CreatedUserResponse addUser(@RequestBody UserWithoutId userData) {
        return service.saveUser(userData);
    }
}
