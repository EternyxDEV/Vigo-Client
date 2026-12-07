package fr.vigoria.client.auctions.guis.actions;

import fr.vigoria.client.auctions.AuctionItem;
import fr.vigoria.client.auctions.guis.GuiAuction;
import fr.vigoria.client.guis.elements.actions.Action;

public class ActionSelectCurrentItem implements Action {

	private final GuiAuction current;
	private final AuctionItem item;
	
	public ActionSelectCurrentItem(GuiAuction current, AuctionItem item) {
		this.current = current;
		this.item = item;
	}
	
	@Override
	public void execute() {
		this.current.setCurrent(this.item);
		//this.current.clearOld("items");
		//this.current.clearOld("confirm");
		//this.current.clearOld("display");
		//this.current.clearOld("show");
		//this.current.clearOld("cancel");
	}
}
