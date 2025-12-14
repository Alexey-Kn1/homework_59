package ru.netology.homework_59.orders_microservice.repository;

import jakarta.transaction.Transactional;
import orders.Order;
import orders.OrderProductsLine;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class OrdersRepository {
    private final NamedParameterJdbcTemplate db;

    public OrdersRepository(NamedParameterJdbcTemplate db) {
        this.db = db;
    }

    public List<Order> readOrders(List<Long> ids) {
        var args = new MapSqlParameterSource();

        var query = """
                select
                	orders.id,
                	orders.user_id,
                	orders.sum,
                	orders.currency,
                	orders_products.name,
                	orders_products.quantity,
                	orders_products.price,
                	orders_products.discount,
                	orders_products.vat
                from orders
                	left join orders_products
                	on orders.id = orders_products.order_id
                order by orders.id, orders_products.name
                """;

        if (ids != null) {
            query = """
                select
                	orders.id,
                	orders.user_id,
                	orders.sum,
                	orders.currency,
                	orders_products.name,
                	orders_products.quantity,
                	orders_products.price,
                	orders_products.discount,
                	orders_products.vat
                from orders
                	left join orders_products
                	on orders.id = orders_products.order_id
                where orders.id in (:ids)
                order by orders.id, orders_products.name
                """;

            args.addValue("ids", ids);
        }

        var ungroupedData = db.query(
                query,
                args,
                (rs, rn) -> new OrderData(
                        rs.getLong("id"),
                        rs.getLong("user_id"),
                        rs.getDouble("sum"),
                        rs.getString("currency"),
                        rs.getString("name"),
                        rs.getLong("quantity"),
                        rs.getLong("price"),
                        rs.getLong("discount"),
                        rs.getLong("vat")
                )
        );

        return groupDataIntoOrders(ungroupedData);
    }

    private static List<Order> groupDataIntoOrders(List<OrderData> ungroupedData) {
        var res = new ArrayList<Order>();
        var products = new ArrayList<OrderProductsLine>();
        OrderData previous = null;

        for (var ud : ungroupedData) {
            if (previous != null && previous.id() != ud.id()) {
                res.add(
                        new Order(
                                previous.id(),
                                previous.userId(),
                                previous.sum(),
                                previous.currency(),
                                products
                        )
                );

                products = new ArrayList<OrderProductsLine>();
            }

            previous = ud;

            if (ud.productName() != null) {
                products.add(
                        new OrderProductsLine(
                                ud.productName(),
                                ud.productQuantity(),
                                ud.productPrice(),
                                ud.productDiscount(),
                                ud.productVat()
                        )
                );
            }
        }

        if (previous != null) {
            res.add(
                    new Order(
                            previous.id(),
                            previous.userId(),
                            previous.sum(),
                            previous.currency(),
                            products
                    )
            );
        }

        return res;
    }

    @Transactional
    public long saveOrder(Order order) {
        KeyHolder keyHolder = new GeneratedKeyHolder();

        var res = db.update(
                """
                        insert into orders (user_id, sum, currency)
                        values (:user_id, :sum, :currency)
                        returning id
                        """,
                new MapSqlParameterSource()
                        .addValue("user_id", order.getUserId())
                        .addValue("sum", order.getSum())
                        .addValue("currency", order.getCurrency()),
                keyHolder
        );

        var createdOrderId = keyHolder.getKey().longValue();

        order.setId(createdOrderId);

        var updateRequestParams = new MapSqlParameterSource();
        var orderProducts = order.getProducts();
        int lineIndex = 0;
        var insertedValues = new ArrayList<String>(orderProducts.size());

        for (var productsLine : orderProducts) {
            insertedValues.add(
                    String.format(
                            "(:order_id%d, :name%d, :quantity%d, :price%d, :discount%d, :vat%d)",
                            lineIndex,
                            lineIndex,
                            lineIndex,
                            lineIndex,
                            lineIndex,
                            lineIndex
                    )
            );

            updateRequestParams = updateRequestParams
                    .addValue("order_id" + lineIndex, createdOrderId)
                    .addValue("name" + lineIndex, productsLine.getProductName())
                    .addValue("quantity" + lineIndex, productsLine.getQuantity())
                    .addValue("price" + lineIndex, productsLine.getPrice())
                    .addValue("discount" + lineIndex, productsLine.getDiscount())
                    .addValue("vat" + lineIndex, productsLine.getVat());

            lineIndex++;
        }

        db.update(
                String.format(
                        """
                                insert into orders_products (order_id, name, quantity, price, discount, vat)
                                values %s
                                """,
                        String.join(", ", insertedValues)
                ),
                updateRequestParams,
                keyHolder
        );

        return createdOrderId;
    }

    public List<Order> searchOrdersByUser(long userId) {
        var ungroupedData = db.query(
                """
                        select
                        	orders.id,
                        	orders.user_id,
                        	orders.sum,
                        	orders.currency,
                        	orders_products.name,
                        	orders_products.quantity,
                        	orders_products.price,
                        	orders_products.discount,
                        	orders_products.vat
                        from orders
                        	left join orders_products
                        	on orders.id = orders_products.order_id
                        where orders.user_id = :user_id
                        order by orders.id, orders_products.name
                        """,
                new MapSqlParameterSource()
                        .addValue("user_id", userId),
                (rs, rn) -> new OrderData(
                        rs.getLong("id"),
                        rs.getLong("user_id"),
                        rs.getDouble("sum"),
                        rs.getString("currency"),
                        rs.getString("name"),
                        rs.getLong("quantity"),
                        rs.getLong("price"),
                        rs.getLong("discount"),
                        rs.getLong("vat")
                )
        );

        return groupDataIntoOrders(ungroupedData);
    }

    private record OrderData(long id, long userId, double sum, String currency, String productName,
                             double productQuantity, long productPrice, long productDiscount, long productVat) {
    }
}
