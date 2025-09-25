plugins {
    kotlin("jvm") version "2.2.20" // Use the latest Kotlin version
    application
}

repositories {
    mavenCentral()
}

application {
    mainClass.set("MainKt") // Replace with your main class name
}
