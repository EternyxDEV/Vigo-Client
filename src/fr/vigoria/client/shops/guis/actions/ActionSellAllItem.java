package fr.vigoria.client.shops.guis.actions;

import fr.vigoria.client.guis.elements.actions.Action;
import fr.vigoria.client.shops.guis.GuiShop;
import fr.vigoria.client.shops.ShopItem;
import fr.vigoria.client.shops.ShopManager;
import fr.vigoria.client.utils.Utils;

public class ActionSellAllItem implements Action {

	private final ShopManager shopManager = ShopManager.getInstance();

	private final GuiShop current;

	public ActionSellAllItem(GuiShop current) {
		this.current = current;
	}
	
	@Override
	public void execute() {
		ShopItem selected = this.current.getCurrent();
		if(selected == null) {
			return;
		}
		this.shopManager.sendSellAllPacket(selected);
		Utils.closeCurrentScreen();
	}
}
