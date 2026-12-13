package calculator;

import org.junit.jupiter.api.Test;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;
import static org.junit.jupiter.api.Assertions.*;

class MainTest {
    private String run(String input) {
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        try (Scanner scanner = new Scanner(input);
             PrintStream out = new PrintStream(output, true, StandardCharsets.UTF_8)) {
            Main.run(scanner, out);
        }
        return output.toString(StandardCharsets.UTF_8);
    }

    @Test
    void testInvalidNumber() {
        String result = run("abc\n2\n+\n");
        assertTrue(result.contains("потрібно ввести число"));
        assertTrue(result.contains("Обробку запиту завершено."));
    }

    @Test
    void testDivisionByZero() {
        String result = run("5\n0\n/\n");
        assertTrue(result.contains("Ділення на нуль неможливе."));
        assertTrue(result.contains("Обробку запиту завершено."));
    }

    @Test
    void testInvalidOperation() {
        String result = run("5\n2\n%\n");
        assertTrue(result.contains("Невідома операція."));
        assertTrue(result.contains("Обробку запиту завершено."));
    }

    @Test
    void testSuccessfulRequest() {
        String result = run("5\n2\n/\n");
        assertTrue(result.contains("Результат: 2.5"));
        assertTrue(result.contains("Обробку запиту завершено."));
    }

    @Test
    void testNonFiniteNumber() {
        String result = run("NaN\n2\n+\n");
        assertTrue(result.contains("Числа повинні бути скінченними."));
        assertTrue(result.contains("Обробку запиту завершено."));
    }
}
