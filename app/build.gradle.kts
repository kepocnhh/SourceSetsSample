import org.jetbrains.kotlin.gradle.dsl.JvmTarget
import org.jetbrains.kotlin.gradle.tasks.KotlinCompile

repositories {
    google()
    mavenCentral()
}

plugins {
    kotlin("jvm")
    id("org.jetbrains.compose") version "1.9.3"
    id("org.jetbrains.kotlin.plugin.compose") version "2.2.21"
}

setOf("mock", "real").forEach { issuer ->
    sourceSets.create(issuer) {
        kotlin.srcDirs("src/main/kotlin")
        compileClasspath += sourceSets["main"].compileClasspath
    }
    tasks.register<JavaExec>("run${issuer.replaceFirstChar(Char::titlecase)}") {
        classpath(sourceSets[issuer].runtimeClasspath)
        mainClass = "test.kotlin.ss.AppKt"
    }
}

compose.desktop {
    application {
        mainClass = "test.kotlin.ss.AppKt"
        nativeDistributions.packageName = rootProject.name
    }
}

dependencies {
    implementation(compose.desktop.currentOs)
}
