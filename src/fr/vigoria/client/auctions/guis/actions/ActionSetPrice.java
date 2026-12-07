package fr.vigoria.client.auctions.guis.actions;

import com.google.common.primitives.Doubles;
import fr.vigoria.client.auctions.guis.GuiAuctionSell;
import fr.vigoria.client.guis.elements.ElementTextBox.TextUpdate;

public class ActionSetPrice extends TextUpdate {

	private final GuiAuctionSell current;
	
	public ActionSetPrice(GuiAuctionSell current) {
		this.current = current;
	}
	
	@Override
	public void onTextUpdate(String text) {
		Double price = Doubles.tryParse(text);
		if (text == null || price == null || price <= 0) {
			text = "Prix invalide!";
			return;
		}
		this.current.setPrice(price);
	}
}
