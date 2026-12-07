package fr.vigoria.client.enchantments;

import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnumEnchantmentType;

/** Client-side representation of the rare Heroes sword enchantment. */
public class EnchantmentHeroes extends Enchantment {
    public EnchantmentHeroes(int id, int weight) {
        super(id, weight, EnumEnchantmentType.weapon);
    }

    @Override public int getMaxLevel() { return 1; }
    @Override public int getMinEnchantability(int level) { return 30; }
    @Override public int getMaxEnchantability(int level) { return 50; }
    @Override public String getName() { return "enchantment.heroes"; }
}
