package fr.vigoria.client.enchantments;

import net.minecraft.enchantment.EnumEnchantmentType;

public class EnchantmentHarvestedWealth extends SpecialEnchantment {

    public EnchantmentHarvestedWealth(int par1, int par2) {
        super(par1, par2, EnumEnchantmentType.serpe);
        this.setName("harvestedWealth");
    }

    public int getMaxLevel() {
        return 1;
    }
}
