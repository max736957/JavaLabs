package finance;

import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.ArrayList;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class TransactionAnalyzerTest {
    @Test
    void testCalculateTotalBalance() {
        List<Transaction> transactions = List.of(
                new Transaction("2023-01-01", 100, "Дохід"),
                new Transaction("2023-01-02", -50, "Витрата"),
                new Transaction("2023-01-03", 150, "Дохід"));
        assertEquals(200.0, TransactionAnalyzer.calculateTotalBalance(transactions), 0.001);
    }

    @Test
    void testCountTransactionsByMonth() {
        List<Transaction> transactions = List.of(
                new Transaction("01-02-2023", 50, "Дохід"),
                new Transaction("15-02-2023", -20, "Витрата"),
                new Transaction("05-03-2023", 100, "Дохід"));
        assertEquals(2, TransactionAnalyzer.countTransactionsByMonth(transactions, "02-2023"));
        assertEquals(1, TransactionAnalyzer.countTransactionsByMonth(transactions, "03-2023"));
        assertEquals(0, TransactionAnalyzer.countTransactionsByMonth(transactions, "04-2023"));
    }

    @Test
    void testFindTopExpenses() {
        List<Transaction> transactions = new ArrayList<>();
        for (int i = 1; i <= 12; i++) {
            transactions.add(new Transaction("01-01-2024", -i * 100, "Витрата"));
        }
        transactions.add(new Transaction("01-01-2024", 5000, "Дохід"));
        List<Transaction> top = TransactionAnalyzer.findTopExpenses(transactions);
        assertEquals(10, top.size());
        for (int i = 0; i < 10; i++) {
            assertEquals(-1200 + i * 100, top.get(i).getAmount(), 0.001);
        }
    }

    @Test
    void testPeriodAndGroups() {
        List<Transaction> transactions = List.of(
                new Transaction("01-01-2024", -1000, "Оренда"),
                new Transaction("15-01-2024", -200, "Продукти"),
                new Transaction("31-01-2024", -300, "Продукти"),
                new Transaction("01-02-2024", -2000, "Оренда"),
                new Transaction("01-01-2024", 5000, "Дохід"));
        LocalDate from = LocalDate.of(2024, 1, 1);
        LocalDate to = LocalDate.of(2024, 1, 31);
        assertEquals(-1000, TransactionAnalyzer.findLargestExpense(transactions, from, to)
                .orElseThrow().getAmount(), 0.001);
        assertEquals(-200, TransactionAnalyzer.findSmallestExpense(transactions, from, to)
                .orElseThrow().getAmount(), 0.001);
        assertEquals(500.0, TransactionAnalyzer.expensesByCategory(transactions)
                .get("Продукти"), 0.001);
        assertEquals(1500.0, TransactionAnalyzer.expensesByMonth(transactions)
                .get(YearMonth.of(2024, 1)), 0.001);
    }
}
