import java.time.LocalDate;
import java.util.Comparator;

public final class Deposit implements Comparable<Deposit> {
    private final double amount;
    private final LocalDate date;
    private final Account payee;

    public Deposit(double amount, LocalDate date, Account payee) {
        this.amount = amount;
        this.date = date;
        this.payee = payee;
    }
    @Override
    public int compareTo(Deposit other) {
        return Comparator.comparing(Deposit::getDate).compare(this, other);
    }
    public LocalDate getDate() { return date; }
    public static void main(String[] args) {
        Account account = new Account("Ivan");
        Deposit a = new Deposit(100, LocalDate.of(2024, 1, 1), account);
        Deposit b = new Deposit(200, LocalDate.of(2024, 2, 1), account);
        System.out.println("Compare dates: " + a.compareTo(b));
        System.out.println(a.payee.name);
        account.name = "Petro";
        System.out.println(a.payee.name);
    }
}
class Account {
    String name;
    Account(String name) { this.name = name; }
}
