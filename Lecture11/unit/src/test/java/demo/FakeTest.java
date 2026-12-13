package demo;

import java.math.BigDecimal;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

class FakeTest {
    @Test void insertAndFind() {
        TicketDatabase db = new FakeTicketDatabase();
        Ticket ticket = new Ticket("Вася", new BigDecimal("10"));
        db.insert(ticket);
        assertEquals(1, db.count());
        assertSame(ticket, db.findByName("Вася"));
        assertNull(db.findByName("Іван"));
    }
}
