data class Point(val x: Int, val y: Int)
fun main() {
    val point = Point(10, 20)
    val newPoint = point.copy(x = 100)
    println(point)
    println(newPoint)
}
