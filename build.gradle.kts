plugins {
    kotlin("jvm") version "2.2.0"
    application
}

repositories {
    mavenCentral()
}

application {
    // teu Main.kt está em: package org.example
    mainClass.set("org.example.MainKt")
}

kotlin {
    jvmToolchain(21)
}