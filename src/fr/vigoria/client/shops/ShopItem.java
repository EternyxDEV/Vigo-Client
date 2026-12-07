package fr.vigoria.client.shops;

import fr.vigoria.client.utils.IdentifiableItem;
import lombok.Getter;
import lombok.Setter;
import net.minecraft.item.ItemStack;

@Getter @Setter
public class ShopItem extends IdentifiableItem {

	private double price, sellPrice;
	private boolean buyable, sellable;
	
	public ShopItem(String uniqueId, ItemStack item, double price, double sellPrice, boolean buyable, boolean sellable) {
		super(uniqueId, item);
		this.price = price;
		this.sellPrice = sellPrice;
		this.buyable = buyable;
		this.sellable = sellable;
	}
}
