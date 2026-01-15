repositories {
    google()
    mavenCentral()
}

plugins {
    kotlin("jvm")
    id("org.jetbrains.compose") version "1.9.3"
    id("org.jetbrains.kotlin.plugin.compose") version "2.2.21"
}

fun String.ufc(): String {
    return replaceFirstChar(Character::toTitleCase)
}

setOf("mock", "real").forEach { issuer ->
    sourceSets.create(issuer) {
        kotlin.srcDirs("src/main/kotlin")
    }
    configurations {
        getByName("${issuer}Implementation").extendsFrom(getByName("implementation"))
    }
    tasks.register<JavaExec>("run${issuer.ufc()}") {
        classpath = sourceSets[issuer].runtimeClasspath
        mainClass = "test.kotlin.ss.AppKt"
    }
}

dependencies {
    implementation(compose.desktop.currentOs)
}
