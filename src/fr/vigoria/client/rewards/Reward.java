package fr.vigoria.client.rewards;

import java.util.List;

import lombok.Getter;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

@Getter
public class Reward {

	private final int day;
	private final List<ItemStack> items;
	
	public Reward(int day, List<ItemStack> items) {
		this.day = day;
		this.items = items;
	}
	
	public ItemStack getDefaultItem() {
		if(this.items.isEmpty()) {
			return new ItemStack(Items.diamond);
		}
		return this.items.get(0);
	}
}
