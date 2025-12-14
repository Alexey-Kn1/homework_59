package orders;

import java.util.Objects;

public class OrderProductsLine {
    private String productName;
    private double quantity;
    private double price;
    private double discount;
    private double vat;

    public OrderProductsLine() {
        this("", 0, 0, 0, 0);
    }

    public OrderProductsLine(String productName, double quantity, double price, double discount, double vat) {
        this.productName = productName;
        this.quantity = quantity;
        this.price = price;
        this.discount = discount;
        this.vat = vat;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public double getQuantity() {
        return quantity;
    }

    public void setQuantity(double quantity) {
        this.quantity = quantity;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public double getDiscount() {
        return discount;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }

    public double getVat() {
        return vat;
    }

    public void setVat(double vat) {
        this.vat = vat;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        OrderProductsLine that = (OrderProductsLine) o;
        return Double.compare(quantity, that.quantity) == 0 && Double.compare(price, that.price) == 0 && Double.compare(discount, that.discount) == 0 && Double.compare(vat, that.vat) == 0 && Objects.equals(productName, that.productName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(productName, quantity, price, discount, vat);
    }
}
