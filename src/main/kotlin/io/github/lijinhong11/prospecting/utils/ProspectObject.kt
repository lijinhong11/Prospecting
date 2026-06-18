package io.github.lijinhong11.prospecting.utils

import org.bukkit.block.Biome
import org.bukkit.inventory.ItemStack
import org.jetbrains.annotations.NotNull
import java.util.concurrent.ThreadLocalRandom

class ProspectObject(
    val reward: ItemStack,
    val biomeChancePairs: Set<Pair<Biome, Double>>,
    val amounts: Map<Biome, Pair<Int, Int>>
) {
    companion object {
        @JvmStatic
        val EMPTY = ProspectObject(ItemStack.empty(), setOf(), mapOf())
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

        return ThreadLocalRandom.current().nextDouble() < chance
    }

    fun supportBiome(biome: @NotNull Biome): Boolean {
        return biomeChancePairs.find { it.first == biome } != null
    }

    fun randAmounts(biome: @NotNull Biome): Int {
        val range = amounts[biome] ?: return 0
        if (range.first >= range.second) return range.first
        return ThreadLocalRandom.current().nextInt(range.first, range.second + 1)
    }
}