package demo;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ExceptionTest {

    static RevenueCalculator calculator = new RevenueCalculator();

    @Test
    public void nullThrows() {
        assertThrows(IllegalArgumentException.class, () -> {
            calculator.calculate(null);
        });
    }
}
