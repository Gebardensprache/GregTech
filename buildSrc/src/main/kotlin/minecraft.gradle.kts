import com.gtnewhorizons.retrofuturagradle.mcp.DeobfuscateTask
import com.gtnewhorizons.retrofuturagradle.minecraft.RunMinecraftTask
import utils.minecraftVersion
import utils.modGroup
import utils.modId
import utils.modName
import utils.modVersion
import extensions.DeobfExtension

plugins {
    id("com.gtnewhorizons.retrofuturagradle")
}

minecraft {
    mcVersion = minecraftVersion

    mcpMappingChannel = "stable"
    mcpMappingVersion = "39"

    username = "Developer"

    val args = mutableListOf<String>()
    args += "-ea:${modGroup}"
    args += "-Dterminal.jline=true"
    extraRunJvmArguments.addAll(args)

    useDependencyAccessTransformers = true

    injectedTags.put("VERSION", modVersion)
    injectedTags.put("DEP_VERSION_STRING", "required-after:gregtech@[${modVersion},);")
}

for (runTask in arrayOf("runClient", "runServer")) {
    tasks.named<RunMinecraftTask>(runTask).configure {
        extraJvmArgs.add("-Dfml.coreMods.load=${modGroup}.asm.GregTechLoadingPlugin")
    }
}

tasks.injectTags {
    outputClassName = "gregtech.GTInternalTags"
}

val atFiles = "src/main/resources/gregtech_at.cfg"

tasks.named<DeobfuscateTask>("deobfuscateMergedJarToSrg") {
    accessTransformerFiles.from(atFiles)
}

tasks.named<DeobfuscateTask>("srgifyBinpatchedJar") {
    accessTransformerFiles.from(atFiles)
}

tasks.withType<Jar> {
    manifest {
        val attrs = mutableMapOf<String, String>()
        attrs["FMLCorePlugin"] = "${modGroup}.asm.GregTechLoadingPlugin"
        attrs["FMLCorePluginContainsFMLMod"] = "true"
        attrs["ForceLoadAsMod"] = "true"
        attrs["FMLAT"] = modId + "_at.cfg"
        attributes(attrs)
    }
}

tasks.processResources {
    inputs.property("version", modVersion)
    inputs.property("mcversion", minecraftVersion)

    exclude("spotless.importorder")
    exclude("spotless.eclipseformat.xml")

    filesMatching("mcmod.info") {
        expand(
                "version" to modVersion,
                "mcversion" to minecraftVersion,
                "modid" to modId,
                "modname" to modName,
        )
    }

    rename("(gregtech_at.cfg)", "META-INF/$1")
}

dependencies {
    runtimeOnly("zone.rong:mixinbooter:10.7")

    testImplementation("org.hamcrest:hamcrest:2.2")
    testImplementation("org.junit.jupiter:junit-jupiter:5.9.2")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")

    annotationProcessor("com.github.bsideup.jabel:jabel-javac-plugin:1.0.1")
    compileOnly("com.github.bsideup.jabel:jabel-javac-plugin:1.0.1") {
        isTransitive = false
    }
    // workaround for https://github.com/bsideup/jabel/issues/174
    annotationProcessor("net.java.dev.jna:jna-platform:5.13.0")
    // Allow jdk.unsupported classes like sun.misc.Unsafe, workaround for JDK-8206937 and fixes Forge crashes in tests.
    patchedMinecraft("me.eigenraven.java8unsupported:java-8-unsupported-shim:1.0.0")

    // allow Jabel to work in tests
    testAnnotationProcessor("com.github.bsideup.jabel:jabel-javac-plugin:1.0.1")
    testCompileOnly("com.github.bsideup.jabel:jabel-javac-plugin:1.0.1") {
        isTransitive = false // We only care about the 1 annotation class
    }
    testCompileOnly("me.eigenraven.java8unsupported:java-8-unsupported-shim:1.0.0")

    extensions.create("deobf", DeobfExtension::class.java, dependencies)
}
