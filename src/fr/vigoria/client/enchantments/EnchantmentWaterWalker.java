package fr.vigoria.client.enchantments;

import net.minecraft.enchantment.EnumEnchantmentType;

public class EnchantmentWaterWalker extends SpecialEnchantment {

    public EnchantmentWaterWalker(int par1, int par2) {
        super(par1, par2, EnumEnchantmentType.armor_feet);
        this.setName("waterWalker");
    }

    public int getMaxLevel() {
        return 1;
    }
}
