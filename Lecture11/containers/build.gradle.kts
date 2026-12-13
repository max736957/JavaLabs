plugins { java }
repositories { mavenCentral() }
java { toolchain { languageVersion.set(JavaLanguageVersion.of(21)) } }
dependencies {
    testImplementation(platform("org.junit:junit-bom:6.1.3"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
    testImplementation("org.testcontainers:testcontainers-junit-jupiter:2.0.5")
    testImplementation("org.testcontainers:testcontainers-postgresql:2.0.5")
    testImplementation("org.testcontainers:testcontainers-selenium:2.0.5")
    testImplementation("redis.clients:jedis:8.0.2")
    testImplementation("org.postgresql:postgresql:42.7.14")
    testImplementation("org.seleniumhq.selenium:selenium-java:4.52.0")
}
tasks.test { useJUnitPlatform() }
