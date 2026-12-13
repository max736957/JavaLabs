package shop.processing;

import shop.processing.model.Order;
import shop.processing.model.Product;

public class OrderProcessor<T extends Product> {
    private final Order<T> order;

    public OrderProcessor(Order<T> order) {
        this.order = order;
    }

    public Order<T> process() throws InvalidOrderException {
        if (order == null || order.getProduct() == null) {
            throw new InvalidOrderException("Товар не вказано.");
        }

        Product product = order.getProduct();
        if (product.getName() == null || product.getName().isBlank()) {
            throw new InvalidOrderException("Не вказано назву товару.");
        }
        if (!Double.isFinite(product.getPrice()) || product.getPrice() <= 0
                || order.getQuantity() <= 0 || !Double.isFinite(order.getTotal())) {
            throw new InvalidOrderException("Некоректна ціна або кількість.");
        }

        System.out.println(Thread.currentThread().getName() + ": оброблено замовлення №"
                + order.getId() + " (" + product.getName() + ")");
        return order;
    }
}
