package fr.vigoria.client.auctions.guis.actions;

import fr.vigoria.client.auctions.AuctionFilter;
import fr.vigoria.client.auctions.guis.GuiAuction;
import fr.vigoria.client.guis.elements.actions.Action;

public class ActionSelectFilter implements Action {

	private final GuiAuction current;
	
	public ActionSelectFilter(GuiAuction current) {
		this.current = current;
	}
	
	@Override
	public void execute() {
		AuctionFilter filter = current.getCurrentFilter();
		AuctionFilter nextFilter = AuctionFilter.getNextFilter(filter);
		this.current.setCurrentFilter(nextFilter);
		this.current.displayPage();
	}
}
