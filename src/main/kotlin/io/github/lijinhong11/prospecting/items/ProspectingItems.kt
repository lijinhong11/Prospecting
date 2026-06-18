package io.github.lijinhong11.prospecting.items

import io.github.lijinhong11.prospecting.items.tools.pans.DiamondPan
import io.github.lijinhong11.prospecting.items.tools.pans.IronPan
import io.github.lijinhong11.prospecting.items.tools.pans.NetheritePan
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
            .set(DataComponentTypes.MAX_DAMAGE, 1100)
            .set(DataComponentTypes.DAMAGE, 0)
            .set(DataComponentTypes.MAX_STACK_SIZE, 3)
            .build()

        @JvmStatic
        val IRON_PAN : ItemStack = ItemStackBuilder.rebar(Material.BOWL, ProspectingKeys.IRON_PAN)
            .set(DataComponentTypes.MAX_DAMAGE, 1300)
            .set(DataComponentTypes.DAMAGE, 0)
            .set(DataComponentTypes.MAX_STACK_SIZE, 3)
            .build()

        @JvmStatic
        val DIAMOND_PAN : ItemStack = ItemStackBuilder.rebar(Material.BOWL, ProspectingKeys.DIAMOND_PAN)
            .set(DataComponentTypes.MAX_DAMAGE, 1500)
            .set(DataComponentTypes.DAMAGE, 0)
            .set(DataComponentTypes.MAX_STACK_SIZE, 3)
            .build()

        @JvmStatic
        val NETHERITE_PAN : ItemStack = ItemStackBuilder.rebar(Material.BOWL, ProspectingKeys.NETHERITE_PAN)
            .set(DataComponentTypes.MAX_DAMAGE, 1800)
            .set(DataComponentTypes.DAMAGE, 0)
            .set(DataComponentTypes.MAX_STACK_SIZE, 3)
            .build()

        fun setup() {
            register(WoodenPan::class.java, WOODEN_PAN)
            register(StonePan::class.java, STONE_PAN)
            register(IronPan::class.java, IRON_PAN)
            register(DiamondPan::class.java, DIAMOND_PAN)
            register(NetheritePan::class.java, NETHERITE_PAN)
        }
    }
}