repositories.mavenCentral()

plugins {
    kotlin("jvm")
}

setOf("mock", "real").forEach { issuer ->
    sourceSets.create(issuer) {
        kotlin.srcDirs("src/main/kotlin")
    }
    tasks.register<JavaExec>("run${issuer.replaceFirstChar(Char::titlecase)}") {
        classpath(sourceSets[issuer].runtimeClasspath)
        mainClass = "test.kotlin.ss.AppKt"
    }
}
