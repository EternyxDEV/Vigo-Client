package fr.vigoria.client.shops.guis.actions;

import fr.vigoria.client.guis.elements.actions.Action;
import fr.vigoria.client.guis.elements.buttons.ElementButtonQuantity;
import fr.vigoria.client.shops.guis.GuiShop;

public class ActionSelectQuantity implements Action {

	private final GuiShop current;
	private final ElementButtonQuantity button;

	public ActionSelectQuantity(GuiShop current, ElementButtonQuantity button) {
		this.current = current;
		this.button = button;
	}
	
	@Override
	public void execute() {
		if(this.button.getAmountSelected() >= 9) {
			this.button.setAmountSelected(0);
		} else {
			this.button.setAmountSelected(this.button.getAmountSelected() + 1);
		}
		this.button.updateQuantity();
		this.current.setQuantity(this.button.getQuantity());
	}
}
