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

    private fun parseItemFromConfigSection(itemSection: ConfigSection): ItemStack {
        val materialKeyStr = itemSection.keys.firstOrNull() ?: return ItemStack.empty()
        val amount = itemSection.get(materialKeyStr, ConfigAdapter.DOUBLE, 1.0).toInt()
        val materialKey = NamespacedKey.fromString(materialKeyStr) ?: return ItemStack.empty()
        val material = Registry.MATERIAL.get(materialKey)
        return if (material != null) ItemStack(material, amount) else ItemStack.empty()
    }

    @Suppress("UNCHECKED_CAST")
    override fun convert(value: Any): ProspectObject {
        val set: MutableSet<Pair<Biome, Double>> = HashSet()
        if (value is ConfigSection) {
            val itemSection = value.getSection("item")
            val reward = if (itemSection != null) {
                parseItemFromConfigSection(itemSection)
            } else {
                value.get("item", ConfigAdapter.ITEM_STACK, ItemStack.empty())
            }

            val section = value.getSection("chances")!!
            for (biome in section.keys) {
                val biomeKey = NamespacedKey.fromString(biome) ?: continue
                val theBiome = biomeRegistry.get(biomeKey)
                if (theBiome == null) {
                    Prospecting.INSTANCE.componentLogger.error(
                        Component.translatable("prospecting.message.biome_not_found", RebarArgument.of("biome", biome))
                    )
                    continue
                }

                val chance = section.get(biome, ConfigAdapter.DOUBLE, 0.0)
                set.add(Pair(theBiome, chance))
            }

            return ProspectObject(reward, set)
        }

        if (value is Map<*, *>) {
            val map = ConfigAdapter.MAP.STRING_TO_ANY.convert(value)
            val rawItem = map["item"]
            val reward = if (rawItem is Map<*, *>) {
                val entry = rawItem.entries.firstOrNull()
                if (entry != null) {
                    val materialKey = NamespacedKey.fromString(entry.key.toString())
                    val amount = (entry.value as? Number)?.toInt() ?: 1
                    val material = if (materialKey != null) Registry.MATERIAL.get(materialKey) else null
                    if (material != null) ItemStack(material, amount) else ItemStack.empty()
                } else {
                    ItemStack.empty()
                }
            } else {
                if (rawItem is ItemStack) rawItem else ItemStack.empty()
            }

            val section: Map<*, Double> = map["chances"]!! as Map<*, Double>
            for (biome in section.keys) {
                var theBiome: Biome?
                if (biome is String) {
                    val biomeKey = NamespacedKey.fromString(biome) ?: continue
                    theBiome = biomeRegistry.get(biomeKey)
                    if (theBiome == null) {
                        Prospecting.INSTANCE.componentLogger.error(
                            Component.translatable(
                                "prospecting.message.biome_not_found",
                                RebarArgument.of("biome", biome)
                            )
                        )
                        continue
                    }
                } else if (biome is Biome) {
                    theBiome = biome
                } else {
                    theBiome = null
                }

                val chance = section[biome]!!
                set.add(Pair(theBiome as Biome, chance))
            }

            return ProspectObject(reward, set)
        }

        return ProspectObject.EMPTY
    }
}