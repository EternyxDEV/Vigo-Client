package fr.vigoria.client.machines.unenchanter;

import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;

public class SlotUnenchanterEntry extends Slot {

	public SlotUnenchanterEntry(IInventory inventory, int index, int posX, int posY) {
		super(inventory, index, posX, posY);
	}

	public boolean isItemValid(ItemStack item) {
		return UnenchanterUtils.isValidItem(item);
	}
}
