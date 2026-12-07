package net.minecraft.item.crafting;

import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

public class RecipesTools {
	private String[][] recipePatterns = new String[][] { { "XXX", " # ", " # " }, { "X", "#", "#" },
			{ "XX", "X#", " #" }, { "XX", " #", " #" } };
	private Object[][] recipeItems;

	public RecipesTools() {
		this.recipeItems = new Object[][] {
				{ Blocks.planks, Blocks.cobblestone, Items.iron_ingot, Items.diamond, Items.gold_ingot, Items.prenite_ingot, Items.sylvanite_ingot, Items.bornite_ingot, Items.platine_ingot,Items.vigornite_ingot },
				{ Items.wooden_pickaxe, Items.stone_pickaxe, Items.iron_pickaxe, Items.diamond_pickaxe,Items.golden_pickaxe,Items.prenite_pickaxe,Items.sylvanite_pickaxe,Items.bornite_pickaxe,Items.platine_pickaxe,Items.vigornite_pickaxe },
				{ Items.wooden_shovel, Items.stone_shovel, Items.iron_shovel, Items.diamond_shovel,Items.golden_shovel,Items.prenite_shovel,Items.sylvanite_shovel,Items.bornite_shovel,Items.platine_shovel,Items.vigornite_shovel },
				{ Items.wooden_axe, Items.stone_axe, Items.iron_axe, Items.diamond_axe, Items.golden_axe,Items.prenite_axe,Items.sylvanite_axe,Items.bornite_axe,Items.platine_axe,Items.vigornite_axe },
				{ Items.wooden_hoe, Items.stone_hoe, Items.iron_hoe, Items.diamond_hoe, Items.golden_hoe,Items.prenite_hoe,Items.sylvanite_hoe,Items.bornite_hoe,Items.platine_hoe,Items.vigornite_hoe } };
	}

	/**
	 * Adds the tool recipes to the CraftingManager.
	 */
	public void addRecipes(CraftingManager p_77586_1_) {
		for (int var2 = 0; var2 < this.recipeItems[0].length; ++var2) {
			Object var3 = this.recipeItems[0][var2];

			for (int var4 = 0; var4 < this.recipeItems.length - 1; ++var4) {
				Item var5 = (Item) this.recipeItems[var4 + 1][var2];
				p_77586_1_.addRecipe(new ItemStack(var5),
						new Object[] { this.recipePatterns[var4], '#', Items.stick, 'X', var3 });
			}
		}

		p_77586_1_.addRecipe(new ItemStack(Items.shears), new Object[] { " #", "# ", '#', Items.iron_ingot });
	}
}
