package fr.vigoria.client.settings;

import fr.vigoria.client.guis.elements.actions.Action;

public class ActionProcessSettings implements Action {
	
	private Settings settings;

	public ActionProcessSettings(Settings settings) {
		this.settings = settings;
	}

	@Override
	public void execute() {
		this.settings.execute();
	}
}
