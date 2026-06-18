package io.github.lijinhong11.prospecting.items.tools.pans

import io.github.lijinhong11.prospecting.utils.ProspectObject
import io.github.lijinhong11.prospecting.utils.ProspectObjectConfigAdapter
import io.github.lijinhong11.prospecting.utils.ProspectingKeys
import io.github.pylonmc.rebar.config.ConfigSection
import io.github.pylonmc.rebar.config.adapter.ListConfigAdapter
import io.github.pylonmc.rebar.item.RebarItem
import io.github.pylonmc.rebar.item.interfaces.InteractRebarItemHandler
import net.kyori.adventure.text.Component
import org.bukkit.Material
import org.bukkit.block.Block
import org.bukkit.block.BlockFace
import org.bukkit.entity.BlockDisplay
import org.bukkit.entity.ItemDisplay
import org.bukkit.event.EventPriority
import org.bukkit.event.player.PlayerInteractEvent
import org.bukkit.inventory.EquipmentSlot
import org.bukkit.inventory.ItemStack
import org.bukkit.persistence.PersistentDataType
import java.util.ArrayList
import java.util.HashMap
import java.util.UUID

abstract class ProspectingPan: RebarItem, InteractRebarItemHandler {
    abstract val maxSand : Int
    abstract val eachSandInteract : Int

    protected var sand : Int = 0

    constructor(stack: ItemStack) : super(stack) {
        sand = stack.persistentDataContainer.getOrDefault(ProspectingKeys.PROSPECTING_PAN_SANDS, PersistentDataType.INTEGER, 0)
    }

    private var rewards : List<ProspectObject> = ConfigSection.fromSettings(ProspectingKeys.PROSPECTING_COMMON_PAN_SETTINGS).get(
        "rewards",
        ListConfigAdapter(ProspectObjectConfigAdapter.INSTANCE),
        ArrayList()
    )

    companion object {
        private var entities : Map<UUID, Pair<BlockDisplay, ItemDisplay>> = HashMap()

        fun clearAllEntities() {
            for (pair in entities.values) {
                val block = pair.first
                val item = pair.second

                block.remove()
                item.remove()
            }
        }
    }

    override fun onInteract(
        event: PlayerInteractEvent,
        priority: EventPriority
    ) {
        if (event.hand != EquipmentSlot.HAND) {
            return
        }

        val player = event.player
        val block: Block = event.clickedBlock ?: return
        val biome = block.biome
        if (block.type == Material.SAND) {
            var hasWater = false;
            for (face in BlockFace.entries) {
                if (block.getRelative(face).type == Material.WATER) {
                    hasWater = true;
                }
            }

            if (!hasWater) {
                return
            }

            if (rewards.isEmpty() || rewards.none { it.supportBiome(biome) }) {
                player.sendMessage(Component.translatable("prospecting.message.no_rewards"))
                return
            }

            if (sand >= maxSand) {
                return
            }

            block.type = Material.AIR
            sand += eachSandInteract
        } else if (block.type == Material.WATER) {
            val reward = rewards.find { it.matchChance(biome) }
            sand -= eachSandInteract

            if (reward == null) {
                player.sendMessage(Component.translatable("prospecting.message.got_nothing"))
                return
            }

            val amount = reward.randAmounts(biome)
            val itemReward = reward.reward.asQuantity(amount)

            if (player.inventory.firstEmpty() == -1) {
                player.world.dropItemNaturally(player.location, itemReward)
            } else {
                player.inventory.addItem(itemReward)
            }
        }

        event.isCancelled = true
    }
}