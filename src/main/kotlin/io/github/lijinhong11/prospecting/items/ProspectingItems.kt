package io.github.lijinhong11.prospecting.items

import io.github.lijinhong11.prospecting.items.tools.pans.StonePan
import io.github.lijinhong11.prospecting.items.tools.pans.WoodenPan
import io.github.lijinhong11.prospecting.utils.ProspectingKeys
import io.github.pylonmc.rebar.item.RebarItem.Companion.register
import io.github.pylonmc.rebar.item.builder.ItemStackBuilder
import io.papermc.paper.datacomponent.DataComponentTypes
import org.bukkit.Material
import org.bukkit.inventory.ItemStack

class ProspectingItems {
    companion object {
        @JvmStatic
        val WOODEN_PAN : ItemStack = ItemStackBuilder.rebar(Material.BOWL, ProspectingKeys.WOODEN_PAN)
            .set(DataComponentTypes.MAX_DAMAGE, 1000)
            .set(DataComponentTypes.DAMAGE, 0)
            .set(DataComponentTypes.MAX_STACK_SIZE, 3)
            .build()

        @JvmStatic
        val STONE_PAN : ItemStack = ItemStackBuilder.rebar(Material.BOWL, ProspectingKeys.STONE_PAN)
            .set(DataComponentTypes.MAX_DAMAGE, 1200)
            .set(DataComponentTypes.DAMAGE, 0)
            .set(DataComponentTypes.MAX_STACK_SIZE, 3)
            .build()

        fun setup() {
            register(WoodenPan::class.java, WOODEN_PAN)
            register(StonePan::class.java, STONE_PAN)
        }
    }
}