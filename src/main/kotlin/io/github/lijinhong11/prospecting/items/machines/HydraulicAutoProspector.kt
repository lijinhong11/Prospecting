package io.github.lijinhong11.prospecting.items.machines

import io.github.pylonmc.rebar.block.RebarBlock
import io.github.pylonmc.rebar.block.context.BlockCreateContext
import io.github.pylonmc.rebar.block.interfaces.InteractRebarBlockHandler
import io.github.pylonmc.rebar.block.interfaces.TickingRebarBlock
import org.bukkit.block.Block
import org.bukkit.event.EventPriority
import org.bukkit.event.player.PlayerInteractEvent
import org.bukkit.persistence.PersistentDataContainer

class HydraulicAutoProspector : RebarBlock, InteractRebarBlockHandler, TickingRebarBlock {
    constructor(block: Block, context: BlockCreateContext) : super(block, context)

    constructor(block: Block, pdc: PersistentDataContainer) : super(block, pdc)

    override fun onInteractedWith(
        event: PlayerInteractEvent,
        priority: EventPriority
    ) {

    }

    override fun tick() {

    }
}