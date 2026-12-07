package fr.vigoria.client.casino.types.rps.guis.actions;

import fr.vigoria.client.casino.types.rps.RpsManager;
import fr.vigoria.client.guis.elements.actions.Action;
import fr.vigoria.client.utils.Utils;

public class ActionCancelMatch implements Action {

	@Override
	public void execute() {
		RpsManager.getInstance().sendCancelMatchPacket();
		Utils.closeCurrentScreen();
	}
}
