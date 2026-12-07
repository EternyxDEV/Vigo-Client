package fr.vigoria.client.enchantments;

import com.google.common.collect.Lists;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

import java.util.List;

/**
 * @Author DreaMzy
 * @create 16/09/2022
 */
public class EnchantmentUtils {

    public static final List<Enchantment> VIGORIA_ENCHANTMENTS = Lists.newArrayList(
            Enchantment.breakless, Enchantment.expBonus, Enchantment.berserker, Enchantment.waterWalker,
            Enchantment.damagePearl, Enchantment.sharpBlade, Enchantment.addedDamage
    );

    public static final List<Enchantment> SPECIAL_ENCHANTMENTS = Lists.newArrayList(
            Enchantment.punch, Enchantment.protection, Enchantment.sharpness, Enchantment.unbreaking, Enchantment.infinity
    );

    public static boolean isEnchantableBook(ItemStack current) {
        Item item = current.getItem();
        return item == Items.book || item == Items.prenite_book || item == Items.sylvanite_book || item == Items.bornite_book || item == Items.vigornite_book;
    }

    public static boolean isPunchBook(ItemStack current) {
        if (current == null) return false;
        Item item = current.getItem();
        return item == Items.prenite_book || item == Items.sylvanite_book
                || item == Items.bornite_book || item == Items.vigornite_book;
    }

    public static boolean isPunchEnchantedBook(ItemStack current) {
        return current != null && current.getItem() == Items.enchanted_book
                && current.hasTagCompound() && current.getTagCompound().getBoolean("VigoriaPunchBook");
    }

    public static double getEnchantabilityBoost(ItemStack current) {
        Item item = current.getItem();
        if(item == Items.prenite_book) {
            return 16.0D;
        } else if(item == Items.sylvanite_book) {
            return 33.0D;
        } else if(item == Items.bornite_book) {
            return 50.0D;
        } else if(item == Items.vigornite_book) {
            return 100.0D;
        }
        return 0.0D;
    }

    public static boolean isSpecialEnchantment(Enchantment enchantment) {
        return SPECIAL_ENCHANTMENTS.contains(enchantment);
    }

    public static boolean isVigoriaEnchantment(Enchantment enchantment) {
        return VIGORIA_ENCHANTMENTS.contains(enchantment);
    }

    public static boolean hasDamagePearlEnchantment(EntityLivingBase thrower) {
        ItemStack helmet = thrower.getEquipmentInSlot(3);
        return helmet != null && EnchantmentHelper.getEnchantmentLevel(Enchantment.damagePearl.effectId, helmet) > 0;
    }
}
