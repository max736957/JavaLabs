package demo;
import org.junit.Test;
import static org.junit.Assert.assertEquals;
public class LegacyRevenueTest {
    @Test public void calculate() {
        assertEquals(200, new RevenueCalculator().calculate(new TicketSale(10, 20)));
    }
}
