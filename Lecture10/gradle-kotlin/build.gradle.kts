plugins { kotlin("jvm") version "2.1.20" }
kotlin { jvmToolchain(21) }
repositories { mavenCentral() }
dependencies { implementation(kotlin("stdlib")) }
tasks.register("hello") {
    doLast { println("Привіт, це Kotlin у Gradle!") }
}
