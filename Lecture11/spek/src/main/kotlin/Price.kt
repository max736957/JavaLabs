import java.math.BigDecimal
interface Price { val initialPrice: BigDecimal }
class StubPrice : Price {
    override val initialPrice: BigDecimal get() = BigDecimal(10)
}
class InMemoryCachedPrice(price: Price) : Price {
    override val initialPrice: BigDecimal by lazy { price.initialPrice }
}
