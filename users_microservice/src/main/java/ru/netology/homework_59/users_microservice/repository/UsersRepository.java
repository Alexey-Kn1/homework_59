package ru.netology.homework_59.users_microservice.repository;

import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;
import users.User;

import java.util.ArrayList;
import java.util.List;

@Repository
public class UsersRepository {
    private final NamedParameterJdbcTemplate db;

    public UsersRepository(NamedParameterJdbcTemplate db) {
        this.db = db;
    }

    public long saveUser(User user) {
        KeyHolder keyHolder = new GeneratedKeyHolder();

        var res = db.update(
                """
                        insert into users (full_name, delivery_address, phone_number, email)
                        values
                        (:full_name, :delivery_address, :phone_number, :email)
                        returning id
                        """,
                new MapSqlParameterSource()
                        .addValue("full_name", user.getFullName())
                        .addValue("delivery_address", user.getDeliveryAddress())
                        .addValue("phone_number", user.getPhoneNumber())
                        .addValue("email", user.getEmail()),
                keyHolder
        );

        var id = keyHolder.getKey().longValue();

        user.setId(id);

        return id;
    }

    public User readUser(long id) {
        var res = db.query(
                """
                        select id, full_name, delivery_address, phone_number, email
                        from users
                        where id = :user_id
                        """,
                new MapSqlParameterSource()
                        .addValue("user_id", id),
                (rs, rowNum) -> new User(
                        rs.getLong("id"),
                        rs.getString("full_name"),
                        rs.getString("delivery_address"),
                        rs.getString("phone_number"),
                        rs.getString("email")
                )
        );

        return res.isEmpty() ? null : res.getFirst();
    }

    public List<User> readUsers(List<Long> ids) {
        if (ids == null) {
            return db.query(
                    """
                            select id, full_name, delivery_address, phone_number, email
                            from users
                            """,
                    (rs, rowNum) -> new User(
                            rs.getLong("id"),
                            rs.getString("full_name"),
                            rs.getString("delivery_address"),
                            rs.getString("phone_number"),
                            rs.getString("email")
                    )
            );
        } else if (ids.isEmpty()) {
            return new ArrayList<>();
        } else {
            return db.query(
                    """
                            select id, full_name, delivery_address, phone_number, email
                            from users
                            where id in (:ids)
                            """,
                    new MapSqlParameterSource()
                            .addValue("ids", ids),
                    (rs, rowNum) -> new User(
                            rs.getLong("id"),
                            rs.getString("full_name"),
                            rs.getString("delivery_address"),
                            rs.getString("phone_number"),
                            rs.getString("email")
                    )
            );
        }
    }
}
