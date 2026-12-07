package fr.vigoria.client.settings.tpyes;

import fr.vigoria.client.settings.Settings;

public class FastChatSettings extends Settings {

	@Override
	public String getName() {
		return this.active() ? "&a&lFast Chat" : "&c&lFast Chat";
	}

	@Override
	public String getDescription() {
		return "&eRend votre chat plus &afluide &eet regroupe les messages identiques.";
	}

	@Override
	public boolean active() {
		return this.getConfig().isEnableFastChat();
	}

	@Override
	public void execute() {
		this.getConfig().setEnableFastChat(!this.active());
	}
}