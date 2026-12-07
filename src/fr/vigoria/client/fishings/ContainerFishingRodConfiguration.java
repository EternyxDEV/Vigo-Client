package fr.vigoria.client.fishings;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;

/**
 * @Author DreaMzy
 * @create 01/09/2022
 */
public class ContainerFishingRodConfiguration extends Container {

    private final FishingRodConfigurationInventory inventory;

    public ContainerFishingRodConfiguration(InventoryPlayer inventoryPlayer) {

        this.inventory = new FishingRodConfigurationInventory(this);

        //Slots
        this.addSlotToContainer(new FishingRodConfigurationWormSlot(this.inventory, 0, 70, 65));
        this.addSlotToContainer(new FishingRodConfigurationFishHookSlot(this.inventory, 1, 89, 65));

        //Inventaire du joueur
        for (int lines = 0; lines < 3; ++lines) {
            for (int columns = 0; columns < 9; ++columns) {
                this.addSlotToContainer(new Slot(inventoryPlayer, columns + lines * 9 + 9, 8 + columns * 18, 84 + lines * 18));
            }
        }
        for (int bar = 0; bar < 9; ++bar) {
            this.addSlotToContainer(new Slot(inventoryPlayer, bar, 8 + bar * 18, 142));
        }
    }

    /**
     * Callback for when the crafting matrix is changed.
     */
    public void onCraftMatrixChanged(IInventory p_75130_1_) {
        super.onCraftMatrixChanged(p_75130_1_);
    }

    @Override
    public boolean canInteractWith(EntityPlayer player) {
        return true;
    }

    public ItemStack transferStackInSlot(EntityPlayer player, int slot) {
        ItemStack item = null;
        Slot currentSlot = (Slot) this.inventorySlots.get(slot);
        if (currentSlot != null && currentSlot.getHasStack()) {
            ItemStack currentItem = currentSlot.getStack();
            item = currentItem.copy();

            if(slot <= 1) {
                if (!this.mergeItemStack(currentItem, 2, 38, true)) {
                    return null;
                }
            } else {
                if(FishingRodConfigurationUtils.isAnWorm(currentItem)) {
                    if (!this.mergeItemStack(currentItem, 0, 1, true)) {
                        return null;
                    }
                } else if(FishingRodConfigurationUtils.isAnFishHook(currentItem)) {
                    if (!this.mergeItemStack(currentItem, 1, 2, true)) {
                        return null;
                    }
                }
            }

            if (currentItem.stackSize == 0) {
                currentSlot.putStack((ItemStack) null);
            } else {
                currentSlot.onSlotChanged();
            }
            if (currentItem.stackSize == item.stackSize) {
                return null;
            }
            currentSlot.onPickupFromSlot(player, currentItem);
        }
        return item;
    }

}
