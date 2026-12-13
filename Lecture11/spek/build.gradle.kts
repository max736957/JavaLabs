plugins { kotlin("jvm") version "1.9.0" }
repositories { mavenCentral() }
kotlin { jvmToolchain(17) }
dependencies {
    testImplementation(kotlin("test"))
    testImplementation("org.spekframework.spek2:spek-dsl-jvm:2.0.19")
    testRuntimeOnly("org.spekframework.spek2:spek-runner-junit5:2.0.19")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher:1.9.3")
}
tasks.test { useJUnitPlatform { includeEngines("spek2") } }
