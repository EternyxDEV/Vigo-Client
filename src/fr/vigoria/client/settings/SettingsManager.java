package fr.vigoria.client.settings;

import java.util.List;

import com.google.common.collect.Lists;

import fr.vigoria.client.settings.tpyes.*;
import lombok.Getter;

@Getter
public class SettingsManager {
	
    private static @Getter SettingsManager instance;
    private List<Settings> settings;
    
    public SettingsManager() {
        instance = this;
        this.settings = Lists.newArrayList();
        
        this.registersSettings();
    }
    
    public void addSettings(Settings settings) {
    	this.settings.add(settings);
    }
    
    public void registersSettings() { 
    	this.addSettings(new ArmorHUDSettings());
    	this.addSettings(new CooldownSettings());
    	this.addSettings(new FastChatSettings());
    	this.addSettings(new OtherHUDSettings());
    	this.addSettings(new ToggleSneakSettings());
    	this.addSettings(new ToggleSprintSettings());
        this.addSettings(new PotionsHUDSettings());
        this.addSettings(new FullBrightSettings());
	    this.addSettings(new CPSSettings());
	    this.addSettings(new HealPotionsSettings());
	    this.addSettings(new ClaimNameSettings());
        this.addSettings(new ToggleSprintSettings());
        this.addSettings(new ToggleViewMailBoxSettings());
    }
}
