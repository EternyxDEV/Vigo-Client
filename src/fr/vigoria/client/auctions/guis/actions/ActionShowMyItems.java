package fr.vigoria.client.auctions.guis.actions;

import fr.vigoria.client.auctions.guis.GuiAuction;
import fr.vigoria.client.guis.elements.actions.Action;

public class ActionShowMyItems implements Action {

	private final GuiAuction current;
	
	public ActionShowMyItems(GuiAuction current) {
		this.current = current;
	}

	@Override
	public void execute() {
		boolean status = !this.current.isShowOwnItem();
		this.current.setShowOwnItem(status);
	}

}
