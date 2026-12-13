package demo;

import java.math.BigDecimal;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

public class TicketRevenueGreenTest {

    @Test
    public void oneTicketSoldIsFiftyInRevenue() {
        TicketRevenueGreen venueRevenue = new TicketRevenueGreen();
        var expectedRevenue = new BigDecimal("50");
        assertEquals(expectedRevenue, venueRevenue.estimateTotalRevenue(1));
    }

}
