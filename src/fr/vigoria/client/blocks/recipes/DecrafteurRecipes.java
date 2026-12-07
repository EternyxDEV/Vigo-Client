package fr.vigoria.client.blocks.recipes;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;
import java.util.Map.Entry;

import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemFishFood;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.FurnaceRecipes;

public class DecrafteurRecipes {

	private static final DecrafteurRecipes smeltingBase = new DecrafteurRecipes();

    /** The list of smelting results. */
    private Map smeltingList = new HashMap();
    private Map experienceList = new HashMap();

    /**
     * Used to call methods addSmelting and getSmeltingResult.
     */
    public static DecrafteurRecipes smelting()
    {
        return smeltingBase;
    }

    private DecrafteurRecipes()
    {
		
    	int casque = 3;
    	int chestplate = 6;
    	int leggings = 5;
    	int botte = 2;
    	int outils = 1;
    	
    	
		this.func_151396_a(Items.prenite_helmet, new ItemStack(Items.prenite_ingot, casque), 0.7F);
		this.func_151396_a(Items.prenite_chestplate, new ItemStack(Items.prenite_ingot, chestplate), 0.7F);
		this.func_151396_a(Items.prenite_leggings, new ItemStack(Items.prenite_ingot, leggings), 0.7F);
		this.func_151396_a(Items.prenite_boots, new ItemStack(Items.prenite_ingot, botte), 0.7F);
		
		this.func_151396_a(Items.sylvanite_helmet, new ItemStack(Items.sylvanite_ingot, casque), 0.7F);
		this.func_151396_a(Items.sylvanite_chestplate, new ItemStack(Items.sylvanite_ingot, chestplate), 0.7F);
		this.func_151396_a(Items.sylvanite_leggings, new ItemStack(Items.sylvanite_ingot, leggings), 0.7F);
		this.func_151396_a(Items.sylvanite_boots, new ItemStack(Items.sylvanite_ingot, botte), 0.7F);
		
		this.func_151396_a(Items.bornite_helmet, new ItemStack(Items.bornite_ingot, casque), 0.7F);
		this.func_151396_a(Items.bornite_chestplate, new ItemStack(Items.bornite_ingot, chestplate), 0.7F);
		this.func_151396_a(Items.bornite_leggings, new ItemStack(Items.bornite_ingot, leggings), 0.7F);
		this.func_151396_a(Items.bornite_boots, new ItemStack(Items.bornite_ingot, botte), 0.7F);
		
		this.func_151396_a(Items.vigornite_helmet, new ItemStack(Items.vigornite_dust, casque), 0.7F);
		this.func_151396_a(Items.vigornite_chestplate, new ItemStack(Items.vigornite_dust, chestplate), 0.7F);
		this.func_151396_a(Items.vigornite_leggings, new ItemStack(Items.vigornite_dust, leggings), 0.7F);
		this.func_151396_a(Items.vigornite_boots, new ItemStack(Items.vigornite_dust, botte), 0.7F);
		
        
    }

    public void func_151393_a(Block p_151393_1_, ItemStack p_151393_2_, float p_151393_3_)
    {
        this.func_151396_a(Item.getItemFromBlock(p_151393_1_), p_151393_2_, p_151393_3_);
    }

    public void func_151396_a(Item p_151396_1_, ItemStack p_151396_2_, float p_151396_3_)
    {
        this.func_151394_a(new ItemStack(p_151396_1_, 1, 32767), p_151396_2_, p_151396_3_);
    }

    public void func_151394_a(ItemStack p_151394_1_, ItemStack p_151394_2_, float p_151394_3_)
    {
        this.smeltingList.put(p_151394_1_, p_151394_2_);
        this.experienceList.put(p_151394_2_, Float.valueOf(p_151394_3_));
    }

    public ItemStack func_151395_a(ItemStack p_151395_1_)
    {
        Iterator var2 = this.smeltingList.entrySet().iterator();
        Entry var3;

        do
        {
            if (!var2.hasNext())
            {
                return null;
            }

            var3 = (Entry)var2.next();
        }
        while (!this.func_151397_a(p_151395_1_, (ItemStack)var3.getKey()));

        return (ItemStack)var3.getValue();
    }

    private boolean func_151397_a(ItemStack p_151397_1_, ItemStack p_151397_2_)
    {
        return p_151397_2_.getItem() == p_151397_1_.getItem() && (p_151397_2_.getItemDamage() == 32767 || p_151397_2_.getItemDamage() == p_151397_1_.getItemDamage());
    }

    public Map getSmeltingList()
    {
        return this.smeltingList;
    }

    public float func_151398_b(ItemStack p_151398_1_)
    {
        Iterator var2 = this.experienceList.entrySet().iterator();
        Entry var3;

        do
        {
            if (!var2.hasNext())
            {
                return 0.0F;
            }

            var3 = (Entry)var2.next();
        }
        while (!this.func_151397_a(p_151398_1_, (ItemStack)var3.getKey()));

        return ((Float)var3.getValue()).floatValue();
    }
	
}

