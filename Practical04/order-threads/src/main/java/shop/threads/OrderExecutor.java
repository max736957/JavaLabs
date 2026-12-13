package shop.threads;

import shop.processing.InvalidOrderException;
import shop.processing.OrderProcessor;
import shop.processing.model.Order;
import shop.processing.model.Product;
import shop.storage.OrderStorage;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;

class OrderExecutor {
    private final ExecutorService executor = Executors.newFixedThreadPool(3);
    private final List<Future<?>> tasks = new ArrayList<>();
    private final OrderStorage storage;

    OrderExecutor(OrderStorage storage) {
        this.storage = storage;
    }

    <T extends Product> void submit(Order<T> order) {
        OrderProcessor<T> processor = new OrderProcessor<>(order);
        Callable<Order<T>> action = processor::process;

        tasks.add(executor.submit(() -> {
            try {
                storage.save(action.call());
            } catch (InvalidOrderException e) {
                System.out.println("Помилка замовлення: " + e.getMessage());
            }
            return null;
        }));
    }

    void finish() {
        executor.shutdown();
        try {
            for (Future<?> task : tasks) {
                try {
                    task.get();
                } catch (ExecutionException e) {
                    System.out.println("Помилка потоку: " + e.getCause().getMessage());
                }
            }
        } catch (InterruptedException e) {
            executor.shutdownNow();
            Thread.currentThread().interrupt();
        }
    }
}
