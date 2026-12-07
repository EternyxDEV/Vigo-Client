package fr.vigoria.client.enchantments;

import net.minecraft.enchantment.EnumEnchantmentType;

public class EnchantmentBerserker extends SpecialEnchantment {

    public EnchantmentBerserker(int par1, int par2) {
        super(par1, par2, EnumEnchantmentType.custom_axe);
        this.setName("berserker");
    }

    public int getMaxLevel() {
        return 3;
    }
}
