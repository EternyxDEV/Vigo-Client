package fr.vigoria.client.casino.types.rps.guis.actions;

import fr.vigoria.client.casino.types.rps.RpsBet;
import fr.vigoria.client.casino.types.rps.RpsManager;
import fr.vigoria.client.guis.elements.actions.Action;
import fr.vigoria.client.utils.Utils;

public class ActionSelectMatch implements Action {

	private final RpsBet bet;
	
	public ActionSelectMatch(RpsBet bet) {
		this.bet = bet;
	}

	@Override
	public void execute() {
		Utils.closeCurrentScreen();
		if(this.bet.isOwner()) {
			RpsManager.getInstance().sendDeleteBetPacket();
			return;
		}
		RpsManager.getInstance().sendSelectMatchPacket(this.bet);
	}
}
