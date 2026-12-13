package shop.threads;

import com.github.javafaker.Faker;
import shop.processing.model.Clothing;
import shop.processing.model.Electronics;
import shop.processing.model.Order;
import shop.processing.model.Product;
import shop.storage.OrderStorage;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Faker faker = new Faker();
        OrderStorage storage = new OrderStorage();
        OrderExecutor executor = new OrderExecutor(storage);
        List<Order<? extends Product>> orders = new ArrayList<>();

        for (int i = 1; i <= 5; i++) {
            Clothing clothing = Clothing.builder()
                    .name(faker.commerce().productName())
                    .price(faker.number().numberBetween(200, 2000))
                    .size("M")
                    .build();

            Electronics electronics = Electronics.builder()
                    .name(faker.commerce().productName())
                    .price(faker.number().numberBetween(1000, 10000))
                    .brand(faker.company().name())
                    .build();

            orders.add(new Order<>(i * 2 - 1, clothing, faker.number().numberBetween(1, 5)));
            orders.add(new Order<>(i * 2, electronics, faker.number().numberBetween(1, 5)));
        }

        orders.forEach(executor::submit);
        executor.finish();

        List<Order<? extends Product>> saved = storage.getOrders();
        System.out.println("\nЗбережені замовлення:");
        saved.forEach(order -> System.out.printf("№%d | %s | %s | %d шт. | %.2f грн%n",
                order.getId(), order.getProduct().getCategory(),
                order.getProduct().getName(), order.getQuantity(), order.getTotal()));

        long clothingCount = saved.stream()
                .filter(order -> order.getProduct() instanceof Clothing)
                .count();

        long electronicsCount = saved.stream()
                .filter(order -> order.getProduct() instanceof Electronics)
                .count();

        System.out.println("\nОдяг: " + clothingCount);
        System.out.println("Електроніка: " + electronicsCount);
        System.out.println("Всього оброблено: " + saved.size());
    }
}
