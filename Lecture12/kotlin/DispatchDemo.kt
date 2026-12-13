import kotlinx.coroutines.*
fun main() = runBlocking<Unit> {
    val dispatcher = Dispatchers.Default.limitedParallelism(3)
    val handler = CoroutineExceptionHandler { _, e ->
        println("Помилка: ${e.message}")
    }
    supervisorScope {
        launch(dispatcher) {
            println(Thread.currentThread().name)
            delay(500)
            println(Thread.currentThread().name)
        }
        launch(dispatcher + handler) {
            error("Виникла помилка!")
        }
    }
}
