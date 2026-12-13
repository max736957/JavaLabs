package demo;

import java.math.BigDecimal;

public class StubPrice implements Price {
    public BigDecimal getInitialPrice() { return new BigDecimal("10"); }
}
