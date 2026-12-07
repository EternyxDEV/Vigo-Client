package fr.vigoria.client.settings.tpyes;

import fr.vigoria.client.settings.Settings;

public class ArmorHUDSettings extends Settings {

	@Override
	public String getName() {
		return "" + (this.active() ? "&a&l" : "&c&l") + "Armure HUD";
	}

	@Override
	public String getDescription() {
		return "&eVoir la &6durabilité &ede votre &6armure &eet &6outils &e!";
	}

	@Override
	public boolean active() {
		return this.getConfig().isEnableArmorHud();
	}

	@Override
	public void execute() {
		this.getConfig().setEnableArmorHud(!this.active());
	}
}
