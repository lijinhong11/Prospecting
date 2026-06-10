package io.github.lijinhong11.prospecting

import io.github.lijinhong11.prospecting.items.ProspectingItems
import io.github.lijinhong11.prospecting.items.tools.ProspectingPan
import io.github.lijinhong11.prospecting.listener.EntityListener
import io.github.pylonmc.rebar.addon.RebarAddon
import org.bukkit.Material
import org.bukkit.plugin.java.JavaPlugin
import java.util.Locale

class Prospecting : JavaPlugin(), RebarAddon {
    override val javaPlugin: JavaPlugin get() = this
    override val languages: Set<Locale> get() = setOf(Locale.ENGLISH, Locale.SIMPLIFIED_CHINESE, Locale.TRADITIONAL_CHINESE)
    override val material: Material get() = Material.BOWL

    companion object {
        @JvmStatic
        lateinit var INSTANCE : Prospecting
    }

    override fun onLoad() {
        INSTANCE = this
    }

    override fun onEnable() {
        registerWithRebar()

        ProspectingItems.setup()
    }

    override fun onDisable() {
        ProspectingPan.clearAllEntities()
    }
}