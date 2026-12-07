package fr.vigoria.client.trades.guis.actions;

import fr.vigoria.client.guis.elements.ElementTextBox;
import fr.vigoria.client.guis.elements.actions.Action;
import fr.vigoria.client.trades.guis.GuiTrade;
import fr.vigoria.client.trades.Trade;

public class ActionEditMoney implements Action {

	private final GuiTrade current;
	
	public ActionEditMoney(GuiTrade current) {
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
		this.current.setEditingMoney(true);
		ElementTextBox field = this.current.getMoneyField();
		field.setVisible(true);
	}
}
