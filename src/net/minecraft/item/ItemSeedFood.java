package net.minecraft.item;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import net.minecraft.block.Block;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;

public class ItemSeedFood extends ItemFood {
	private Block field_150908_b;

	/** Block ID of the soil this seed foods should be planted on. */
	private List<Block> blocks = new ArrayList<Block>();

	public ItemSeedFood(int p_i45351_1_, float p_i45351_2_, Block p_i45351_3_, Block... blocks) {
		super(p_i45351_1_, p_i45351_2_, false);
		this.field_150908_b = p_i45351_3_;
		this.blocks = Arrays.asList(blocks);
	}

	/**
	 * Callback for item usage. If the item does something special on right
	 * clicking, he will have one of those. Return True if something happen and
	 * false if it don't. This is for ITEMS, not BLOCKS
	 */
	public boolean onItemUse(ItemStack item, EntityPlayer player, World world, int x,
			int y, int z, int data, float p_77648_8_, float p_77648_9_, float p_77648_10_) {
		if (data != 1) {
			return false;
		} else if (player.canPlayerEdit(x, y, z, data, item)
				&& player.canPlayerEdit(x, y + 1, z, data, item)) {
			if (blocks.contains(world.getBlock(x, y, z))
					&& world.isAirBlock(x, y + 1, z)) {
				world.setBlock(x, y + 1, z, this.field_150908_b);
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
