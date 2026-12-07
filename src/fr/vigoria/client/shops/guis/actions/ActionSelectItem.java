package fr.vigoria.client.shops.guis.actions;

import fr.vigoria.client.guis.elements.actions.Action;
import fr.vigoria.client.shops.guis.GuiShop;
import fr.vigoria.client.shops.ShopItem;

public class ActionSelectItem implements Action {

	private final GuiShop current;
	private final ShopItem item;
	
	public ActionSelectItem(GuiShop current, ShopItem item) {
		this.current = current;
		this.item = item;
	}
	
	@Override
	public void execute() {
		this.current.setCurrent(this.item);
	}
}
