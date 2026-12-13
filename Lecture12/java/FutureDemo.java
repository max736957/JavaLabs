import java.util.concurrent.CompletableFuture;
public class FutureDemo {

    public static void main(String[] args) throws Exception {
        CompletableFuture<Integer> future = CompletableFuture.supplyAsync(() -> {
            return 42;
        });
        CompletableFuture<Integer> f2 = future.thenApply(x -> x + 1);
        CompletableFuture<Integer> f3 = future.thenApplyAsync(x -> x * 3);
        System.out.println("F2: " + f2.get());
        System.out.println("F3: " + f3.get());
    }
}
