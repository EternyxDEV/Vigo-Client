package fr.vigoria.client.trades.guis.actions;

import fr.vigoria.client.guis.elements.actions.Action;
import fr.vigoria.client.trades.guis.ElementTradeButton;
import fr.vigoria.client.trades.Trade;
import fr.vigoria.client.trades.TradeManager;

public class ActionSelectItem implements Action {

	private final TradeManager tradeManager = TradeManager.getInstance();
	private final int index;
	private final ElementTradeButton button;
	
	public ActionSelectItem(int index, ElementTradeButton button) {
		this.index = index;
		this.button = button;
	}
	
	@Override
	public void execute() {
		Trade trade = this.tradeManager.getTrade();
		if(trade != null) {
			if(trade.isReady()) {
				return;
			}
		}
		this.tradeManager.sendSelectPacket(this.index);
		this.button.updateStatus();
	}
}
