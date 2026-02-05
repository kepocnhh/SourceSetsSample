import org.jetbrains.compose.desktop.application.dsl.TargetFormat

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
    "platform" to "macos",
    "arch" to "arm64",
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

version = "1.0.0"

fun getTargetFormat(): TargetFormat {
    return when (val platform = flavors["platform"]) {
        "macos" -> TargetFormat.AppImage
        "windows" -> TargetFormat.Exe
        else -> error("Platform \"$platform\" is not supported!")
    }
}

compose.desktop {
    application {
        mainClass = "test.kotlin.ss.AppKt" // todo
        var packageName = rootProject.name
        val buildType = flavors["buildType"]
        if (buildType != "release") {
            packageName += "-$buildType"
        }
        val specifics = flavors["specifics"]
        if (specifics != "real") {
            packageName += "-$specifics"
        }
        nativeDistributions {
            this.packageName = packageName
            this.packageVersion = version as String
            targetFormats = setOf(getTargetFormat())
        }
    }
}

dependencies {
    when (val entry = Pair(flavors["platform"], flavors["arch"])) {
        "macos" to "arm64" -> {
            implementation(compose.desktop.macos_arm64)
        }
        "windows" to "x64" -> {
            implementation(compose.desktop.windows_x64)
        }
        else -> {
            val (platform, arch) = entry
            error("Platform \"$platform($arch)\" is not supported!")
        }
    }
}
