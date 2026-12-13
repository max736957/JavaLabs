import java.math.BigDecimal
fun main() {
    val cached = InMemoryCachedPrice(StubPrice())
    check(cached.initialPrice == BigDecimal(10))
    println("PASS: initialPrice = ${cached.initialPrice}")
    check(cached.initialPrice === cached.initialPrice)
    println("PASS: same object on repeated access")
}
