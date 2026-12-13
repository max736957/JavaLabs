plugins { kotlin("jvm") version "2.4.21" }
repositories { mavenCentral() }
dependencies { implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.11.0") }
kotlin { jvmToolchain(21); sourceSets.main { kotlin.srcDir("kotlin") } }
tasks.register<JavaExec>("dispatchDemo") {
    classpath = sourceSets.main.get().runtimeClasspath
    mainClass.set("DispatchDemoKt")
}
