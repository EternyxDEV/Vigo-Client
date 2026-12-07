package fr.vigoria.client.items.foods;

import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemFood;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.world.World;

public class ItemConfiture extends ItemFood {
	
	public ItemConfiture() {
		super(1, 0.2f, false);
		setAlwaysEdible();
		setCreativeTab(CreativeTabs.tabVigoria);
		setMaxStackSize(4);
	}
	
	@Override
	protected void onFoodEaten(ItemStack item, World world, EntityPlayer player) {
		
		if(!world.isClient) {
			player.addPotionEffect(new PotionEffect(Potion.moveSpeed.id, 9600, 1));
			player.addPotionEffect(new PotionEffect(Potion.fireResistance.id, 9600, 0));
			player.addPotionEffect(new PotionEffect(Potion.damageBoost.id, 9600, 0));
			}
	}
}
