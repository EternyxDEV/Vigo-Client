package fr.vigoria.client.fishings;

import net.minecraft.inventory.Container;
import net.minecraft.inventory.InventoryBasic;

/**
 * @Author DreaMzy
 * @create 06/09/2022
 */
public class FishingRodConfigurationInventory extends InventoryBasic {

    private final Container container;

    public FishingRodConfigurationInventory(Container container) {
        super("FishingRodConfiguration", true, 2);
        this.container = container;
    }

    public int getInventoryStackLimit() {
        return 64;
    }

    public void onInventoryChanged() {
        super.onInventoryChanged();
        this.container.onCraftMatrixChanged(this);
    }
}
