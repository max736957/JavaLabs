package demo;

import java.math.BigDecimal;

public class Ticket {
    private final String name;
    private final Price price;
    private final BigDecimal factor;

    public Ticket(String name, BigDecimal price) {
        this(name, () -> price, new BigDecimal("0.9"));
    }
    public Ticket(Price price) {
        this("", price, new BigDecimal("0.9"));
    }
    public Ticket(Price price, BigDecimal factor) {
        this("", price, factor);
    }
    private Ticket(String name, Price price, BigDecimal factor) {
        this.name = name;
        this.price = price;
        this.factor = factor;
    }
    public String getName() { return name; }
    public BigDecimal getDiscountPrice() {
        return price.getInitialPrice().multiply(factor);
    }
}
