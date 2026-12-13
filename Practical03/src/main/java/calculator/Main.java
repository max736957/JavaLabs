package calculator;

import java.io.PrintStream;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            run(scanner, System.out);
        }
    }

    static void run(Scanner scanner, PrintStream out) {
        Calculator calculator = new Calculator();

        try {
            out.println("Введіть перше число:");
            double a = Double.parseDouble(scanner.nextLine().trim().replace(',', '.'));

            out.println("Введіть друге число:");
            double b = Double.parseDouble(scanner.nextLine().trim().replace(',', '.'));

            out.println("Виберіть операцію (+, -, *, /):");
            String operation = scanner.nextLine().trim();

            double result;
            switch (operation) {
                case "+":
                    result = calculator.add(a, b);
                    break;
                case "-":
                    result = calculator.subtract(a, b);
                    break;
                case "*":
                    result = calculator.multiply(a, b);
                    break;
                case "/":
                    result = calculator.divide(a, b);
                    break;
                default:
                    throw new InvalidInputException("Невідома операція.");
            }
            out.println("Результат: " + result);
        } catch (NumberFormatException e) {
            out.println("Помилка: потрібно ввести число.");
        } catch (ArithmeticException | InvalidInputException e) {
            out.println("Помилка: " + e.getMessage());
        } catch (NoSuchElementException e) {
            out.println("Помилка: не всі дані введено.");
        } finally {
            out.println("Обробку запиту завершено.");
        }
    }
}
