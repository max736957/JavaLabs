import java.lang.invoke.*;
public class VarHandleExample {
    private volatile int balance;
    private static final VarHandle BALANCE_HANDLE;
    static {
        try {
            BALANCE_HANDLE = MethodHandles.lookup()
                .findVarHandle(VarHandleExample.class, "balance", int.class);
        } catch (ReflectiveOperationException e) { throw new Error(e); }
    }
    public void deposit(int amount) {
        int currentBalance;
        do {
            currentBalance = (int) BALANCE_HANDLE.getVolatile(this);
        } while (!BALANCE_HANDLE.compareAndSet(this, currentBalance, currentBalance + amount));
    }
    public static void main(String[] args) {
        VarHandleExample account = new VarHandleExample();
        account.deposit(100);
        account.deposit(25);
        System.out.println("Balance: " + account.balance);
    }
}
