package fr.vigoria.client.enchantments;

import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnumEnchantmentType;
import net.minecraft.util.StatCollector;

public class EnchantmentResilience extends Enchantment {
    public EnchantmentResilience(int id, int weight) {
        super(id, weight, EnumEnchantmentType.armor);
    }

    @Override public int getMaxLevel() { return 3; }
    @Override public int getMinEnchantability(int level) { return 15 + (level - 1) * 10; }
    @Override public int getMaxEnchantability(int level) { return getMinEnchantability(level) + 15; }
    @Override public String getName() { return "enchantment.resilience"; }
    @Override public String getTranslatedName(int level) {
        return StatCollector.translateToLocal(getName()) + " : "
                + StatCollector.translateToLocal("enchantment.level." + level) + " ("
                + (level + 1) + "% / pièce)";
    }
}
