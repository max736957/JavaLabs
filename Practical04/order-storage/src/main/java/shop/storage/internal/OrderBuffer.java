package shop.storage.internal;

import shop.processing.model.Order;
import shop.processing.model.Product;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

public class OrderBuffer {
    private final Queue<Order<? extends Product>> orders = new ConcurrentLinkedQueue<>();

    public void add(Order<? extends Product> order) {
        orders.add(order);
    }

    public List<Order<? extends Product>> getOrders() {
        return List.copyOf(orders);
    }
}
