import kotlinx.coroutines.*
import java.util.concurrent.Executors

fun main() = runBlocking<Unit> {
    Executors.newFixedThreadPool(3).asCoroutineDispatcher().use { dispatcher ->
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
}
