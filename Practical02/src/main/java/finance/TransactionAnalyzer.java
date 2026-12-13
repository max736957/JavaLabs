package finance;

import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.*;
import java.util.stream.Collectors;

public abstract class TransactionAnalyzer {
    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("dd-MM-yyyy");
    private static final DateTimeFormatter MONTH_FORMAT = DateTimeFormatter.ofPattern("MM-yyyy");

    private static LocalDate parseDate(String date) {
        try {
            return LocalDate.parse(date, DATE_FORMAT);
        } catch (DateTimeParseException e) {
            return LocalDate.parse(date);
        }
    }

    public static double calculateTotalBalance(List<Transaction> transactions) {
        double balance = 0;
        for (Transaction transaction : transactions) {
            balance += transaction.getAmount();
        }
        return balance;
    }

    public static int countTransactionsByMonth(List<Transaction> transactions, String monthYear) {
        YearMonth month = YearMonth.parse(monthYear, MONTH_FORMAT);
        int count = 0;
        for (Transaction transaction : transactions) {
            if (YearMonth.from(parseDate(transaction.getDate())).equals(month)) count++;
        }
        return count;
    }

    public static List<Transaction> findTopExpenses(List<Transaction> transactions) {
        return transactions.stream()
                .filter(t -> t.getAmount() < 0)
                .sorted(Comparator.comparingDouble(Transaction::getAmount))
                .limit(10)
                .collect(Collectors.toList());
    }

    private static List<Transaction> expensesByPeriod(List<Transaction> transactions,
                                                     LocalDate from, LocalDate to) {
        return transactions.stream()
                .filter(t -> t.getAmount() < 0)
                .filter(t -> {
                    LocalDate date = parseDate(t.getDate());
                    return !date.isBefore(from) && !date.isAfter(to);
                })
                .collect(Collectors.toList());
    }

    public static Optional<Transaction> findLargestExpense(List<Transaction> transactions,
                                                            LocalDate from, LocalDate to) {
        return expensesByPeriod(transactions, from, to).stream()
                .min(Comparator.comparingDouble(Transaction::getAmount));
    }

    public static Optional<Transaction> findSmallestExpense(List<Transaction> transactions,
                                                             LocalDate from, LocalDate to) {
        return expensesByPeriod(transactions, from, to).stream()
                .max(Comparator.comparingDouble(Transaction::getAmount));
    }

    public static Map<String, Double> expensesByCategory(List<Transaction> transactions) {
        Map<String, Double> result = new TreeMap<>();
        for (Transaction t : transactions) {
            if (t.getAmount() < 0) result.merge(t.getDescription(), -t.getAmount(), Double::sum);
        }
        return result;
    }

    public static Map<YearMonth, Double> expensesByMonth(List<Transaction> transactions) {
        Map<YearMonth, Double> result = new TreeMap<>();
        for (Transaction t : transactions) {
            if (t.getAmount() < 0) {
                YearMonth month = YearMonth.from(parseDate(t.getDate()));
                result.merge(month, -t.getAmount(), Double::sum);
            }
        }
        return result;
    }
}
