package fr.vigoria.client.trades.guis.actions;

import fr.vigoria.client.guis.elements.ElementTextBox;
import fr.vigoria.client.guis.elements.actions.Action;
import fr.vigoria.client.trades.guis.GuiTrade;
import fr.vigoria.client.trades.Trade;

public class ActionEditCredits implements Action {

	private final GuiTrade current;
	
	public ActionEditCredits(GuiTrade current) {
		this.current = current;
	}
	
	@Override
	public void execute() {
		Trade trade = this.current.getTrade();
		if(trade != null) {
			if(trade.isReady()) {
				return;
			}
		}
		this.current.setEditingCredits(true);
		ElementTextBox field = this.current.getCreditsField();
		field.setVisible(true);
	}
}
