package fr.vigoria.client.enchantments;

import net.minecraft.enchantment.EnumEnchantmentType;

public class EnchantmentExpBonus extends SpecialEnchantment {

    public EnchantmentExpBonus(int par1, int par2) {
        super(par1, par2, EnumEnchantmentType.sword_and_pickaxe);
        this.setName("expBonus");
    }

    public int getMaxLevel() {
        return 3;
    }
}
