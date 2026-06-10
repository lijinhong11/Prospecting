package io.github.lijinhong11.prospecting.items

import io.github.lijinhong11.prospecting.items.tools.ProspectingPan
import io.github.lijinhong11.prospecting.utils.ProspectingKeys
import io.github.pylonmc.rebar.item.RebarItem
import io.github.pylonmc.rebar.item.builder.ItemStackBuilder
import io.papermc.paper.datacomponent.DataComponentTypes
import org.bukkit.Material
import org.bukkit.inventory.ItemStack

class ProspectingItems {
    companion object {
        @JvmStatic
        val PROSPECTING_PAN : ItemStack = ItemStackBuilder.rebar(Material.BOWL, ProspectingKeys.PROSPECTING_PAN)
            .set(DataComponentTypes.MAX_DAMAGE, 1000)
            .set(DataComponentTypes.DAMAGE, 0)
            .set(DataComponentTypes.MAX_STACK_SIZE, 5)
            .build()

        fun setup() {
            RebarItem.register(ProspectingPan::class.java, PROSPECTING_PAN)
        }
    }
}