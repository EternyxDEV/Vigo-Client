package fr.vigoria.client.fishings;

import fr.vigoria.client.fishings.items.ItemFishHook;
import fr.vigoria.client.fishings.items.ItemWorm;
import net.minecraft.item.ItemStack;

/**
 * @Author DreaMzy
 * @create 06/09/2022
 */
public class FishingRodConfigurationUtils {

    /**
     * Permet de savoir si cet objet est un vers de terre
     */
    public static boolean isAnWorm(ItemStack current) {
        return current.getItem() instanceof ItemWorm;
    }

    /**
     * Permet de savoir si cet objet est un hameçon
     */
    public static boolean isAnFishHook(ItemStack current) {
        return current.getItem() instanceof ItemFishHook;
    }
}
