package shop;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ShopTest {
    @Test
    void cartAddsAndRemovesProducts() {
        Product product = new Product(1, "Ноутбук", 19999.99,
                "Опис", new Category(1, "Електроніка"));
        Cart cart = new Cart();
        cart.addProduct(product);
        cart.addProduct(product);
        assertEquals(39999.98, cart.getTotalPrice(), 0.001);
        assertTrue(cart.removeProduct(product));
        assertEquals(19999.99, cart.getTotalPrice(), 0.001);
        cart.getProducts().clear();
        assertEquals(1, cart.getProducts().size());
    }

    @Test
    void orderRemainsAfterCartIsCleared() {
        Product product = new Product(1, "Навушники", 2499,
                "Опис", new Category(1, "Аксесуари"));
        Cart cart = new Cart();
        cart.addProduct(product);
        Order order = new Order(cart);
        cart.clear();
        assertTrue(cart.getProducts().isEmpty());
        assertEquals(1, order.getProducts().size());
        assertEquals(2499, order.getTotalPrice(), 0.001);
        assertEquals("Нове", order.getStatus());
        order.setStatus("Оплачене");
        assertEquals("Оплачене", order.getStatus());
    }
}
