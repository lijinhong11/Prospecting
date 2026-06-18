package io.github.lijinhong11.prospecting.utils

import io.github.lijinhong11.prospecting.Prospecting
import org.bukkit.NamespacedKey

class ProspectingKeys {
    companion object {
        @JvmStatic
        val WOODEN_PAN = key("wooden_pan")

        @JvmStatic
        val STONE_PAN = key("stone_pan")

        @JvmStatic
        val IRON_PAN = key("iron_pan")

        @JvmStatic
        val DIAMOND_PAN = key("diamond_pan")

        @JvmStatic
        val NETHERITE_PAN = key("netherite_pan")

        @JvmStatic
        val PROSPECTING_PAN_SANDS = key("pan_sands")

        @JvmStatic
        val PROSPECTING_COMMON_PAN_SETTINGS = key("common_pan_settings")

        private fun key(id: String): NamespacedKey {
            return NamespacedKey(Prospecting.INSTANCE, id)
        }
    }
}