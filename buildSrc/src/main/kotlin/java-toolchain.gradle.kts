import utils.minecraftVersion
import utils.modGroup
import utils.modId
import utils.modVersion

plugins {
    `java-library`
}

group = modGroup
version = "${minecraftVersion}-${modVersion}"

base {
    archivesName = modId
}

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(17)
    }
    withSourcesJar()
}

tasks.withType<JavaCompile>().configureEach {
    options.encoding = "UTF-8"
    if (name !in arrayOf("compileMcLauncherJava", "compilePatchedMcJava")) {
        sourceCompatibility = "17"
        options.release.set(8)

        javaCompiler.set(javaToolchains.compilerFor {
            languageVersion.set(JavaLanguageVersion.of(17))
            vendor.set(JvmVendorSpec.AZUL)
        })
    }
}
