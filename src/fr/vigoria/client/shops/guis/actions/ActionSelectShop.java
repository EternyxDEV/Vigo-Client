package fr.vigoria.client.shops.guis.actions;

import fr.vigoria.client.guis.elements.actions.Action;
import fr.vigoria.client.shops.Shop;
import fr.vigoria.client.shops.ShopManager;
import fr.vigoria.client.utils.Utils;

public class ActionSelectShop implements Action {

	private final ShopManager shopManager = ShopManager.getInstance();
	private final Shop shop;
	
	public ActionSelectShop(Shop shop) {
		this.shop = shop;
	}
	
	@Override
	public void execute() {
		Utils.closeCurrentScreen();
		this.shopManager.sendOpenShopPacket(this.shop);
	}
}
