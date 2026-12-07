package fr.vigoria.client.shops;

import lombok.Getter;
import net.minecraft.item.ItemStack;

import java.util.List;

@Getter
public class Shop {

	private ItemStack stand;
	private final String name;
	private List<ShopItem> items;
	
	public Shop(ItemStack stand, String name) {
		this.stand = stand;
		this.name = name;
	}
	
	public Shop(String name, List<ShopItem> items) {
		this.name = name;
		this.items = items;
	}
}
