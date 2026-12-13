package demo;

import java.math.BigDecimal;

public class TicketRevenue {
    private static final int TICKET_PRICE = 50;
    public BigDecimal estimateTotalRevenue(int numberOfTicketsSold) {
        if (numberOfTicketsSold < 0 || numberOfTicketsSold > 100) {
            throw new IllegalArgumentException("Невірна кількість квитків");
        }
        return BigDecimal.valueOf((long) TICKET_PRICE * numberOfTicketsSold);
    }
}
