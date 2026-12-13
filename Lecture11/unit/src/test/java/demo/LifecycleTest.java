package demo;

import java.math.BigDecimal;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
public class LifecycleTest {
    static RevenueCalculator calculator;

    @BeforeAll
    static void init() {
        calculator = new RevenueCalculator();
    }

    @BeforeEach
    void resetCalculator() {
        calculator.reset();
    }

    @Test
    void testCalculateRevenue() {
        TicketSale ticket = new TicketSale(10, 20);
        assertEquals(200, calculator.calculate(ticket));
    }

    @AfterAll
    static void cleanup() {
        // Perform necessary cleanup after all tests
        calculator = null;
    }
}
