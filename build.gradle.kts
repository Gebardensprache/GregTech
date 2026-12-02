plugins {
    id("gregtech")
}

dependencies {
    compileOnlyApi(libs.annotations)
    compileOnlyApi(libs.jspecify)

    implementation(deobf.of(libs.jei))
    implementation(deobf.of(libs.theOneProbe))

    api(libs.codechickenlib)
    api(libs.modularui) { isTransitive = false }
    api(libs.groovyscript) { isTransitive = false }
    api(libs.crafttweaker)
    api(libs.ae2uel) { isTransitive = false }
    api(deobf.of(libs.ctm))

    compileOnly(libs.journeymap)
    compileOnly(libs.voxelmap)
    compileOnly(libs.xaeros)
    compileOnly(libs.opencomputers)
    compileOnly(libs.hwyla)
    compileOnly(libs.baubles)
    compileOnly(libs.forestry)
    compileOnly(libs.chisel)
}
