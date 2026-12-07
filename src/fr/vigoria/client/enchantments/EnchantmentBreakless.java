package fr.vigoria.client.enchantments;

import net.minecraft.enchantment.EnumEnchantmentType;

public class EnchantmentBreakless extends SpecialEnchantment {

    public EnchantmentBreakless(int par1, int par2) {
        super(par1, par2, EnumEnchantmentType.armor);
        this.setName("breakless");
    }

    public int getMaxLevel() {
        return 3;
    }
}
