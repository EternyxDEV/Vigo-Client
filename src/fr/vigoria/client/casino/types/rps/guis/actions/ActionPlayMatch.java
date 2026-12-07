package fr.vigoria.client.casino.types.rps.guis.actions;

import fr.vigoria.client.casino.types.rps.RpsManager;
import fr.vigoria.client.casino.types.rps.RpsMatch;
import fr.vigoria.client.casino.types.rps.RpsParticipant;
import fr.vigoria.client.casino.types.rps.RpsPlayType;
import fr.vigoria.client.guis.elements.actions.Action;

public class ActionPlayMatch implements Action {

	private final RpsMatch match;
	private final RpsPlayType play;

	public ActionPlayMatch(RpsMatch match, RpsPlayType play) {
		this.match = match;
		this.play = play;
	}

	@Override
	public void execute() {
		RpsParticipant participant = this.match.getCurrentParticipant();
		participant.setPlayType(play);
		RpsManager.getInstance().sendPlayMatchPacket(this.play);
	}
}
