package fr.vigoria.client.configs;

import java.util.List;

import com.google.common.collect.Lists;
import com.google.common.primitives.Ints;

import fr.vigoria.client.utils.Utils;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class Config {

	private boolean enableToggleSprint;
	private boolean enableToggleSneak;
	private boolean enableKeystrokes;
	private boolean enableOtherHud;
	private boolean enableFPS;
	private boolean enablePing;
	private boolean enableCooldowns;
	private boolean enableJobExperience;
	private boolean enableFastChat;
	private boolean enableArmorHud;
	private boolean enablePotionsHud;
	private boolean enableFullbright;
	private boolean enableViewBox;
	private boolean enableCPS;
	private boolean enableHealPotionsHud;
	private boolean enableClaimNameHud;

	private int fastChatPosX;
	private int fastChatPosY;
	private int armorPosX;
	private int armorPosY;
	private int potionsPosX;
	private int potionsPosY;
	private int keystrokePosX;
	private int keystrokePosY;
	private int armorAndPotionsPosX;
	private int armorAndPotionsPosY;
	private int toggleSprintPosX;
	private int toggleSprintPosY;
	private int toggleSneakPosX;
	private int toggleSneakPosY;
	private int fpsDisplayPosX;
	private int fpsDisplayPosY;
	private int cooldownPosX;
	private int cooldownPosY;
	private int pingPosX;
	private int pingPosY;
	private int longViewPosX;
	private int longViewPosY;
	private int jobExperiencePosX;
	private int jobExperiencePosY;
	private int scoreboardPosX;
	private int scoreboardPosY;
	private int tabPosX;
	private int tabPosY;
	private int fullbrightPosX;
	private int fullbrightPosY;
	private int viewBoxPosX;
	private int viewBoxPosY;
	private int cpsPosX;
	private int cpsPosY;
	private int healPotionsPosX;
	private int healPotionsPosY;
	private int claimNamePosX;
	private int claimNamePosY;

	private String firstEmote;
	private String secondEmote;
	private String thirdEmote;
	private String fourthEmote;

	public Config() {
		this.enableToggleSprint = true;
		this.enableToggleSneak = false;
		this.enableKeystrokes = true;
		this.enableOtherHud = false;
		this.enableFPS = true;
		this.enablePing = true;
		this.enableCooldowns = true;
		this.enableJobExperience = true;
		this.enableArmorHud = true;
		this.enablePotionsHud = true;
		this.enableFastChat = true;
		this.enableFullbright = true;
		this.enableViewBox = true;
		this.enableCPS = true;
		this.enableHealPotionsHud = true;
		this.enableClaimNameHud = true;

		this.fastChatPosX = 50;
		this.fastChatPosY = 100;
		this.armorPosX = 2;
		this.armorPosY = 2;
		this.potionsPosX = 48;
		this.potionsPosY = 2;
		this.keystrokePosX = 5;
		this.keystrokePosY = 245;
		this.armorAndPotionsPosX = 5;
		this.armorAndPotionsPosY = 5;
		this.toggleSprintPosX = 290;
		this.toggleSprintPosY = 2;
		this.toggleSneakPosX = 290;
		this.toggleSneakPosY = 14;
		this.cooldownPosX = 5;
		this.cooldownPosY = 285;
		this.fpsDisplayPosX = 599;
		this.fpsDisplayPosY = 2;
		this.pingPosX = 364;
		this.pingPosY = 2;
		this.longViewPosX = 5;
		this.longViewPosY = 200;
		this.jobExperiencePosX = 250;
		this.jobExperiencePosY = 320;
		this.scoreboardPosX = 560;
		this.scoreboardPosY = 90;
		this.tabPosX = 150;
		this.tabPosY = 50;
		this.viewBoxPosX = 5;
		this.viewBoxPosY = 50;
		this.cpsPosX = 413;
		this.cpsPosY = 345;
		this.healPotionsPosX = 578;
		this.healPotionsPosY = 17;
		this.claimNamePosX = 227;
		this.claimNamePosY = 2;
		this.claimNamePosX = 2;
		this.claimNamePosY = 84;

		this.firstEmote = "default";
		this.secondEmote = "default";
		this.thirdEmote = "default";
		this.fourthEmote = "default";
	}
	
	public void updateValues(String[] values) {
		String alias = values[0];
		if(values.length >= 2) {
			String value = values[1];
			switch(alias) {
				case "enableClaimNameHud":
					this.enableClaimNameHud = value.equals("true");
					break;

				case "claimNamePosX":
					this.claimNamePosX = Ints.tryParse(value).intValue();
					break;

				case "claimNamePosY":
					this.claimNamePosY = Ints.tryParse(value).intValue();
					break;

				case "enableCPS":
					this.enableCPS = value.equals("true");
					break;

				case "enableHealPotionsHud":
					this.enableHealPotionsHud = value.equals("true");
					break;

				case "cpsPosX":
					this.cpsPosX = Ints.tryParse(value).intValue();
					break;

				case "cpsPosY":
					this.cpsPosY = Ints.tryParse(value).intValue();
					break;

				case "healPotionsPosX":
					this.healPotionsPosX = Ints.tryParse(value).intValue();
					break;

				case "healPotionsPosY":
					this.healPotionsPosY = Ints.tryParse(value).intValue();
					break;

				case "enableToggleSprint":
					this.enableToggleSprint = value.equals("true");
				break;

				case "enableToggleSneak":
					this.enableToggleSneak = value.equals("true");
				break;

				case "enableArmorHud":
					this.enableArmorHud = value.equals("true");
					break;

				case "enablePotionsHud":
					this.enablePotionsHud = value.equals("true");
					break;

				case "enableFullbright":
					this.enableFullbright = value.equals("true");
					break;

				case "armorPosX":
					this.armorPosX = Ints.tryParse(value).intValue();
					break;

				case "armorPosY":
					this.armorPosY = Ints.tryParse(value).intValue();
					break;

				case "enableFastChat":
					this.enableFastChat = value.equals("true");
					break;

				case "fastChatPosX":
					this.fastChatPosX = Ints.tryParse(value).intValue();
					break;

				case "fastChatPosY":
					this.fastChatPosY = Ints.tryParse(value).intValue();
					break;
				case "potionsPosX":
					this.potionsPosX = Ints.tryParse(value).intValue();
					break;

				case "potionsPosY":
					this.potionsPosY = Ints.tryParse(value).intValue();
					break;
				
				case "enableKeystrokes":
					this.enableKeystrokes = value.equals("true");
				break;
				
				case "enableOtherHud":
					this.enableOtherHud = value.equals("true");
				break;
				
				case "enableFPS":
					this.enableFPS = value.equals("true");
				break;
				
				case "enablePing":
					this.enablePing = value.equals("true");
				break;
				
				case "enableCooldowns":
					this.enableCooldowns = value.equals("true");
				break;
				
				case "keystrokePosX":
					this.keystrokePosX = Ints.tryParse(value).intValue();
				break;
				
				case "keystrokePosY":
					this.keystrokePosY = Ints.tryParse(value).intValue();
				break;
				
				case "armorAndPotionsPosX":
					this.armorAndPotionsPosX = Ints.tryParse(value).intValue();
				break;
				
				case "armorAndPotionsPosY":
					this.armorAndPotionsPosY = Ints.tryParse(value).intValue();
				break;
				
				case "toggleSprintPosX":
					this.toggleSprintPosX = Ints.tryParse(value).intValue();
				break;
				
				case "toggleSprintPosY":
					this.toggleSprintPosY = Ints.tryParse(value).intValue();
				break;
				
				case "toggleSneakPosX":
					this.toggleSneakPosX = Ints.tryParse(value).intValue();
				break;
				
				case "toggleSneakPosY":
					this.toggleSneakPosY = Ints.tryParse(value).intValue();
				break;
				
				case "cooldownPosX":
					this.cooldownPosX = Ints.tryParse(value).intValue();
				break;
				
				case "cooldownPosY":
					this.cooldownPosY = Ints.tryParse(value).intValue();
				break;
				
				case "fpsDisplayPosX":
					this.fpsDisplayPosX = Ints.tryParse(value).intValue();
				break;
				
				case "fpsDisplayPosY":
					this.fpsDisplayPosY = Ints.tryParse(value).intValue();
				break;
				
				case "pingPosX":
					this.pingPosX = Ints.tryParse(value).intValue();
				break;
				
				case "pingPosY":
					this.pingPosY = Ints.tryParse(value).intValue();
				break;
				
				case "longViewPosX":
					this.longViewPosX = Ints.tryParse(value).intValue();
				break;
				
				case "longViewPosY":
					this.longViewPosY = Ints.tryParse(value).intValue();
				break;
				
				case "jobExperiencePosX":
					this.jobExperiencePosX = Ints.tryParse(value).intValue();
				break;
				
				case "jobExperiencePosY":
					this.jobExperiencePosY = Ints.tryParse(value).intValue();
				break;
				
				case "scoreboardPosX":
					this.scoreboardPosX = Ints.tryParse(value).intValue();
				break;
				
				case "scoreboardPosY":
					this.scoreboardPosY = Ints.tryParse(value).intValue();
				break;
				
				case "tabPosX":
					this.tabPosX = Ints.tryParse(value).intValue();
				break;
				
				case "tabPosY":
					this.tabPosY = Ints.tryParse(value).intValue();
				break;
				case "viewBoxPosX":
					this.viewBoxPosX = Ints.tryParse(value).intValue();
				break;
				case "viewBoxPosY":
					this.viewBoxPosY = Ints.tryParse(value).intValue();
				break;
				case "firstEmote":
					this.firstEmote = value;
				break;
				
				case "secondEmote":
					this.secondEmote = value;
				break;
				
				case "thirdEmote":
					this.thirdEmote = value;
				break;
				
				case "fourthEmote":
					this.fourthEmote = value;
				break;
			}
		}
	}
	
	public List<String> getValues() {
		List<String> values = Lists.newArrayList();
		values.add("enableClaimNameHud:" + this.enableClaimNameHud);
		values.add("claimNamePosX:" + this.claimNamePosX);
		values.add("claimNamePosY:" + this.claimNamePosY);
		values.add("enableCPS:" + this.enableCPS);
		values.add("enableHealPotionsHud:" + this.enableHealPotionsHud);
		values.add("cpsPosX:" + this.cpsPosX);
		values.add("cpsPosY:" + this.cpsPosY);
		values.add("healPotionsPosX:" + this.healPotionsPosX);
		values.add("healPotionsPosY:" + this.healPotionsPosY);
		values.add("enableToggleSprint:" + this.enableToggleSprint);
		values.add("enableToggleSneak:" + this.enableToggleSneak);
		values.add("enableArmorHud:" + this.enableArmorHud);
		values.add("enablePotionsHud:" + this.enablePotionsHud);

		values.add("enableFullbright:" + this.enableFullbright);

		values.add("armorPosX:" + this.armorPosX);
		values.add("armorPosY:" + this.armorPosY);
		values.add("potionsPosX:" + this.potionsPosX);
		values.add("potionsPosY:" + this.potionsPosY);
		values.add("enableKeystrokes:" + this.enableKeystrokes);
		values.add("enableOtherHud:" + this.enableOtherHud);
		values.add("enableFPS:" + this.enableFPS);
		values.add("enablePing:" + this.enablePing);
		values.add("enableCooldowns:" + this.enableCooldowns);

		values.add("enableFastChat:" + this.enableFastChat);
		values.add("fastChatPosX:" + this.fastChatPosX);
		values.add("fastChatPosY:" + this.fastChatPosY);

		values.add("firstEmote:" + this.firstEmote);
		values.add("secondEmote:" + this.secondEmote);
		values.add("thirdEmote:" + this.thirdEmote);
		values.add("fourthEmote:" + this.fourthEmote);
		
		values.add("keystrokePosX:" + this.keystrokePosX);
		values.add("keystrokePosY:" + this.keystrokePosY);
		values.add("armorAndPotionsPosX:" + this.armorAndPotionsPosX);
		values.add("armorAndPotionsPosY:" + this.armorAndPotionsPosY);
		values.add("toggleSprintPosX:" + this.toggleSprintPosX);
		values.add("toggleSprintPosY:" + this.toggleSprintPosY);
		values.add("toggleSneakPosX:" + this.toggleSneakPosX);
		values.add("toggleSneakPosY:" + this.toggleSneakPosY);
		values.add("cooldownPosX:" + this.cooldownPosX);
		values.add("cooldownPosY:" + this.cooldownPosY);
		values.add("fpsDisplayPosX:" + this.fpsDisplayPosX);
		values.add("fpsDisplayPosY:" + this.fpsDisplayPosY);
		values.add("pingPosX:" + this.pingPosX);
		values.add("pingPosY:" + this.pingPosY);
		values.add("longViewPosX:" + this.longViewPosX);
		values.add("longViewPosY:" + this.longViewPosY);
		values.add("jobExperiencePosX:" + this.jobExperiencePosX);
		values.add("jobExperiencePosY:" + this.jobExperiencePosY);
		values.add("scoreboardPosX:" + this.scoreboardPosX);
		values.add("scoreboardPosY:" + this.scoreboardPosY);
		values.add("tabPosX:" + this.tabPosX);
		values.add("tabPosY:" + this.tabPosY);
		values.add("viewBoxPosX:" + this.viewBoxPosX);
		values.add("viewBoxPosY:" + this.viewBoxPosY);
		return values;
	}
	
}
