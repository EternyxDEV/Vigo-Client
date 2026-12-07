package fr.vigoria.client.settings.tpyes;

import fr.vigoria.client.settings.Settings;

public class OtherHUDSettings extends Settings {

	@Override
	public String getName() {
		return "" + (this.active() ? "&a&l" : "&c&l") + "Keystroke";
	}

	@Override
	public String getDescription() {
		return "&eVoir les &6touches &esur votre &6écran &e!";
	}

	@Override
	public boolean active() {
		return this.getConfig().isEnableOtherHud();
	}

	@Override
	public void execute() {
		this.getConfig().setEnableOtherHud(!this.active());
	}
}
