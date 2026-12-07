package fr.vigoria.client.reserve;

import net.minecraft.item.ItemStack;

public class ReserveItem {

    /*
     *  FIELDS
     */

    private ItemStack item;
    private int count;

    /*
     *  CONSTRUCTOR
     */

    public ReserveItem(ItemStack item, int count) {

        this.item = item;
        this.count = count;
    }

    public ItemStack getItem() {

        return this.item;
    }

    public int getCount() {

        return this.count;
    }
}
