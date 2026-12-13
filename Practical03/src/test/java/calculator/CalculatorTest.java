package calculator;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {
    private final Calculator calculator = new Calculator();

    @Test
    void testOperations() throws InvalidInputException {
        assertEquals(5.5, calculator.add(2.5, 3), 0.0001);
        assertEquals(-2, calculator.subtract(3, 5), 0.0001);
        assertEquals(-12, calculator.multiply(-3, 4), 0.0001);
        assertEquals(2.5, calculator.divide(5, 2), 0.0001);
    }

    @Test
    void testDivisionByZero() {
        assertThrows(ArithmeticException.class, () -> calculator.divide(5, 0));
        assertThrows(ArithmeticException.class, () -> calculator.divide(5, -0.0));
    }

    @Test
    void testInvalidInput() {
        assertThrows(InvalidInputException.class, () -> calculator.add(Double.NaN, 1));
        assertThrows(InvalidInputException.class, () -> calculator.subtract(1, Double.POSITIVE_INFINITY));
        assertThrows(InvalidInputException.class, () -> calculator.multiply(Double.NEGATIVE_INFINITY, 2));
        assertThrows(InvalidInputException.class, () -> calculator.divide(1, Double.NaN));
    }
}
