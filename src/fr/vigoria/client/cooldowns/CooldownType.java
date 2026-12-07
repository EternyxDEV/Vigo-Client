package fr.vigoria.client.cooldowns;

import lombok.Getter;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;

/**
 * @Author DreaMzy
 * @create 02/07/2023
 */
@Getter
public enum CooldownType {

    GOLDEN_APPLE(new ItemStack(Items.golden_apple, 1, (short) 0)),
    CHEAT_APPLE(new ItemStack(Items.golden_apple, 1, (short) 0)),
    MAWLERS(new ItemStack(Items.mawlers)),
    IMPROVED_WINE(new ItemStack(Items.improved_wine)),
    HEAL_STICK(new ItemStack(Items.heal_stick))
    ;

    private final ItemStack icon;

    CooldownType(ItemStack icon) {
        this.icon = icon;
    }
}
