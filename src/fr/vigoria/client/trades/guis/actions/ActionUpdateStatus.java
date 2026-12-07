package fr.vigoria.client.trades.guis.actions;

import fr.vigoria.client.guis.elements.actions.Action;
import fr.vigoria.client.trades.TradeManager;
import fr.vigoria.client.trades.TradePlayer;

public class ActionUpdateStatus implements Action {

	private final TradeManager tradePacket = TradeManager.getInstance();
	private final TradePlayer participant;
	
	public ActionUpdateStatus(TradePlayer participant) {
		this.participant = participant;
	}
	
	@Override
	public void execute() {
		boolean newStatus = !this.participant.isReady();
		this.participant.setReady(newStatus);
		this.tradePacket.sendReadyPacket();
	}
}
