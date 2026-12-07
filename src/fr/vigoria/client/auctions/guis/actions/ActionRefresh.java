package fr.vigoria.client.auctions.guis.actions;

import fr.vigoria.client.auctions.AuctionManager;
import fr.vigoria.client.guis.elements.actions.Action;

public class ActionRefresh implements Action {

	private final AuctionManager auctionManager = AuctionManager.getInstance();
	
	@Override
	public void execute() {
		this.auctionManager.sendCollectPacket();
	}
}
