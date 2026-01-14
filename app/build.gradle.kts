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

tasks.register<JavaExec>("run") {
    classpath(sourceSets["main"].runtimeClasspath)
    mainClass = "test.kotlin.ss.AppKt"
}
