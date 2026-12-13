package demo;

import java.math.BigDecimal;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

public class TicketRevenueRefactoredTest {

    @Test
    public void oneTicketSoldIsFiftyInRevenue() {
        TicketRevenueRefactored venueRevenue = new TicketRevenueRefactored();
        var expectedRevenue = new BigDecimal("50");
        assertEquals(expectedRevenue, venueRevenue.estimateTotalRevenue(1));
    }

}
