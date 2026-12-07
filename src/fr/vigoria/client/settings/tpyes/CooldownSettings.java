package fr.vigoria.client.settings.tpyes;

import fr.vigoria.client.settings.Settings;

public class CooldownSettings extends Settings {

	@Override
	public String getName() {
		return "" + (this.active() ? "&a&l" : "&c&l") + "Cooldown";
	}

	@Override
	public String getDescription() {
		return "&6Afficher &el'utilisation de certain &6item &e!";
	}

	@Override
	public boolean active() {
		return this.getConfig().isEnableCooldowns();
	}

	@Override
	public void execute() {
		this.getConfig().setEnableCooldowns(!this.active());
	}
}
