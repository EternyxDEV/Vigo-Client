package fr.vigoria.client.shops.guis;

import fr.vigoria.client.guis.elements.ElementItem;
import fr.vigoria.client.guis.elements.actions.Action;
import fr.vigoria.client.guis.elements.buttons.ElementTexturedButton;
import fr.vigoria.client.resources.Resource;
import fr.vigoria.client.shops.Shop;
import fr.vigoria.client.shops.ShopCategory;
import net.minecraft.item.ItemStack;

public class ElementShopCategory extends ElementTexturedButton {

	private final Shop shop;
	private ShopCategory category;
	private boolean isLastElement;
	
	public ElementShopCategory(Action action, Shop shop, boolean isLastElement, int posX, int posY, int width, int height) {
		super(action, Resource.SHOP_CATEGORY_STAND, posX, posY, width, height);
		this.shop = shop;
		this.isLastElement = isLastElement;

		ShopCategory category = ShopCategory.getCategory(shop);
		if(category != null) {
			this.category = category;
			this.setResource(category.getResource());
		}
	}

	@Override
	public void modifiers() {
		if(this.category == null) {
			ItemStack item = this.shop.getStand();
			ElementItem stand = new ElementItem(item, this.getPosX() + 7, this.getPosY() + 6);
			stand.setItemSize(32);
			stand.setHoveredInformations(false);
			if(this.isLastElement) stand.setSide(false);
			stand.display();
		}
	}
}
