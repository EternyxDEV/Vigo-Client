package fr.vigoria.client.powder;

import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;

public class ItemMayaPowder extends Item
{
    private static final String __OBFID = "CL_00000039";

    public ItemMayaPowder()
    {
        this.maxStackSize = 1;
        this.setMaxDamage(9);
    }

    /**
     * Callback for item usage. If the item does something special on right clicking, he will have one of those. Return
     * True if something happen and false if it don't. This is for ITEMS, not BLOCKS
     */
    public boolean onItemUse(ItemStack p_77648_1_, EntityPlayer p_77648_2_, World p_77648_3_, int p_77648_4_, int p_77648_5_, int p_77648_6_, int p_77648_7_, float p_77648_8_, float p_77648_9_, float p_77648_10_)
    {
        if (!p_77648_2_.canPlayerEdit(p_77648_4_, p_77648_5_, p_77648_6_, p_77648_7_, p_77648_1_))
        {
            return false;
        }
        else
        {
            Block var11 = p_77648_3_.getBlock(p_77648_4_, p_77648_5_, p_77648_6_);

            if (p_77648_7_ != 0 && p_77648_3_.getBlock(p_77648_4_, p_77648_5_ + 1, p_77648_6_).getMaterial() == Material.air && (var11 == Blocks.gooseberry_bush || var11 == Blocks.raspberry_bush))
            {
                Block var12 = (var11 == Blocks.gooseberry_bush) ? Blocks.gooseberry_ancestral_bush : Blocks.raspberry_ancestral_bush;

                spawnTransformationParticles(p_77648_3_, p_77648_4_, p_77648_5_ + 1, p_77648_6_);
                p_77648_3_.playSoundEffect((double)((float)p_77648_4_ + 0.5F), (double)((float)p_77648_5_ + 0.5F), (double)((float)p_77648_6_ + 0.5F), var12.stepSound.func_150498_e(), (var12.stepSound.func_150497_c() + 1.0F) / 2.0F, var12.stepSound.func_150494_d() * 0.8F);

                if (p_77648_3_.isClient)
                {
                    return true;
                }
                else
                {
                    p_77648_3_.setBlock(p_77648_4_, p_77648_5_, p_77648_6_, var12);
                    p_77648_1_.damageItem(1, p_77648_2_);
                    return true;
                }
            }
            else
            {
                return false;
            }
        }
    }


    private void spawnTransformationParticles(World world, double x, double y, double z) {
        for (int i = 0; i < 10; i++) {
            double offsetX = world.rand.nextGaussian() * 0.02D;
            double offsetY = world.rand.nextGaussian() * 0.02D;
            double offsetZ = world.rand.nextGaussian() * 0.02D;
            world.spawnParticle("largesmoke", x + 0.5D, y + 0.5D, z + 0.5D, offsetX, offsetY, offsetZ);
        }
    }
}
