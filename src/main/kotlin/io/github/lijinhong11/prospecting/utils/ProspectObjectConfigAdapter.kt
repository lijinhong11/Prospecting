package io.github.lijinhong11.prospecting.utils

import io.github.lijinhong11.prospecting.Prospecting
import io.github.pylonmc.rebar.config.ConfigSection
import io.github.pylonmc.rebar.config.adapter.ConfigAdapter
import io.github.pylonmc.rebar.i18n.RebarArgument
import io.papermc.paper.registry.RegistryAccess
import io.papermc.paper.registry.RegistryKey
import net.kyori.adventure.text.Component
import org.bukkit.NamespacedKey
import org.bukkit.Registry
import org.bukkit.block.Biome
import org.bukkit.inventory.ItemStack
import java.lang.reflect.Type

class ProspectObjectConfigAdapter private constructor () : ConfigAdapter<ProspectObject> {
    private val biomeRegistry = RegistryAccess.registryAccess().getRegistry(RegistryKey.BIOME)

    override val type: Type get() = ProspectObject::class.java

    companion object {
        @JvmStatic
        val INSTANCE = ProspectObjectConfigAdapter()
    }

    private fun parseAmountRange(str: String): Pair<Int, Int> {
        val parts = str.split("~")
        if (parts.size == 2) {
            val min = parts[0].toIntOrNull() ?: 1
            val max = parts[1].toIntOrNull() ?: min
            return Pair(min, max.coerceAtLeast(min))
        }
        val v = str.toIntOrNull() ?: 1
        return Pair(v, v)
    }

    private fun parseAmountRaw(value: Any?): Pair<Int, Int> {
        when (value) {
            is Number -> {
                val v = value.toInt()
                return Pair(v, v)
            }
            is String -> return parseAmountRange(value)
            else -> return Pair(1, 1)
        }
    }

    private fun resolveItem(rawItem: Any?): ItemStack {
        if (rawItem is ItemStack) return rawItem
        val str = rawItem.toString()
        val materialKey = NamespacedKey.fromString(str) ?: return ItemStack.empty()
        val material = Registry.MATERIAL.get(materialKey)
        return if (material != null) ItemStack(material) else ItemStack.empty()
    }

    private fun resolveBiome(biomeStr: Any?): Biome? {
        val key = NamespacedKey.fromString(biomeStr.toString()) ?: return null
        return biomeRegistry.get(key)
    }

    @Suppress("UNCHECKED_CAST")
    override fun convert(value: Any): ProspectObject {
        val chances = HashSet<Pair<Biome, Double>>()
        val amounts = mutableMapOf<Biome, Pair<Int, Int>>()

        if (value is ConfigSection) {
            val reward = value.get("item", ConfigAdapter.ITEM_STACK, ItemStack.empty())

            val chancesSection = value.getSection("chances")!!
            for (biome in chancesSection.keys) {
                val theBiome = resolveBiome(biome)
                if (theBiome == null) {
                    Prospecting.INSTANCE.componentLogger.error(
                        Component.translatable("prospecting.message.biome_not_found", RebarArgument.of("biome", biome))
                    )
                    continue
                }
                val chance = chancesSection.get(biome, ConfigAdapter.DOUBLE, 0.0)
                chances.add(Pair(theBiome, chance))
            }

            val amountsSection = value.getSection("amounts")
            if (amountsSection != null) {
                for (biome in amountsSection.keys) {
                    val theBiome = resolveBiome(biome) ?: continue
                    val strVal = amountsSection.get(biome, ConfigAdapter.STRING, "1")
                    amounts[theBiome] = parseAmountRange(strVal)
                }
            }

            return ProspectObject(reward, chances, amounts)
        }

        if (value is Map<*, *>) {
            val map = ConfigAdapter.MAP.STRING_TO_ANY.convert(value)

            val reward = resolveItem(map["item"])

            val chancesRaw = map["chances"] ?: mapOf<String, Double>()
            if (chancesRaw is Map<*, *>) {
                for ((biome, chanceVal) in chancesRaw) {
                    val theBiome = resolveBiome(biome)
                    if (theBiome == null) {
                        Prospecting.INSTANCE.componentLogger.error(
                            Component.translatable("prospecting.message.biome_not_found", RebarArgument.of("biome", biome.toString()))
                        )
                        continue
                    }
                    val chance = (chanceVal as? Number)?.toDouble() ?: 0.0
                    chances.add(Pair(theBiome, chance))
                }
            }

            val amountsRaw = map["amounts"]
            if (amountsRaw is Map<*, *>) {
                for ((biome, amountVal) in amountsRaw) {
                    val theBiome = resolveBiome(biome) ?: continue
                    amounts[theBiome] = parseAmountRaw(amountVal)
                }
            }

            return ProspectObject(reward, chances, amounts)
        }

        return ProspectObject.EMPTY
    }
}