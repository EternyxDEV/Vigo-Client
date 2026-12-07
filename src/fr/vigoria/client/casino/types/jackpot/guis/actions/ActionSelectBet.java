package fr.vigoria.client.casino.types.jackpot.guis.actions;

import fr.vigoria.client.casino.types.jackpot.guis.GuiJackpot;
import fr.vigoria.client.guis.elements.actions.Action;
import fr.vigoria.client.guis.elements.buttons.ElementButtonQuantity;

public class ActionSelectBet implements Action {

	private final GuiJackpot current;
	private final ElementButtonQuantity button;

	public ActionSelectBet(GuiJackpot current, ElementButtonQuantity button) {
		this.current = current;
		this.button = button;
	}
	
	@Override
	public void execute() {
		if(this.button.getAmountSelected() >= (this.button.getAmounts().size() - 1)) {
			this.button.setAmountSelected(0);
		} else {
			this.button.setAmountSelected(this.button.getAmountSelected() + 1);
		}
		this.button.updateQuantity();
		this.current.setNewBet(this.button.getQuantity());
	}
}
