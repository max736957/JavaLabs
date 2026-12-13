import java.util.concurrent.atomic.AtomicInteger;
public class AtomicAccount {
    private final AtomicInteger balance;
    public AtomicAccount(int initialBalance) {
        if (initialBalance < 0) throw new IllegalArgumentException();
        balance = new AtomicInteger(initialBalance);
    }
    public void deposit(int amount) {
        if (amount <= 0) throw new IllegalArgumentException();
        balance.addAndGet(amount);
    }
    public int getBalance() { return balance.get(); }
    public static void main(String[] args) {
        AtomicAccount account = new AtomicAccount(100);
        account.deposit(50);
        System.out.println("Balance: " + account.getBalance());
    }
}
