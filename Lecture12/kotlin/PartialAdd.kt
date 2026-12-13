fun add(x: Int, y: Int): Int = x + y
fun partialAdd(x: Int): (Int) -> Int = { y -> add(x, y) }
fun main() {
    val addOne = partialAdd(1)
    println(addOne(1))
    println(addOne(2))
}
