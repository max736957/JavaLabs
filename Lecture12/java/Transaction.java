import java.time.LocalDateTime;

public record Transaction(String sender, String receiver,
                          int amount, LocalDateTime time)
        implements Comparable<Transaction> {
    public static Transaction of(String sender, String receiver, int amount) {
        return new Transaction(sender, receiver, amount, LocalDateTime.now());
    }
    @Override
    public int compareTo(Transaction other) {
        return time.compareTo(other.time());
    }
}
