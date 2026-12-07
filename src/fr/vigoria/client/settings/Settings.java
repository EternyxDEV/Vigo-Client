package fr.vigoria.client.settings;

import fr.vigoria.client.configs.Config;
import fr.vigoria.client.configs.ConfigManager;
import lombok.Getter;

@Getter
public abstract class Settings {
	
	private final Config config = ConfigManager.getInstance().getConfig();
	
	public abstract String getName();
	public abstract String getDescription();
	public abstract boolean active();
	public abstract void execute();

}
