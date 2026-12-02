plugins {
    `kotlin-dsl`
}

repositories {
    gradlePluginPortal()
    maven {
        name = "GTNH Maven"
        url = uri("https://nexus.gtnewhorizons.com/repository/public/")
        mavenContent {
            includeGroup("com.gtnewhorizons")
            includeGroup("com.gtnewhorizons.retrofuturagradle")
        }
    }
}

dependencies {
    implementation("com.gtnewhorizons:retrofuturagradle:1.4.9")
    implementation("gradle.plugin.org.jetbrains.gradle.plugin.idea-ext:gradle-idea-ext:1.1.8")
    implementation("com.diffplug.spotless:com.diffplug.spotless.gradle.plugin:8.12.0")
}
