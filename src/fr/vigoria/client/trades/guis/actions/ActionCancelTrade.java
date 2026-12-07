package fr.vigoria.client.trades.guis.actions;

import fr.vigoria.client.guis.elements.actions.Action;
import fr.vigoria.client.trades.TradeManager;

public class ActionCancelTrade implements Action {

	private final TradeManager tradeManager = TradeManager.getInstance();
	
	@Override
	public void execute() {
		this.tradeManager.sendCancelPacket();
	}
}
