plugins {
    `java-library`
    application
}
java { toolchain { languageVersion.set(JavaLanguageVersion.of(21)) } }
repositories { mavenCentral() }
application { mainClass.set("com.university.Main") }
tasks.jar {
    archiveFileName.set("university.jar")
    manifest { attributes("Main-Class" to application.mainClass.get()) }
}
dependencies {
    implementation("org.slf4j:slf4j-api:2.0.17")
    runtimeOnly("org.slf4j:slf4j-simple:2.0.17")
}
testing {
    suites {
        named<JvmTestSuite>("test") { useJUnitJupiter("5.11.4") }
    }
}
tasks.register("universityTask") {
    println("Налаштовуємо завдання для проєкту...")
    doLast { println("Вітаємо від Gradle та університету!") }
}
