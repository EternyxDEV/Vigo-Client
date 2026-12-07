package net.minecraft.item;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import net.minecraft.block.Block;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;

public class ItemSeeds extends Item
{
    private Block field_150925_a;

    /** BlockID of the block the seeds can be planted on. */
    
    private List<Block> blocks = new ArrayList<Block>();

    public ItemSeeds(Block p_i45352_1_, Block... blocks)
    {
        this.field_150925_a = p_i45352_1_;
        this.blocks = Arrays.asList(blocks);
        this.setCreativeTab(CreativeTabs.tabMaterials);
    }

    /**
     * Callback for item usage. If the item does something special on right clicking, he will have one of those. Return
     * True if something happen and false if it don't. This is for ITEMS, not BLOCKS
     */
    public boolean onItemUse(ItemStack item, EntityPlayer play, World world, int x, int y, int z, int data,
            float p_776488, float p_776489, float p_7764810) {
        if (data != 1) {
            return false;
        } else if (play.canPlayerEdit(x, y, z, data, item) && play.canPlayerEdit(x, y + 1, z, data, item)) {
            if (blocks.contains(world.getBlock(x, y, z)) && world.isAirBlock(x, y + 1, z)) {
                world.setBlock(x, y + 1, z, this.field_150925_a);
                --item.stackSize;
                return true;
            } else {
                return false;
            }
        } else {
            return false;
        }
    }
}
