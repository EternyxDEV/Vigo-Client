package fr.vigoria.client.enchantments;

import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnumEnchantmentType;

/**
 * @Author DreaMzy
 * @create 15/06/2023
 */
public abstract class SpecialEnchantment extends Enchantment {

    public SpecialEnchantment(int p_i1926_1_, int p_i1926_2_, EnumEnchantmentType p_i1926_3_) {
        super(p_i1926_1_, p_i1926_2_, p_i1926_3_);
    }

    public int getMinEnchantability(int enchantability) {
        return 200;
    }

    public int getMaxEnchantability(int enchantability) {
        return 200;
    }
}
