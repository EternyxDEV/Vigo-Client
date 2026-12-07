package fr.vigoria.client.settings.tpyes;

import fr.vigoria.client.settings.Settings;

public class ToggleSprintSettings extends Settings {

	@Override
	public String getName() {
		return  "" + (this.active() ? "&a&l" : "&c&l") + "Sprint automatique";
	}

	@Override
	public String getDescription() {
		return "&eCourrir &6automatiquement &esans rien &6faire &e!";
	}

	@Override
	public boolean active() {
		return this.getConfig().isEnableToggleSprint();
	}

	@Override
	public void execute() {
		this.getConfig().setEnableToggleSprint(!this.active());
	}
}
