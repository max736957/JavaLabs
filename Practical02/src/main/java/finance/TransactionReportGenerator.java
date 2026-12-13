package finance;

import java.time.LocalDate;
import java.time.YearMonth;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public abstract class TransactionReportGenerator {
    public static void printTransactions(List<Transaction> transactions) {
        for (Transaction transaction : transactions) {
            System.out.println(transaction);
        }
    }

    public static void printBalanceReport(double totalBalance) {
        System.out.printf("%nЗагальний баланс: %.2f грн%n", totalBalance);
    }

    public static void printTransactionsCountByMonth(String monthYear, int count) {
        System.out.println("Кількість транзакцій за " + monthYear + ": " + count);
    }

    public static void printTopExpensesReport(List<Transaction> topExpenses) {
        System.out.println("\n10 найбільших витрат:");
        for (Transaction expense : topExpenses) {
            System.out.printf("%s | %s: %.2f грн%n",
                    expense.getDate(), expense.getDescription(), -expense.getAmount());
        }
    }

    public static void printPeriodReport(LocalDate from, LocalDate to,
                                         Optional<Transaction> largest,
                                         Optional<Transaction> smallest) {
        System.out.println("\nВитрати за період " + from + " - " + to);
        System.out.println("Найбільша: " + largest.map(Transaction::toString).orElse("немає"));
        System.out.println("Найменша: " + smallest.map(Transaction::toString).orElse("немає"));
    }

    public static void printCategoryReport(Map<String, Double> expenses) {
        printChart("Витрати за категоріями", expenses);
    }

    public static void printMonthlyReport(Map<YearMonth, Double> expenses) {
        printChart("Витрати за місяцями", expenses);
    }

    private static void printChart(String title, Map<?, Double> expenses) {
        System.out.println("\n" + title + " (одна * = 1000 грн):");
        for (Map.Entry<?, Double> entry : expenses.entrySet()) {
            int stars = (int) (entry.getValue() / 1000);
            System.out.printf("%s: %s %.2f грн%n", entry.getKey(),
                    "*".repeat(stars), entry.getValue());
        }
    }
}
