package fr.vigoria.client.blocks;

import java.util.Arrays;
import java.util.List;
import java.util.Random;

import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;

public class BlockRandomBush extends Block {

	public BlockRandomBush() {
		super(Material.wood);
		this.setTickRandomly(true);
		float var1 = 0.5F;
		this.setBlockBounds(0.5F - var1, 0.0F, 0.5F - var1, 0.5F + var1, 1.0F, 0.5F + var1);
	}

	public Item getRandomLoot() {
		List<ItemRandomValue> loots = Arrays.asList(
				new ItemRandomValue(Items.prenite_dust, 55),
				new ItemRandomValue(Items.sylvanite_dust, 28),
				new ItemRandomValue(Items.bornite_dust, 16),
				new ItemRandomValue(Items.vigornite_dust, 1));
		if (loots.isEmpty()) {
			return null;
		}
		double randomValue = Math.random();
		double cumulativeProbability = 0.0D;
		for (ItemRandomValue loot : loots) {
			cumulativeProbability += loot.getChance();
			if ((randomValue * 100) <= cumulativeProbability) {
				return loot.getItem();
			}
		}
		return null;
	}

	@Override
	public boolean onBlockActivated(World world, int x, int y, int z, EntityPlayer player, int p_149727_6_,
			float p_149727_7_, float p_149727_8_, float p_149727_9_) {
		if (!world.isClient)
			if (this == Blocks.random_bush) {
				world.setBlock(x, y, z, Blocks.random_bush_simple);
				dropBerry(world, x, y, z, player);
			}
		return true;
	}

	@Override
	public void onBlockHarvested(World world, int x, int y, int z, int p_149681_5_, EntityPlayer player) {
		if (!world.isClient)
			if (this == Blocks.random_bush) {
				world.spawnEntityInWorld(new EntityItem(world, (double) x, (double) y, (double) z,
						new ItemStack(Blocks.random_bush_simple)));
						getRandomLoot();
			}
	}
	
	private void dropBerry(World world, int x, int y, int z, EntityPlayer player) {
		world.spawnEntityInWorld(
				new EntityItem(world, (double) x, (double) y, (double) z, new ItemStack(getRandomLoot(), 1)));
	}

	protected void makeBerry(World world, int x, int y, int z) {
		if (this == Blocks.random_bush_simple) {
			world.setBlock(x, y, z, Blocks.random_bush);
		}
	}

	public int quantityDropped(Random p_149745_1_) {
		if (this == Blocks.random_bush) {
			return 0;
		} else
			return 1;
	}

	protected boolean canSilkHarvest() {
		return false;
	}

	public boolean isOpaqueCube() {
		return false;
	}

	public boolean renderAsNormalBlock() {
		return false;
	}

	public boolean func_149880_a(World p_149880_1_, int p_149880_2_, int p_149880_3_, int p_149880_4_,
			int p_149880_5_) {
		return p_149880_1_.getBlock(p_149880_2_, p_149880_3_, p_149880_4_) == this
				&& (p_149880_1_.getBlockMetadata(p_149880_2_, p_149880_3_, p_149880_4_) & 7) == p_149880_5_;
	}

	private static class ItemRandomValue {

		private Item item;
		private int chance;

		public ItemRandomValue(Item item, int chance) {
			this.item = item;
			this.chance = chance;
		}

		public Item getItem() {
			return this.item;
		}

		public int getChance() {
			return this.chance;
		}
	}
}