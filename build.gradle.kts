plugins {
    kotlin("js") version "1.9.23"
    application
}

repositories { mavenCentral() }

dependencies {
    kotlin("stdlib-js")
    "io.ktor:ktor-client-js:2.3.8"
    "io.ktor:ktor-client-content-negotiation:2.3.8"
    "io.ktor:ktor-serialization-kotlinx-json:2.3.8"
    "org.jetbrains.kotlinx:kotlinx-coroutines-core-js"
    "org.jetbrains.kotlinx:kotlinx-html-js:0.3.0"
}

java {
    sourceSets {
        val main by getting
    }
}

application {
}