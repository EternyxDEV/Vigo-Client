package fr.vigoria.client.enchantments;

import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnumEnchantmentType;
import net.minecraft.item.ItemPickaxe;
import net.minecraft.item.ItemStack;

public class EnchantmentIntermediateRecovery extends Enchantment {
    public EnchantmentIntermediateRecovery(int id, int weight) {
        super(id, weight, EnumEnchantmentType.digger);
    }

    @Override public int getMaxLevel() { return 1; }
    @Override public int getMinEnchantability(int level) { return 25; }
    @Override public int getMaxEnchantability(int level) { return 45; }
    @Override public String getName() { return "enchantment.intermediateRecovery"; }

    @Override
    public boolean canApply(ItemStack stack) {
        return stack != null && stack.getItem() instanceof ItemPickaxe;
    }
}
