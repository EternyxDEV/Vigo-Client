package fr.vigoria.client.auctions.guis.actions;

import fr.vigoria.client.auctions.AuctionManager;
import fr.vigoria.client.auctions.guis.GuiAuctionSell;
import fr.vigoria.client.guis.elements.actions.Action;
import fr.vigoria.client.utils.Utils;

public class ActionSellItem implements Action {

	private final AuctionManager auctionManager = AuctionManager.getInstance();
	private final GuiAuctionSell current;
	
	public ActionSellItem(GuiAuctionSell current) {
		this.current = current;
	}
	
	@Override
	public void execute() {
		double price = this.current.getPrice();
		this.auctionManager.sendSellPacket(price);
		Utils.closeCurrentScreen();
	}
}
