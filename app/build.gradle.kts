repositories {
    google()
    mavenCentral()
}

plugins {
    kotlin("jvm")
    id("org.jetbrains.compose") version "1.9.3"
    id("org.jetbrains.kotlin.plugin.compose") version "2.2.21"
}

val flavors: Map<String, String> = mapOf(
    "buildType" to "debug",
    "specifics" to "mock",
).mapValues { (dimension, value) ->
    properties[dimension]?.toString() ?: value
}


sourceSets {
    getByName("main") {
        flavors.forEach { (_, name) ->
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
