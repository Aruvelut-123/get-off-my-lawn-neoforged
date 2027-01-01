package draylar.goml.ui;

import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;

final class DisplaySlot extends Slot {
    DisplaySlot(SimpleContainer container, int slot) {
        super(container, slot, 0, 0, Slot.Section.CONTAINER);
    }

    @Override
    public boolean mayPlace(ItemStack stack) {
        return false;
    }

    @Override
    public boolean mayPickup(Player player) {
        return false;
    }
}
