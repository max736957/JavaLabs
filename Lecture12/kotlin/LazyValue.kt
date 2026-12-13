fun main() {
    val value by lazy {
        println("Calculating")
        42
    }
    println("Before access")
    println(value)
    println(value)
}
