package fr.vigoria.client.enchantments;

import net.minecraft.enchantment.EnchantmentDamage;
import net.minecraft.entity.EnumCreatureAttribute;
import net.minecraft.util.StatCollector;

/** Adds a percentage damage bonus and is applied by the enhanced enchanting table. */
public class EnchantmentAddedDamage extends EnchantmentDamage {

    public EnchantmentAddedDamage(int id, int weight) {
        super(id, weight, 0);
    }

    @Override
    public int getMaxLevel() {
        return 3;
    }

    @Override
    public int getMinEnchantability(int level) {
        return 200;
    }

    @Override
    public int getMaxEnchantability(int level) {
        return 200;
    }

    @Override
    public String getName() {
        return "enchantment.addedDamage";
    }

    @Override
    public String getTranslatedName(int level) {
        return StatCollector.translateToLocal("enchantment.addedDamage") + " : "
                + StatCollector.translateToLocal("enchantment.level." + level) + " (+" + (level * 5) + "%)";
    }

    @Override
    public float func_152376_a(int level, EnumCreatureAttribute creatureAttribute) {
        return 0.0F;
    }
}
