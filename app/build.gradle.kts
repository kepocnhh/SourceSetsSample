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

val buildType = "debug"
val productFlavors = mapOf("specifics" to "mock")

sourceSets {
    getByName("main") {
        kotlin.srcDirs("src/$buildType/kotlin")
        productFlavors.forEach { (_, name) ->
            kotlin.srcDirs("src/$name/kotlin")
        }
    }
}

compose.desktop {
    application {
        mainClass = "test.kotlin.ss.AppKt" // todo
        nativeDistributions.packageName = rootProject.name
    }
}

dependencies {
    implementation(compose.desktop.currentOs)
}
