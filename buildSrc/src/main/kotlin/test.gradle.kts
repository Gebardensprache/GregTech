import org.gradle.api.tasks.testing.logging.TestExceptionFormat
import org.gradle.api.tasks.testing.logging.TestLogEvent

plugins {
    java
}

sourceSets {
    test {
        java {
            val patchedMc = named("patchedMc").get().output
            val mcLauncher = named("mcLauncher").get().output
            compileClasspath += patchedMc + mcLauncher
            runtimeClasspath += patchedMc + mcLauncher
        }
    }
}

tasks.test {
    javaLauncher = javaToolchains.launcherFor {
        languageVersion.set(JavaLanguageVersion.of(8))
    }.get()

    testLogging {
        events(TestLogEvent.STARTED, TestLogEvent.PASSED, TestLogEvent.FAILED)
        exceptionFormat = TestExceptionFormat.FULL
        showExceptions = true
        showStackTraces = true
        showCauses = true
        showStandardStreams = true
    }

    useJUnitPlatform()
}
