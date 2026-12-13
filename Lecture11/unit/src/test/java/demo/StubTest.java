package demo;

import java.math.BigDecimal;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

class StubTest {
    @Test
    public void tenPercentDiscount() {
        Price price = new StubPrice(); // Заглушка, що повертає стабільну ціну
        Ticket ticket = new Ticket(price);
        assertEquals(new BigDecimal("9.0"), ticket.getDiscountPrice());
    }
}
