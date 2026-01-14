import org.jetbrains.kotlin.gradle.dsl.JvmTarget
import org.jetbrains.kotlin.gradle.tasks.KotlinCompile

repositories.mavenCentral()

plugins {
    kotlin("jvm")
}

tasks.getByName<JavaCompile>("compileJava") {
    targetCompatibility = "17"
}

tasks.getByName<KotlinCompile>("compileKotlin") {
    compilerOptions.jvmTarget = JvmTarget.fromTarget("17")
}

setOf("mock", "real").forEach { issuer ->
    sourceSets.create(issuer) {
        kotlin.srcDirs("src/main/kotlin")
    }
    tasks.getByName<JavaCompile>("compile${issuer.replaceFirstChar(Char::titlecase)}Java") {
        targetCompatibility = "17"
    }
    tasks.getByName<KotlinCompile>("compile${issuer.replaceFirstChar(Char::titlecase)}Kotlin") {
        compilerOptions.jvmTarget = JvmTarget.fromTarget("17")
    }
    tasks.register<JavaExec>("run${issuer.replaceFirstChar(Char::titlecase)}") {
        classpath(sourceSets[issuer].runtimeClasspath)
        mainClass = "test.kotlin.ss.AppKt"
    }
}
