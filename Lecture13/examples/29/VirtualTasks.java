import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;
public class VirtualTasks {
    public static void main(String[] args) {
        AtomicInteger completed = new AtomicInteger();
        try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {
            for (int i = 0; i < 20_000; i++) {
                executor.submit(() -> {
                    try {
                        Thread.sleep(100);
                        completed.incrementAndGet();
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                });
            }
        }
        System.out.println("Completed tasks: " + completed.get());
    }
}
