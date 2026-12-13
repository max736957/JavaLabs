import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.concurrent.ForkJoinPool;

public class TransactionDemo {
    public static void main(String[] args) {
        Transaction[] data = new Transaction[64];
        LocalDateTime start = LocalDateTime.of(2024, 11, 14, 12, 0);
        for (int i = 0; i < data.length; i++) {
            data[i] = new Transaction("Ivan", "Petro", i + 1,
                    start.plusSeconds(data.length - i));
        }
        Transaction[] expected = data.clone();
        Arrays.sort(expected);
        try (var pool = new ForkJoinPool(4)) {
            pool.invoke(new TransactionSorter(data, 0, data.length));
        }
        System.out.println("Transactions: " + data.length);
        System.out.println("First: " + data[0].time());
        System.out.println("Last: " + data[63].time());
        System.out.println("Sorted correctly: " + Arrays.equals(data, expected));
        if (!Arrays.equals(data, expected)) throw new AssertionError();
    }
}
