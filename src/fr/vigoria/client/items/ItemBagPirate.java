package fr.vigoria.client.items;

import java.util.Random;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;

public class ItemBagPirate extends Item {
	
	public ItemBagPirate() {}

	@Override
	public ItemStack onItemRightClick(ItemStack item, World world, EntityPlayer player) {
		
		if(!world.isClient) {
			
			if(item.stackSize == 1)
				item.stackSize = 0;
			else
				item.stackSize -= 1;
			
			Random random = new Random();		
			int number = random.nextInt(10);
			
			ItemStack toGive = new ItemStack(Blocks.obsidian, 64);
			
			switch (number) {
			
			case 0:
				toGive = new ItemStack(Items.iron_stick, 2);
				break;
				
			case 1:
				toGive = new ItemStack(Items.prenite_ingot, 8);
				break;
				
			case 2:
				toGive = new ItemStack(Items.sylvanite_ingot, 5);
				break;
				
			case 3:
				toGive = new ItemStack(Items.bornite_ingot, 2);
				break;
				
			case 4:
				toGive = new ItemStack(Items.vigornite_dust, 1);
				break;
				
			case 5:
				toGive = new ItemStack(Items.sylvanite_sword, 1);
				break;
				
			case 6:
				toGive = new ItemStack(Blocks.bloc_crashco, 64);
				break;
				
			case 7:
				toGive = new ItemStack(Blocks.random_ore, 8);
				break;
				
			case 8:
				toGive = new ItemStack(Blocks.xp_ore, 8);
				break;
				
			case 9:
				toGive = new ItemStack(Items.bouteille_de_vin, 2);
				break;
				
			case 10:
				toGive = new ItemStack(Items.raisin_fermante, 16);
				break;
				
			case 11:
				toGive = new ItemStack(Blocks.obsidian_renforce, 32);
				break;
				
			case 12:
				toGive = new ItemStack(Blocks.obsidian_renforce, 32);
				break;
				
			case 13:
				toGive = new ItemStack(Blocks.sylvanite_ladder, 8);
				break;
				
			case 14:
				toGive = new ItemStack(Blocks.sylvanite_chest, 2);
				break;
				
			default:
				toGive = new ItemStack(Blocks.obsidian, 64);
				break;
			
			}
			player.inventory.addItemStackToInventory(toGive);
		}
		return item;
	}
}
