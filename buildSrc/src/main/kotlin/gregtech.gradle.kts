import utils.modName

plugins {
    id("java-toolchain")
    id("spotless-format")
    id("minecraft")
    id("ide")
    id("repositories")
    id("test")
}

configurations {
    compileOnly {
        // exclude GNU trove, FastUtil is superior and still updated
        exclude(group = "net.sf.trove4j", module = "trove4j")
        // exclude javax.annotation from findbugs, jetbrains annotations are superior
        exclude(group = "com.google.code.findbugs", module = "jsr305")
        // exclude scala as we don't use it for anything and causes import confusion
        exclude(group = "org.scala-lang")
        exclude(group = "org.scala-lang.modules")
        exclude(group = "org.scala-lang.plugins")
    }
}

val packMcmeta = """
{
  "pack": {
    "pack_format": 3,
    "description": "$modName Resource Pack"
  }
}
"""

val mcmodInfo = $$"""
[{
    "modid": "${modid}",
    "name": "${modname}",
    "description": "An example mod for Minecraft 1.12.2 with Forge",
    "version": "${version}",
    "mcversion": "${mcversion}",
    "logoFile": "",
    "url": "",
    "authorList": [],
    "credits": "",
    "dependencies": []
}]
"""

tasks.register("generateAssets") {
    description = "Generates a pack.mcmeta, mcmod.info, or mixins.{modid}.json if needed"
    group = "GregTech Buildscript"

    doLast {
        val packMcmetaFile = file("src/main/resources/pack.mcmeta")
        val mcmodInfoFile = file("src/main/resources/mcmod.info")

        if (!packMcmetaFile.exists()) {
            packMcmetaFile.writeText(packMcmeta)
        }

        if (!mcmodInfoFile.exists()) {
            mcmodInfoFile.writeText(mcmodInfo)
        }
    }
}

tasks.named("processResources").configure {
    dependsOn("generateAssets")
}
