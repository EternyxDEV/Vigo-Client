package fr.vigoria.client.items.foods;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.EnumAction;
import net.minecraft.item.ItemSimpleFoiled;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.world.World;

public class ItemImprovedWine extends ItemSimpleFoiled {

    public ItemImprovedWine() {
        this.setMaxStackSize(1);
    }

    @Override
    public ItemStack onEaten(ItemStack item, World world, EntityPlayer player) {
        if (!player.capabilities.isCreativeMode) {
            --item.stackSize;
        }
        if (!world.isClient) {
            player.addPotionEffect(new PotionEffect(Potion.moveSpeed.id, (20 * 60) * 12, 1));
            player.addPotionEffect(new PotionEffect(Potion.fireResistance.id, (20 * 60) * 12, 0));
            player.addPotionEffect(new PotionEffect(Potion.regeneration.id, (20 * 10), 4));
        }
        return item.stackSize <= 0 ? new ItemStack(Items.glass_bottle) : item;
    }

    @Override
    public int getMaxItemUseDuration(ItemStack item) {
        return 32;
    }

    @Override
    public EnumAction getItemUseAction(ItemStack item) {
        return EnumAction.drink;
    }

    @Override
    public ItemStack onItemRightClick(ItemStack item, World world, EntityPlayer player) {
        player.setItemInUse(item, this.getMaxItemUseDuration(item));
        return item;
    }
}
