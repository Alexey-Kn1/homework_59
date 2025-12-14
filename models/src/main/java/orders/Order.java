package orders;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Order {
    private long id;
    private long userId;
    private double sum;
    private String currency;
    private List<OrderProductsLine> products;

    public Order() {
        this(0, 0, 0, "", new ArrayList<>());
    }

    public Order(long id, long userId, double sum, String currency, List<OrderProductsLine> products) {
        this.id = id;
        this.userId = userId;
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
        Order order = (Order) o;
        return id == order.id && userId == order.userId && Double.compare(sum, order.sum) == 0 && Objects.equals(currency, order.currency) && Objects.equals(products, order.products);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, userId, sum, currency, products);
    }
}
