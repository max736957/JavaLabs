import java.lang.invoke.*;
public class StudentAccount {
    private volatile int balance;
    private static final VarHandle BALANCE;
    static {
        try {
            BALANCE = MethodHandles.lookup().findVarHandle(StudentAccount.class, "balance", int.class);
        } catch (ReflectiveOperationException ex) { throw new ExceptionInInitializerError(ex); }
    }
    public void deposit(int amount) {
        if (amount <= 0) throw new IllegalArgumentException();
        BALANCE.getAndAdd(this, amount);
    }
    public int getBalance() { return (int) BALANCE.getVolatile(this); }
    public static void main(String[] args) throws InterruptedException {
        StudentAccount account = new StudentAccount();
        Thread a = new Thread(() -> account.deposit(100));
        Thread b = new Thread(() -> account.deposit(200));
        a.start(); b.start(); a.join(); b.join();
        System.out.println("Balance: " + account.getBalance());
    }
}
