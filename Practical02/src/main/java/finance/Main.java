package finance;

import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        String filePath = args.length > 0 ? args[0] : "https://informer.com.ua/dut/java/pr2.csv";
        try {
            LocalDate from = args.length > 1 ? LocalDate.parse(args[1]) : LocalDate.of(2024, 1, 1);
            LocalDate to = args.length > 2 ? LocalDate.parse(args[2]) : from.withDayOfMonth(from.lengthOfMonth());
            if (from.isAfter(to)) {
                System.out.println("Початкова дата не може бути пізніше кінцевої.");
                return;
            }

            List<Transaction> transactions = TransactionCSVReader.readTransactions(filePath);
            String monthYear = from.format(DateTimeFormatter.ofPattern("MM-yyyy"));

            TransactionReportGenerator.printTransactions(transactions);
            TransactionReportGenerator.printBalanceReport(
                    TransactionAnalyzer.calculateTotalBalance(transactions));
            TransactionReportGenerator.printTransactionsCountByMonth(monthYear,
                    TransactionAnalyzer.countTransactionsByMonth(transactions, monthYear));
            TransactionReportGenerator.printTopExpensesReport(
                    TransactionAnalyzer.findTopExpenses(transactions));
            TransactionReportGenerator.printPeriodReport(from, to,
                    TransactionAnalyzer.findLargestExpense(transactions, from, to),
                    TransactionAnalyzer.findSmallestExpense(transactions, from, to));
            TransactionReportGenerator.printCategoryReport(
                    TransactionAnalyzer.expensesByCategory(transactions));
            TransactionReportGenerator.printMonthlyReport(
                    TransactionAnalyzer.expensesByMonth(transactions));
        } catch (IOException e) {
            System.out.println("Помилка читання CSV: " + e.getMessage());
            System.out.println("Для перевірки можна запустити програму з файлом sample.csv.");
        } catch (IllegalArgumentException | java.time.DateTimeException e) {
            System.out.println("Помилка даних: " + e.getMessage());
        }
    }
}
