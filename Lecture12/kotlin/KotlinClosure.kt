fun main() {
    var local = 0
    val lambda = { println(local) }
    lambda()
    local = 10
    lambda()
}
