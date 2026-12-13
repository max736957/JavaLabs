package shop;

import java.util.List;
import lombok.Getter;
import lombok.Setter;

@Getter
public class Order {
    private final List<Product> products;
    private final double totalPrice;

    @Setter
    private String status;

    public Order(Cart cart) {
        products = List.copyOf(cart.getProducts());
        totalPrice = cart.getTotalPrice();
        status = "Нове";
    }

    @Override
    public String toString() {
        StringBuilder text = new StringBuilder("Замовлення:\n");
        for (Product product : products) {
            text.append(product).append("\n");
        }
        text.append(String.format("Загальна вартість: %.2f грн%n", totalPrice));
        text.append("Статус: ").append(status);
        return text.toString();
    }
}
