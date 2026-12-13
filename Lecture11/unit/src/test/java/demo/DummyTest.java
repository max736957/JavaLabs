package demo;

import java.math.BigDecimal;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

class DummyTest {
    @Test
    public void tenPercentDiscount() {
        String dummyName = "Вася";
        Ticket ticket = new Ticket(dummyName, new BigDecimal("10"));
        assertEquals(new BigDecimal("9.0"), ticket.getDiscountPrice());
    }
}
