package fr.vigoria.client.machines.slots;

import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;

public class MachineOutputSlot extends Slot {

    public MachineOutputSlot(IInventory inventory, int index, int posX, int posY) {
        super(inventory, index, posX, posY);
    }

    public boolean isItemValid(ItemStack item) {
        return false;
    }
}
