package utils

import org.gradle.api.Project
import kotlin.reflect.KProperty

val Project.modName: String by StringDelegate()
val Project.modId: String by StringDelegate()
val Project.modGroup: String by StringDelegate()
val Project.minecraftVersion: String by StringDelegate()
val Project.modVersion: String by StringDelegate()

class StringDelegate {
    operator fun getValue(thisRef: Project, property: KProperty<*>): String =
            thisRef.findProperty(property.name)?.toString()
                    ?: error("Property '${property.name}' not found in gradle.properties")
}
