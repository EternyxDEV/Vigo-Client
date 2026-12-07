package fr.vigoria.client.blocks;

import net.minecraft.block.BlockCrops;
import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.util.IIcon;

/**
 * @Author DreaMzy
 * @create 30/07/2023
 */
public class BlockRepairPlants extends BlockCrops {

    private final IIcon[] icons;

    public BlockRepairPlants() {
        this.icons = new IIcon[4];
    }

    public IIcon getIcon(int side, int meta) {
        if (meta < 7) {
            if (meta == 6) {
                meta = 5;
            }
            return this.icons[meta >> 1];
        } else {
            return this.icons[3];
        }
    }

    protected Item func_149866_i() {
        return Items.repair_seeds;
    }

    protected Item func_149865_P() {
        return Items.repair;
    }

    public void registerBlockIcons(IIconRegister iconRegister) {
        for (int index = 0; index < this.icons.length; ++index) {
            this.icons[index] = iconRegister.registerIcon(this.getTextureName() + "_stage_" + index);
        }
    }
}

