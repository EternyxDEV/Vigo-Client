package fr.vigoria.client.items.foods;

import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.EnumAction;
import net.minecraft.item.ItemFood;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.world.World;

public class ItemDesinfectant extends ItemFood {

	public ItemDesinfectant() {
		super(1, 0.2f, false);
		setAlwaysEdible();
		setCreativeTab(CreativeTabs.tabVigoria);
		setMaxStackSize(4);
	}

    public boolean hasEffect(ItemStack par1ItemStack)
    {
        return true;
    }
    
    public ItemStack onEaten(ItemStack par1ItemStack, World par2World, EntityPlayer par3EntityPlayer)
    {
        if (!par3EntityPlayer.capabilities.isCreativeMode)
        {
            --par1ItemStack.stackSize;
        }

		if (!par2World.isClient) {
			if(par3EntityPlayer.isPotionActive(Potion.poison)) {
				par3EntityPlayer.removePotionEffect(Potion.poison.id);
				par3EntityPlayer.addPotionEffect(new PotionEffect(Potion.heal.id, 1, 0));
			}
		}

        return par1ItemStack.stackSize <= 0 ? new ItemStack(Items.glass_bottle) : par1ItemStack;
    }
    
    public int getMaxItemUseDuration(ItemStack par1ItemStack)
    {
        return 32;
    }
    
    public EnumAction getItemUseAction(ItemStack par1ItemStack)
    {
        return EnumAction.drink;
    }
    
    public ItemStack onItemRightClick(ItemStack par1ItemStack, World par2World, EntityPlayer par3EntityPlayer)
    {
        par3EntityPlayer.setItemInUse(par1ItemStack, this.getMaxItemUseDuration(par1ItemStack));
        return par1ItemStack;
    }
}