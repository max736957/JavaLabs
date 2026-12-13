package demo;

import java.math.BigDecimal;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
import org.mockito.MockMakers;

class MockTest {
    @Test
    public void tenPercentDiscount() {
        Price price = mock(Price.class,
            withSettings().mockMaker(MockMakers.PROXY));
        when(price.getInitialPrice()).thenReturn(new BigDecimal("10"));
        Ticket ticket = new Ticket(price, new BigDecimal("0.9"));
        assertEquals(new BigDecimal("9.0"), ticket.getDiscountPrice());
        verify(price).getInitialPrice();
    }
}
