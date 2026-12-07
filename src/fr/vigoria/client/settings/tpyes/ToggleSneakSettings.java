package fr.vigoria.client.settings.tpyes;

import fr.vigoria.client.settings.Settings;

public class ToggleSneakSettings extends Settings {

	@Override
	public String getName() {
		return  "" + (this.active() ? "&a&l" : "&c&l") + "Sneak automatique";
	}

	@Override
	public String getDescription() {
		return "&eSneak &6automatiquement &esans rien &6faire &e!";
	}

	@Override
	public boolean active() {
		return this.getConfig().isEnableToggleSneak();
	}

	@Override
	public void execute() {
		this.getConfig().setEnableToggleSneak(!this.active());
	}
}
