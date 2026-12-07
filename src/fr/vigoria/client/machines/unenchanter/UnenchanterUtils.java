package fr.vigoria.client.machines.unenchanter;

import net.minecraft.enchantment.Enchantment;
import net.minecraft.item.ItemStack;

import java.util.ArrayList;
import java.util.List;

public class UnenchanterUtils {

	public static boolean isValidItem(ItemStack item) {
		return getAvailableEnchantments(item).length > 0;
	}

	public static Enchantment[] getAvailableEnchantments(ItemStack item) {
		if (item == null) return new Enchantment[0];
		Enchantment[] candidates = {
				Enchantment.addedDamage,
				Enchantment.bonusDurability,
				Enchantment.resilience,
				Enchantment.intermediateRecovery
		};
		List<Enchantment> available = new ArrayList<Enchantment>();
		for (Enchantment enchantment : candidates) {
			if (enchantment.canApply(item)) available.add(enchantment);
		}
		return available.toArray(new Enchantment[available.size()]);
	}
}
