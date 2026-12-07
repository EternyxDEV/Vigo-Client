package fr.vigoria.client.auctions.guis.actions;

import fr.vigoria.client.auctions.guis.GuiAuction;
import fr.vigoria.client.guis.elements.actions.Action;

public class ActionCancelBuy implements Action {

	private final GuiAuction current;
	
	public ActionCancelBuy(GuiAuction current) {
		this.current = current;
	}

	@Override
	public void execute() {
		this.current.resetInformations();
		this.current.activeElements(true);		
	}
}
