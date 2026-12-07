package fr.vigoria.client.enchantments;

import net.minecraft.enchantment.EnumEnchantmentType;

public class EnchantmentSharpBlade extends SpecialEnchantment {

    public EnchantmentSharpBlade(int par1, int par2) {
        super(par1, par2, EnumEnchantmentType.weapon);
        this.setName("sharpBlade");
    }

    public int getMaxLevel() {
        return 3;
    }
}
