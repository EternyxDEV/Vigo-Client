package fr.vigoria.client.machines.worktable;

import lombok.Getter;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.IRecipe;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.World;

@Getter
public class WorkTableRecipe implements IRecipe {

	private int recipeWidth, recipeHeight;
	private ItemStack[] recipeItems;
	private ItemStack recipeOutput;
	private boolean update;

	public WorkTableRecipe(int recipeWidth, int recipeHeight, ItemStack[] recipeItems, ItemStack recipeOutput) {
		this.recipeWidth = recipeWidth;
		this.recipeHeight = recipeHeight;
		this.recipeItems = recipeItems;
		this.recipeOutput = recipeOutput;
	}

	public ItemStack getRecipeOutput() {
		return this.recipeOutput;
	}
	
	public boolean matches(InventoryCrafting inventory, World world) {
		for (int lines = 0; lines <= 5 - this.recipeWidth; ++lines) {
			for (int rows = 0; rows <= 5 - this.recipeHeight; ++rows) {
				if (this.checkMatch(inventory, lines, rows, true)) {
					return true;
				}
				if (this.checkMatch(inventory, lines, rows, false)) {
					return true;
				}
			}
		}
		return false;
	}

	private boolean checkMatch(InventoryCrafting inventory, int p_77573_2_, int p_77573_3_, boolean p_77573_4_) {
		for (int lines = 0; lines < 5; ++lines) {
			for (int rows = 0; rows < 5; ++rows) {
				int var7 = lines - p_77573_2_;
				int var8 = rows - p_77573_3_;
				ItemStack var9 = null;
				if (var7 >= 0 && var8 >= 0 && var7 < this.recipeWidth && var8 < this.recipeHeight) {
					if (p_77573_4_) {
						var9 = this.recipeItems[this.recipeWidth - var7 - 1 + var8 * this.recipeWidth];
					} else {
						var9 = this.recipeItems[var7 + var8 * this.recipeWidth];
					}
				}
				ItemStack var10 = inventory.getStackInRowAndColumn(lines, rows);
				if (var10 != null || var9 != null) {
					if (var10 == null && var9 != null || var10 != null && var9 == null) {
						return false;
					}
					if (var9.getItem() != var10.getItem()) {
						return false;
					}
					if (var9.getItemDamage() != 32767 && var9.getItemDamage() != var10.getItemDamage()) {
						return false;
					}
				}
			}
		}

		return true;
	}

	public ItemStack getCraftingResult(InventoryCrafting inventory) {
		ItemStack result = this.getRecipeOutput().copy();
		if (this.update) {
			for (int slots = 0; slots < inventory.getSizeInventory(); ++slots) {
				ItemStack item = inventory.getStackInSlot(slots);
				if (item != null && item.hasTagCompound()) {
					result.setTagCompound((NBTTagCompound) item.stackTagCompound.copy());
				}
			}
		}

		return result;
	}

	public int getRecipeSize() {
		return this.recipeWidth * this.recipeHeight;
	}

	public WorkTableRecipe updateOutput() {
		this.update = true;
		return this;
	}
}
