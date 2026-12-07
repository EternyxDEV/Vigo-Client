package fr.vigoria.client.machines.worktable;

import java.util.HashMap;
import java.util.List;

import com.google.common.collect.Lists;

import lombok.Getter;
import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.IRecipe;
import net.minecraft.world.World;

@Getter
public class WorkTableManager {

	private static @Getter WorkTableManager instance;
	private List<WorkTableRecipe> recipes;
	
	public WorkTableManager() {
		instance = this;
		this.recipes = Lists.newArrayList();
		this.registerRecipes();
	}
	
	private void registerRecipes() {
        this.addRecipe(new ItemStack(Items.apple), new Object[] {"#####", "#CBC#", "#JHG#", "#FPF#", "#####", 'J', Blocks.obsidian, 'B', Blocks.acacia_stairs, 'G', Blocks.beacon, 'H', Items.leather_helmet, 'P', Items.boarding_axe, 'F', Items.beef, 'C', Items.bornite_pickaxe});
	}
	
	public WorkTableRecipe getRecipe(ItemStack item) {
		if (this.recipes.isEmpty()) {
			return null;
		}
		for (WorkTableRecipe recipe : this.recipes) {
			ItemStack currentItem = recipe.getRecipeOutput();
			if (currentItem.areItemStacksEqual(currentItem, item)) {
				return recipe;
			}
		}
		return null;
	}
	
	//Methode table de craft minecraft
	public WorkTableRecipe addRecipe(ItemStack item, Object... objects) {
		String var3 = "";
		int var4 = 0;
		int var5 = 0;
		int var6 = 0;
		if (objects[var4] instanceof String[]) {
			String[] var7 = (String[]) ((String[]) objects[var4++]);
			for (int var8 = 0; var8 < var7.length; ++var8) {
				String var9 = var7[var8];
				++var6;
				var5 = var9.length();
				var3 = var3 + var9;
			}
		} else {
			while (objects[var4] instanceof String) {
				String var11 = (String) objects[var4++];
				++var6;
				var5 = var11.length();
				var3 = var3 + var11;
			}
		}
		HashMap var12;
		for (var12 = new HashMap(); var4 < objects.length; var4 += 2) {
			Character var13 = (Character) objects[var4];
			ItemStack var15 = null;
			if (objects[var4 + 1] instanceof Item) {
				var15 = new ItemStack((Item) objects[var4 + 1]);
			} else if (objects[var4 + 1] instanceof Block) {
				var15 = new ItemStack((Block) objects[var4 + 1], 1, 32767);
			} else if (objects[var4 + 1] instanceof ItemStack) {
				var15 = (ItemStack) objects[var4 + 1];
			}

			var12.put(var13, var15);
		}
		ItemStack[] var14 = new ItemStack[var5 * var6];
		for (int var16 = 0; var16 < var5 * var6; ++var16) {
			char var10 = var3.charAt(var16);

			if (var12.containsKey(Character.valueOf(var10))) {
				var14[var16] = ((ItemStack) var12.get(Character.valueOf(var10))).copy();
			} else {
				var14[var16] = null;
			}
		}
		WorkTableRecipe var17 = new WorkTableRecipe(var5, var6, var14, item);
		this.recipes.add(var17);
		return var17;
	}

	public ItemStack findMatchingRecipe(InventoryCrafting inventory, World world) {
		int var3 = 0;
		ItemStack var4 = null;
		ItemStack var5 = null;
		int var6;
		for (var6 = 0; var6 < inventory.getSizeInventory(); ++var6) {
			ItemStack var7 = inventory.getStackInSlot(var6);
			if (var7 != null) {
				if (var3 == 0) {
					var4 = var7;
				}

				if (var3 == 1) {
					var5 = var7;
				}

				++var3;
			}
		}
		if (var3 == 2 && var4.getItem() == var5.getItem() && var4.stackSize == 1 && var5.stackSize == 1
				&& var4.getItem().isDamageable()) {
			Item var11 = var4.getItem();
			int var13 = var11.getMaxDamage() - var4.getItemDamageForDisplay();
			int var8 = var11.getMaxDamage() - var5.getItemDamageForDisplay();
			int var9 = var13 + var8 + var11.getMaxDamage() * 5 / 100;
			int var10 = var11.getMaxDamage() - var9;
			if (var10 < 0) {
				var10 = 0;
			}
			return new ItemStack(var4.getItem(), 1, var10);
		} else {
			for (var6 = 0; var6 < this.recipes.size(); ++var6) {
				IRecipe var12 = (IRecipe) this.recipes.get(var6);

				if (var12.matches(inventory, world)) {
					return var12.getCraftingResult(inventory);
				}
			}

			return null;
		}
	}
}
