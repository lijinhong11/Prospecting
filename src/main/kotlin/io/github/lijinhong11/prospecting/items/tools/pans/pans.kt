package io.github.lijinhong11.prospecting.items.tools.pans

import org.bukkit.inventory.ItemStack

class WoodenPan(stack: ItemStack) : ProspectingPan(stack) {
    override val maxSand: Int get() = 10
    override val eachSandInteract: Int get() = 1
}

class StonePan(stack: ItemStack) : ProspectingPan(stack) {
    override val maxSand: Int get() = 13
    override val eachSandInteract: Int get() = 1
}

class IronPan(stack: ItemStack) : ProspectingPan(stack) {
    override val maxSand: Int get() = 17
    override val eachSandInteract: Int get() = 1
}

class DiamondPan(stack: ItemStack) : ProspectingPan(stack) {
    override val maxSand: Int get() = 21
    override val eachSandInteract: Int get() = 2
}

class NetheritePan(stack: ItemStack) : ProspectingPan(stack) {
    override val maxSand: Int get() = 25
    override val eachSandInteract: Int get() = 2
}