package fr.vigoria.client.blocks.plant;

import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;

/**
 * @Author DreaMzy
 * @create 29/01/2024
 */
public class RaspberryBush extends BlockCustomBush {

    @Override
    public Item getDroppedItem() {
        return Items.raspberry;
    }

    @Override
    public Item getSeedItem() {
        return Item.getItemFromBlock(Blocks.raspberry_bush);
    }
}
