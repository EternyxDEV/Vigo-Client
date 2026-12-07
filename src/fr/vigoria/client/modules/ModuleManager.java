package fr.vigoria.client.modules;

import com.google.common.collect.Lists;
import fr.vigoria.client.configs.Config;
import fr.vigoria.client.configs.ConfigManager;
import fr.vigoria.client.modules.types.*;
import fr.vigoria.client.modules.types.keystrokes.ModuleKeystroke;
import fr.vigoria.client.modules.types.ModuleFullbright;
import fr.vigoria.client.modules.types.pings.ModulePing;
import lombok.Getter;

import java.util.List;

public class ModuleManager {

	private static @Getter ModuleManager instance;
	private @Getter final List<Module> modules;
	private final ConfigManager configManager = ConfigManager.getInstance();
	
	public ModuleManager() {
		instance = this;
		this.modules = Lists.newArrayList();

		Config config = ConfigManager.getInstance().getConfig();
		this.addModule(new ModuleKeystroke(config.getKeystrokePosX(), config.getKeystrokePosY()));
		this.addModule(new ModuleArmorAndPotions(config.getArmorPosX(), config.getArmorPosY()));
		this.addModule(new ModuleToggleSprint(":sprint: &7Sprint&f&7: ", config.getToggleSprintPosX(), config.getToggleSprintPosY()));
		this.addModule(new ModuleToggleSneak(":sprint: &7Sneak&f&7: ", config.getToggleSneakPosX(), config.getToggleSneakPosY()));
		this.addModule(new ModuleFPS("&7fps", config.getFpsDisplayPosX(), config.getFpsDisplayPosY()));
		this.addModule(new ModuleCPS(config.getCpsPosX(), config.getCpsPosY()));
		this.addModule(new ModuleHealPotions(config.getHealPotionsPosX(), config.getHealPotionsPosY()));
		this.addModule(new ModuleClaim(config.getClaimNamePosX(), config.getClaimNamePosY()));
		this.addModule(new ModuleCooldown(config.getCooldownPosX(), config.getCooldownPosY()));
		this.addModule(new ModulePing(config.getPingPosX(), config.getPingPosY()));
		this.addModule(new ModuleLongView(config.getLongViewPosX(), config.getLongViewPosY()));
		this.addModule(new ModuleJob(config.getJobExperiencePosX(), config.getJobExperiencePosY()));
		this.addModule(new ModuleScoreboard(config.getScoreboardPosX(), config.getScoreboardPosY()));
		this.addModule(new ModuleTab(config.getTabPosX(), config.getTabPosY()));
		this.addModule(new ModulePotions(config.getPotionsPosX(), config.getPotionsPosY()));
		this.addModule(new ModuleFullbright(config.getFullbrightPosX(), config.getFullbrightPosY()));
		this.addModule(new ModuleViewBox(config.getViewBoxPosX(), config.getViewBoxPosY()));
	}
	
	public void addModule(Module module) {
		this.modules.add(module);
	}

	public void save() {
		this.modules.forEach(module -> module.save());
	}
	
	public Module hasSameCoordinate(int coordinateType, Module moduleWidget) {
		return this.modules.stream().filter(element -> sameCoordinnate(coordinateType, moduleWidget, element)).findAny().orElse(null);
	}
	
	private boolean sameCoordinnate(int coordinateType, Module module, Module element) {
		if (element.equals(module)) {
			return false;	
		}
		switch (coordinateType) {
			case 1:
				return element.getPosY() - 2 == module.getPosY() - 2;
			case 2:
				return element.getPosX() - 2 == module.getPosX() - 2;
			case 3:
				return element.getPosY() - 2 + element.getHeight() == module.getPosY() - 2;
			case 4:
				return element.getPosX() - 2 + element.getWidth() == module.getPosX() - 2;
			default:
				return false;
		}
	}
}
