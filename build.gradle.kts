plugins {
    kotlin("jvm") version "2.2.21"
}

kotlin {
    jvmToolchain(21)
}

sourceSets {
    main {
        kotlin.srcDir("src")
    }
}

tasks {
    wrapper {
        gradleVersion = "9.2.1"
    }
}

tasks.register<JavaExec>("day01") {
    group = "application"
    description = "Run Advent of Code 2026, Day 1."
    classpath = sourceSets["main"].runtimeClasspath
    mainClass.set("Day01Kt")
    workingDir = rootDir
}
