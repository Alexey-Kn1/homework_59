package ru.netology.homework_59.bffmicroservice.service;

import com.google.gson.Gson;
import orders.Order;
import org.springframework.core.env.Environment;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import ru.netology.homework_59.bffmicroservice.model.OrderWithUser;
import ru.netology.homework_59.bffmicroservice.model.OrdersListWithUser;
import users.User;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

@Service
public class BffService {
    private final Environment env;

    public BffService(Environment env) {
        this.env = env;
    }

    public ResponseEntity<User> getUserById(long id) throws Exception {
        var request = HttpRequest.newBuilder(new URI(env.getProperty("users_microservice_endpoint") + "/" + id))
                .GET()
                .build();

        HttpResponse<String> response;

        try (var client = HttpClient.newHttpClient()) {
            response = client.send(request, HttpResponse.BodyHandlers.ofString());
        }

        if (response.statusCode() != HttpStatus.OK.value()) {
            return new ResponseEntity<>(HttpStatus.valueOf(response.statusCode()));
        }

        return new ResponseEntity<>(
                new Gson().fromJson(response.body(), User.class),
                HttpStatus.OK
        );
    }

    public ResponseEntity<OrderWithUser> getOrder(long id) throws Exception {
        try (var client = HttpClient.newHttpClient()) {
            var gson = new Gson();

            var request = HttpRequest.newBuilder(new URI(env.getProperty("orders_microservice_endpoint") + "/" + id))
                    .GET()
                    .build();

            HttpResponse<String> response;

            response = client.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() != HttpStatus.OK.value()) {
                return new ResponseEntity<>(HttpStatus.valueOf(response.statusCode()));
            }

            var order = gson.fromJson(response.body(), Order.class);

            request = HttpRequest.newBuilder(new URI(env.getProperty("users_microservice_endpoint") + "/" + order.getUserId()))
                    .GET()
                    .build();

            response = client.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() != HttpStatus.OK.value()) {
                return new ResponseEntity<>(HttpStatus.valueOf(response.statusCode()));
            }

            var user = gson.fromJson(response.body(), User.class);

            return new ResponseEntity<>(
                    new OrderWithUser(order, user),
                    HttpStatus.OK
            );
        }
    }

    public ResponseEntity<List<OrderWithUser>> getOrders(List<Long> ids) throws Exception {
        try (var client = HttpClient.newHttpClient()) {
            var gson = new Gson();

            var request = HttpRequest.newBuilder(new URI(env.getProperty("orders_microservice_endpoint")))
                    .method("GET", HttpRequest.BodyPublishers.ofString(gson.toJson(ids)))
                    .setHeader("Content-Type", "application/json")
                    .build();

            HttpResponse<String> response;

            response = client.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() != HttpStatus.OK.value()) {
                return new ResponseEntity<>(HttpStatus.valueOf(response.statusCode()));
            }

            var orders = List.of(gson.fromJson(response.body(), Order[].class));

            var usersIds = new ArrayList<Long>(orders.size());

            for (var order : orders) {
                usersIds.add(order.getUserId());
            }

            request = HttpRequest.newBuilder(new URI(env.getProperty("users_microservice_endpoint")))
                    .method("GET", HttpRequest.BodyPublishers.ofString(gson.toJson(usersIds)))
                    .setHeader("Content-Type", "application/json")
                    .build();

            response = client.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() != HttpStatus.OK.value()) {
                return new ResponseEntity<>(HttpStatus.valueOf(response.statusCode()));
            }

            var users = List.of(gson.fromJson(response.body(), User[].class));

            var usersByIds = new HashMap<Long, User>();

            for (var user : users) {
                usersByIds.put(user.getId(), user);
            }

            var ordersWithUsers = new ArrayList<OrderWithUser>(orders.size());

            for (var order : orders) {
                ordersWithUsers.add(
                        new OrderWithUser(order, usersByIds.get(order.getUserId()))
                );
            }

            return new ResponseEntity<>(
                    ordersWithUsers,
                    HttpStatus.OK
            );
        }
    }

    public ResponseEntity<OrdersListWithUser> getOrdersByUser(long id) throws Exception {
        try (var client = HttpClient.newHttpClient()) {

            var request = HttpRequest.newBuilder(new URI(env.getProperty("orders_microservice_endpoint") + "/by-user/" + id))
                    .GET()
                    .build();

            HttpResponse<String> response;

            response = client.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() != HttpStatus.OK.value()) {
                return new ResponseEntity<>(HttpStatus.valueOf(response.statusCode()));
            }

            var gson = new Gson();

            var orders = List.of(gson.fromJson(response.body(), Order[].class));

            request = HttpRequest.newBuilder(new URI(env.getProperty("users_microservice_endpoint") + "/" + id))
                    .GET()
                    .build();

            response = client.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() != HttpStatus.OK.value()) {
                return new ResponseEntity<>(HttpStatus.valueOf(response.statusCode()));
            }

            var user = gson.fromJson(response.body(), User.class);

            return new ResponseEntity<>(
                    new OrdersListWithUser(user, orders),
                    HttpStatus.OK
            );
        }
    }
}
