package io.github.lijinhong11.prospecting.utils

import org.bukkit.block.Biome
import org.bukkit.inventory.ItemStack
import org.jetbrains.annotations.NotNull
import java.util.concurrent.ThreadLocalRandom

class ProspectObject(
    val reward: ItemStack,
    val biomeChancePairs: Set<Pair<Biome, Double>>
) {
    companion object {
        @JvmStatic
        val EMPTY = ProspectObject(ItemStack.empty(), setOf())
    }

    fun matchChance(biome: @NotNull Biome): Boolean {
        val pair = biomeChancePairs.find {
            it.first == biome
        } ?: return false

        val chance = pair.second

        if (chance >= 1.0) {
            return true
        }

        if (chance < 0.0) {
            return false
        }

        return ThreadLocalRandom.current().nextDouble(0.0, chance) < chance
    }

    fun supportBiome(biome: @NotNull Biome): Boolean {
        return biomeChancePairs.find { it.first == biome } != null
    }
}