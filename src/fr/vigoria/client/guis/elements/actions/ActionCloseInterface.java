package fr.vigoria.client.guis.elements.actions;

import fr.vigoria.client.utils.Utils;

import fr.vigoria.client.utils.Utils;

public class ActionCloseInterface implements Action {

	@Override
	public void execute() {
		Utils.closeCurrentScreen();
	}
}
