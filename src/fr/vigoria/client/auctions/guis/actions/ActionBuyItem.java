package fr.vigoria.client.auctions.guis.actions;

import fr.vigoria.client.auctions.AuctionItem;
import fr.vigoria.client.auctions.AuctionManager;
import fr.vigoria.client.guis.elements.actions.Action;
import fr.vigoria.client.utils.Utils;

public class ActionBuyItem implements Action {

	private final AuctionManager auctionManager = AuctionManager.getInstance();
	private final AuctionItem item;
	
	public ActionBuyItem(AuctionItem item) {
		this.item = item;
	}
	
	@Override
	public void execute() {
		this.auctionManager.sendBuyPacket(item);
		Utils.closeCurrentScreen();
	}
}
