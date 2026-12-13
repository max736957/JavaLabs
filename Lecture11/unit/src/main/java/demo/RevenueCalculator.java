package demo;

public class RevenueCalculator {
    private int calculations;
    private boolean running;
    public void reset() { calculations = 0; }
    public void start() { running = true; }
    public void stop() { running = false; }
    public int calculate(TicketSale ticket) {
        if (ticket == null) throw new IllegalArgumentException("Ticket is null");
        calculations++;
        return ticket.quantity() * ticket.price();
    }
}
