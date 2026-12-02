plugins {
    id("com.diffplug.spotless")
}

spotless {
    setEncoding("UTF-8")

    format("misc") {
        target(".gitignore")
        trimTrailingWhitespace()
        leadingTabsToSpaces(4)
        endWithNewline()
    }

    java {
        target("src/main/java/**/*.java", "src/test/java/**/*.java")

        toggleOffOn()
        importOrderFile(file("spotless.importorder"))
        removeUnusedImports()
        endWithNewline()
        eclipse("4.19")
    }
    kotlin {
        target("src/*/kotlin/**/*.kt")

        toggleOffOn()
        ktfmt("0.39")

        trimTrailingWhitespace()
        leadingTabsToSpaces(4)
        endWithNewline()
    }
}
