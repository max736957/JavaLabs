package demo;
import java.math.BigDecimal;
public class LocalChecks {
    static void equal(Object expected, Object actual) {
        if (!expected.equals(actual)) throw new AssertionError("Expected " + expected + ", actual " + actual);
        System.out.println("PASS: " + actual);
    }
    static void invalid(Runnable action) {
        try { action.run(); } catch (IllegalArgumentException e) {
            System.out.println("PASS: " + e.getMessage()); return;
        }
        throw new AssertionError("Expected IllegalArgumentException");
    }
    public static void main(String[] args) {
        BigDecimal fifty = new BigDecimal("50");
        switch (args[0]) {
            case "revenue" -> {
                Revenue r = new Revenue();
                equal(500, r.calculateRevenue(10));
                equal(10000, r.calculateRevenue(200));
                invalid(() -> r.calculateRevenue(201));
                invalid(() -> r.calculateRevenue(-1));
            }
            case "red" -> equal(fifty, new TicketRevenueRed().estimateTotalRevenue(1));
            case "green" -> equal(fifty, new TicketRevenueGreen().estimateTotalRevenue(1));
            case "refactor" -> equal(new BigDecimal("500"), new TicketRevenueRefactored().estimateTotalRevenue(10));
            case "bounds" -> {
                TicketRevenue r = new TicketRevenue();
                invalid(() -> r.estimateTotalRevenue(-1));
                equal(BigDecimal.ZERO, r.estimateTotalRevenue(0));
                equal(fifty, r.estimateTotalRevenue(1));
                equal(new BigDecimal("500"), r.estimateTotalRevenue(10));
                equal(new BigDecimal("5000"), r.estimateTotalRevenue(100));
                invalid(() -> r.estimateTotalRevenue(101));
            }
            case "dummy" -> equal(new BigDecimal("9.0"), new Ticket("Вася", new BigDecimal("10")).getDiscountPrice());
            case "stub" -> equal(new BigDecimal("9.0"), new Ticket(new StubPrice()).getDiscountPrice());
            case "fake" -> {
                TicketDatabase db = new FakeTicketDatabase();
                Ticket ticket = new Ticket("Вася", BigDecimal.TEN);
                db.insert(ticket);
                equal(1, db.count());
                equal(ticket.getName(), db.findByName("Вася").getName());
                equal(true, db.findByName("Іван") == null);
            }
            case "calculator" -> {
                RevenueCalculator c = new RevenueCalculator();
                c.reset();
                equal(200, c.calculate(new TicketSale(10, 20)));
                c.start();
                equal(450, c.calculate(new TicketSale(15, 30)));
                c.stop();
                invalid(() -> c.calculate(null));
            }
        }
    }
}
