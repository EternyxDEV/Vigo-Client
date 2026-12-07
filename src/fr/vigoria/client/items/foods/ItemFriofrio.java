package fr.vigoria.client.items.foods;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemFood;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.world.World;

public class ItemFriofrio extends ItemFood {

	public ItemFriofrio() {
		super(1, 0.2f, false);
		this.setAlwaysEdible();
		this.setMaxStackSize(4);
	}
	
	@Override
	protected void onFoodEaten(ItemStack item, World world, EntityPlayer player) {
		if(!world.isClient) {
			player.addPotionEffect(new PotionEffect(Potion.digSpeed.id, 6000, 1));
		}
		
	}
}
