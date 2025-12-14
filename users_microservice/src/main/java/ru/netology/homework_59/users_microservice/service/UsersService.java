package ru.netology.homework_59.users_microservice.service;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import ru.netology.homework_59.users_microservice.repository.UsersRepository;
import users.User;

import java.util.List;

@Service
public class UsersService {
    private final UsersRepository repo;

    public UsersService(UsersRepository repo) {
        this.repo = repo;
    }

    public List<User> getUsers(List<Long> ids) {
        return repo.readUsers(ids);
    }

    public CreatedUserResponse saveUser(UserWithoutId userData) {
        return new CreatedUserResponse(
                repo.saveUser(
                        new User(0, userData.getFullName(), userData.getDeliveryAddress(), userData.getPhoneNumber(), userData.getEmail())
                )
        );
    }

    public ResponseEntity<User> readUser(long id) {
        var res = repo.readUser(id);

        if (res == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        return new ResponseEntity<>(res, HttpStatus.OK);
    }
}
