package fr.vigoria.client.fishings;

import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;

/**
 * @Author DreaMzy
 * @create 06/09/2022
 */
public class FishingRodConfigurationFishHookSlot extends Slot {

    public FishingRodConfigurationFishHookSlot(IInventory inventory, int index, int posX, int posY) {
        super(inventory, index, posX, posY);
    }

    public boolean isItemValid(ItemStack current) {
        return FishingRodConfigurationUtils.isAnFishHook(current);
    }
}
