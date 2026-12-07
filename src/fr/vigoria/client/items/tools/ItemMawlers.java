package fr.vigoria.client.items.tools;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.DamageSource;

import java.util.Random;

/**
 * @Author DreaMzy
 * @create 02/07/2023
 */
public class ItemMawlers extends Item {

    private static final Random random = new Random();
    private static final float BONUS_DAMAGE_CHANCE = 0.3f; // 3% de chance

    public ItemMawlers() {
        this.setMaxStackSize(1);
        this.setMaxDamage(149); // = 150
    }

    @Override
    public boolean hitEntity(ItemStack stack, EntityLivingBase target, EntityLivingBase attacker) {
        // Dommage l'outil
        stack.damageItem(1, attacker);


        if (random.nextFloat() < BONUS_DAMAGE_CHANCE) {

            float bonusDamage = 1.0f + random.nextFloat() * 3.0f; // 1.0 à 4.0

            // Applique les dégâts bonus
            target.attackEntityFrom(DamageSource.causePlayerDamage((EntityPlayer) attacker), bonusDamage);
        }

        return true;
    }
}