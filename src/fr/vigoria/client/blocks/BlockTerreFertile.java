package fr.vigoria.client.blocks;

import java.util.Random;

import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.IIcon;
import net.minecraft.world.World;

public class BlockTerreFertile extends Block {

	private IIcon field_149824_a;
	private IIcon field_149823_b;
	private IIcon field_150010_M;

	public BlockTerreFertile() {
		super(Material.grass);
		this.setTickRandomly(true);
		this.setBlockBounds(0.0F, 0.0F, 0.0F, 1.0F, 0.9375F, 1.0F);
		this.setLightOpacity(255);
	}

	public AxisAlignedBB getCollisionBoundingBoxFromPool(World p_149668_1_, int p_149668_2_, int p_149668_3_,
			int p_149668_4_) {
		return AxisAlignedBB.getBoundingBox((double) (p_149668_2_ + 0), (double) (p_149668_3_ + 0),
				(double) (p_149668_4_ + 0), (double) (p_149668_2_ + 1), (double) (p_149668_3_ + 1),
				(double) (p_149668_4_ + 1));
	}

	public boolean isOpaqueCube() {
		return false;
	}

	public boolean renderAsNormalBlock() {
		return false;
	}

	public void updateTick(World world, int x, int y, int z, Random r) {

		Block var8 = world.getBlock(x, y + 1, z);

		if (var8 == Blocks.wheat || var8 == Blocks.melon_stem || var8 == Blocks.pumpkin_stem || var8 == Blocks.potatoes
				|| var8 == Blocks.carrots || var8 == Blocks.raisinb || var8 == Blocks.orangeb) {

			var8.updateTick(world, x, y + 1, z, r);

		}
	}

	private boolean func_149822_e(World p_149822_1_, int p_149822_2_, int p_149822_3_, int p_149822_4_) {
		byte var5 = 0;

		for (int var6 = p_149822_2_ - var5; var6 <= p_149822_2_ + var5; ++var6) {
			for (int var7 = p_149822_4_ - var5; var7 <= p_149822_4_ + var5; ++var7) {
				Block var8 = p_149822_1_.getBlock(var6, p_149822_3_ + 1, var7);

				if (var8 == Blocks.wheat || var8 == Blocks.melon_stem || var8 == Blocks.pumpkin_stem
						|| var8 == Blocks.potatoes || var8 == Blocks.carrots || var8 == Blocks.raisinb
						|| var8 == Blocks.orangeb) {
					return true;
				}
			}
		}
		return false;
	}

	public Item getItemDropped(int p_149650_1_, Random p_149650_2_, int p_149650_3_) {
		return Item.getItemFromBlock(Blocks.terre_fertile);

	}

	/**
	 * Gets an item for the block being called on. Args: world, x, y, z
	 */
	public Item getItem(World p_149694_1_, int p_149694_2_, int p_149694_3_, int p_149694_4_) {
		return Item.getItemFromBlock(Blocks.terre_fertile);
	}
}
