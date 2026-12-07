package fr.vigoria.client.shops.guis;

import fr.vigoria.client.guis.elements.ElementItem;
import fr.vigoria.client.guis.elements.actions.Action;
import fr.vigoria.client.guis.elements.buttons.ElementTexturedButton;
import fr.vigoria.client.resources.Resource;
import fr.vigoria.client.shops.ShopItem;
import fr.vigoria.client.utils.Colors;
import fr.vigoria.client.utils.Utils;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class ElementShopItem extends ElementTexturedButton {

	private ShopItem item;
	
	public ElementShopItem(Action action, ShopItem item, int posX, int posY, int width, int height) {
		super(action, Resource.SHOP_ITEM_STAND, posX, posY, width, height);
		this.item = item;
		this.setSecondColor(Colors.WHITE);
	}

	@Override
	public void display() {	
		super.display();

		ElementItem item = new ElementItem(this.item.getItem(), this.getPosX() + 5, this.getPosY() + 4);
		item.setHoveredInformations(false);
		item.setSide(this.isSide());
		item.display();

		String itemName = "&7" + this.item.getItem().getDisplayName();
		String title = Utils.ellipsis(itemName, 13);
		Utils.displayString(title, this.getPosX() + 35, this.getPosY() + 9);
	}
}
