package fr.vigoria.client.blocks.plant;

import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;

/**
 * @Author DreaMzy
 * @create 29/01/2024
 */
public class GooseberryAncestralBush extends BlockCustomBush {

    @Override
    public Item getDroppedItem() {
        return Items.gooseberry_ancestral;
    }

    @Override
    public Item getSeedItem() {
        return Item.getItemFromBlock(Blocks.gooseberry_ancestral_bush);
    }
}
