package fr.vigoria.client.items.pearls;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;

/**
 * @Author DreaMzy
 * @create 25/03/2023
 */
public class ItemPrenitePearl extends Item {

    public ItemPrenitePearl() {
        this.setMaxStackSize(8);
    }

    public ItemStack onItemRightClick(ItemStack item, World world, EntityPlayer player) {
        if (player.capabilities.isCreativeMode) {
            return item;
        } else {
            --item.stackSize;
            world.playSoundAtEntity(player, "random.bow", 0.5F, 0.4F / (itemRand.nextFloat() * 0.4F + 0.8F));
            if (!world.isClient) {
                world.spawnEntityInWorld(new EntityPrenitePearl(world, player));
            }
            return item;
        }
    }
}
