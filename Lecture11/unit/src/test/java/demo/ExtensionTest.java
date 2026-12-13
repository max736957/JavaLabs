package demo;

import java.math.BigDecimal;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.extension.*;

class RevenueCalculatorExtension
        implements BeforeEachCallback, AfterEachCallback {
    private final RevenueCalculator calculator;
    RevenueCalculatorExtension(RevenueCalculator calculator) {
        this.calculator = calculator;
    }
    RevenueCalculator calculator() { return calculator; }
    @Override
    public void beforeEach(ExtensionContext context) {
        calculator.reset();
        calculator.start();
    }
    @Override
    public void afterEach(ExtensionContext context) {
        calculator.stop();
    }
}
public class ExtensionTest {
    @RegisterExtension
    RevenueCalculatorExtension ext =
        new RevenueCalculatorExtension(new RevenueCalculator());
    @Test void testCalculateRevenue() {
        TicketSale ticket = new TicketSale(15, 30);
        assertEquals(450, ext.calculator().calculate(ticket));
    }
    @Test void testInvalidRevenue() {
        assertThrows(IllegalArgumentException.class,
            () -> ext.calculator().calculate(null));
    }
}
