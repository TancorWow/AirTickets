plugins {
    kotlin("jvm") version "2.1.10"
}

group = "org.example"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(kotlin("test"))

    implementation("com.fasterxml.jackson.module:jackson-module-kotlin:2.18.4")
    implementation("com.jsoizo:kotlin-csv:1.10.0")
    implementation("org.http4k:http4k-core:6.5.0.0")
    implementation("org.http4k:http4k-server-netty:6.5.0.0")
}

tasks.test {
    useJUnitPlatform()
}
kotlin {
    jvmToolchain(22)
}