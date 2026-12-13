package demo;

import java.math.BigDecimal;

public class Revenue {
    int calculateRevenue(int ticketsSold) {
        if (ticketsSold < 0 || ticketsSold > 200) {
            throw new IllegalArgumentException("Невірна кількість квитків");
        }
        return 50 * ticketsSold;
    }
}
