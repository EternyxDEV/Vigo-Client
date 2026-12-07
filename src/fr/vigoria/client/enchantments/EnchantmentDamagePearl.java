package fr.vigoria.client.enchantments;

import net.minecraft.enchantment.EnumEnchantmentType;

public class EnchantmentDamagePearl extends SpecialEnchantment {

    public EnchantmentDamagePearl(int par1, int par2) {
        super(par1, par2, EnumEnchantmentType.armor_head);
        this.setName("damagePearl");
    }

    public int getMaxLevel() {
        return 1;
    }
}
