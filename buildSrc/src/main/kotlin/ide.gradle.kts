import org.jetbrains.gradle.ext.Gradle
import org.jetbrains.gradle.ext.compiler
import org.jetbrains.gradle.ext.runConfigurations
import org.jetbrains.gradle.ext.settings

plugins {
    eclipse
    id("org.jetbrains.gradle.plugin.idea-ext")
}

eclipse {
    classpath {
        isDownloadSources = true
        isDownloadJavadoc = true
    }
}

idea {
    module {
        inheritOutputDirs = true
        isDownloadJavadoc = true
    }
    project {
        settings {
            runConfigurations {
                add(Gradle("0. Setup Workspace").apply {
                    setProperty("taskNames", listOf("setupDecompWorkspace"))
                })
                add(Gradle("1. Run Client").apply {
                    setProperty("taskNames", listOf("runClient"))
                })
                add(Gradle("2. Run Server").apply {
                    setProperty("taskNames", listOf("runServer"))
                })
                add(Gradle("3. Run Obfuscated Client").apply {
                    setProperty("taskNames", listOf("runObfClient"))
                })
                add(Gradle("4. Run Obfuscated Server").apply {
                    setProperty("taskNames", listOf("runObfServer"))
                })
                add(Gradle("5. Apply Spotless").apply {
                    setProperty("taskNames", listOf("spotlessApply"))
                })
                add(Gradle("6. Build").apply {
                    setProperty("taskNames", listOf("build"))
                })
            }
            compiler.javac {
                afterEvaluate {
                    javacAdditionalOptions = "-encoding utf8"
                    moduleJavacAdditionalOptions = mutableMapOf(
                            (project.name + ".main") to tasks.named<JavaCompile>("compileJava").get()
                                    .options.compilerArgs.joinToString(" ") { "\"$it\"" }
                    )
                }
            }
        }
    }
}

tasks.named("processIdeaSettings") {
    dependsOn(tasks.named("injectTags"))
}
