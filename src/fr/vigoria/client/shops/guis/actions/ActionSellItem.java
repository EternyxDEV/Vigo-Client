package fr.vigoria.client.shops.guis.actions;

import fr.vigoria.client.guis.elements.actions.Action;
import fr.vigoria.client.shops.guis.GuiShop;
import fr.vigoria.client.shops.ShopItem;
import fr.vigoria.client.shops.ShopManager;
import fr.vigoria.client.utils.Utils;

public class ActionSellItem implements Action {

	private final ShopManager shopManager = ShopManager.getInstance();

	private final GuiShop current;
	
	public ActionSellItem(GuiShop current) {
		this.current = current;
	}
	
	@Override
	public void execute() {
		ShopItem selected = this.current.getCurrent();
		if(selected == null) {
			return;
		}
		int quantity = this.current.getQuantity();
		this.shopManager.sendSellPacket(selected, quantity);
		Utils.closeCurrentScreen();
	}
}
