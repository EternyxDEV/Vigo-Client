package fr.vigoria.client.auctions.guis.actions;

import fr.vigoria.client.auctions.guis.GuiAuction;
import fr.vigoria.client.guis.elements.ElementTextBox.TextUpdate;

public class ActionSearchItem extends TextUpdate {

	private final GuiAuction current;
	
	public ActionSearchItem(GuiAuction current) {
		this.current = current;
	}
	
	@Override
	public void onTextUpdate(String text) {
		this.current.setSearchValue(text);
	}
}
