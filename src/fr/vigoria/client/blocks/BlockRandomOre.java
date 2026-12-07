package fr.vigoria.client.blocks;

import java.util.Arrays;
import java.util.List;
import java.util.Random;

import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.init.Items;
import net.minecraft.item.Item;

public class BlockRandomOre extends Block {

	public BlockRandomOre() {

		super(Material.rock);
		this.setCreativeTab(CreativeTabs.tabBlock);
	}
    public int quantityDropped(Random p_149745_1_) {
        return 1;
    }
    
	public Item getRandomLoot() {
		List<ItemRandomValue> loots = Arrays.asList(
				new ItemRandomValue(Items.prenite_ingot, 55), 
				new ItemRandomValue(Items.sylvanite_ingot, 28), 
				new ItemRandomValue(Items.bornite_ingot, 15),
				new ItemRandomValue(Items.vigornite_dust, 2));
		if(loots.isEmpty()) {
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
	
	public Item getItemDropped(int p_149650_1_, Random random, int p_149650_3_) {
		return this.getRandomLoot();	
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