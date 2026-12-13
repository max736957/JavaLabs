package shop.storage;

import shop.processing.model.Order;
import shop.processing.model.Product;
import shop.storage.internal.OrderBuffer;
import java.util.List;

public class OrderStorage {
    private final OrderBuffer buffer = new OrderBuffer();

    public <T extends Product> void save(Order<T> order) {
        buffer.add(order);
    }

    public List<Order<? extends Product>> getOrders() {
        return buffer.getOrders();
    }
}
