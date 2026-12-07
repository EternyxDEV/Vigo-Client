package fr.vigoria.client.SacBombe;

import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;

public class ItemSacBombe extends Item
{
    public ItemSacBombe()
    {
        this.maxStackSize = 1;
        this.setCreativeTab(CreativeTabs.tabVigoria);
    }

    /**
     * Called whenever this item is equipped and the right mouse button is pressed. Args: itemStack, world, entityPlayer
     */
    public ItemStack onItemRightClick(ItemStack p_776591, World p_776592, EntityPlayer p_776593)
    {

        if (!p_776593.capabilities.isCreativeMode)
        {
            --p_776591.stackSize;
        }

        p_776592.playSoundAtEntity(p_776593, "random.bow", 0.5F, 0.4F / (itemRand.nextFloat() * 0.4F + 0.8F));

        if (!p_776592.isClient)
        {
            p_776592.spawnEntityInWorld(new EntitySacBombe(p_776592, p_776593));
        }

        return p_776591;

    }
}
