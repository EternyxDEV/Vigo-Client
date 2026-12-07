package fr.vigoria.client.modules.types;

import java.util.concurrent.TimeUnit;

import fr.vigoria.client.guis.elements.texts.ElementText;
import fr.vigoria.client.guis.elements.texts.TextSize;
import fr.vigoria.client.icons.RankPrefixIcons;
import fr.vigoria.client.modules.Module;
import fr.vigoria.client.modules.types.pings.ModulePing;
import fr.vigoria.client.profiles.Profile;
import fr.vigoria.client.profiles.ProfileManager;
import fr.vigoria.client.resources.Resource;
import fr.vigoria.client.utils.Colors;
import fr.vigoria.client.utils.Utils;

public class ModuleTab extends Module {

	private final ProfileManager profileManager = ProfileManager.getInstance();
	private long nextPacketRequestMillis;
	
	public ModuleTab(int width, int height) {
		super("Informations", width, height, 255, 200);
	}
	
	@Override
	public boolean canDisplay() {
		return Utils.minecraft.gameSettings.keyBindPlayerList.getIsKeyPressed() && (!Utils.minecraft.isIntegratedServerRunning() || Utils.minecraft.thePlayer.sendQueue.playerInfoList.size() > 0);
	}

	@Override
	public void display(int width, int height, boolean edit) {
		Profile profile = this.profileManager.getProfile();
		this.requestUpdate();
		
		int splitWidth = this.getPosX();
		int splitHeight = this.getPosY();
		
		boolean isFactionTab = true;
		String currentServer = profile.getCurrentServer();
		if(!currentServer.equalsIgnoreCase("Faction")) {
			isFactionTab = false;
		}
		
		int widthModifierIcon = isFactionTab ? 250 : 250;
		Resource resource = isFactionTab ? Resource.BACKGROUND_INFORMATIONS : Resource.BACKGROUND_INFORMATIONS_OTHER;
		Utils.displayIcon(Colors.WHITE.getLightValue(), resource, splitWidth, splitHeight, widthModifierIcon, 202);
		
		int widthModifierEntity = splitWidth + (isFactionTab ? 67 : 135);
		int heightModifierEntity = splitHeight + (isFactionTab ? 145 : 130);
		Utils.renderLivingEntity(widthModifierEntity, heightModifierEntity, isFactionTab ? 35 : 35, Utils.minecraft.thePlayer);
		
		if(isFactionTab) {
			String rankBadge = RankPrefixIcons.getCode(profile.getRank());
			String rankValue = rankBadge.isEmpty() ? "&a" + profile.getRank() : rankBadge;
			ElementText rank = new ElementText(rankValue, splitWidth + 141 - (int)((Utils.getStringWidth(rankValue) / 2) * 0.8f), splitHeight + 82);
			rank.setSize(TextSize.SMALL);
			rank.display();
			
			String factionValue = "&a" + profile.getFaction();
			ElementText faction = new ElementText(factionValue, splitWidth + 205 - (int)((Utils.getStringWidth(factionValue) / 2) * 0.8f), splitHeight + 82);
			faction.setSize(TextSize.SMALL);
			faction.display();
			
			String balanceValue = "&e" + Utils.formattingMoney(profile.getMoney()) + "$";
			ElementText balance = new ElementText(balanceValue, splitWidth + 142 - (int)((Utils.getStringWidth(balanceValue) / 2) * 0.8f), splitHeight + 112);
			balance.setSize(TextSize.SMALL);
			balance.display();
			
			String pingValue = "&e" + ModulePing.getInstance().getPing() + " &eMs";
			ElementText ping = new ElementText(pingValue, splitWidth + 205 - (int)((Utils.getStringWidth(pingValue) / 2) * 0.8f), splitHeight + 112);
			ping.setSize(TextSize.SMALL);
			ping.display();
		}
		
		int widthModifierOnline = splitWidth + (isFactionTab ? 173 : 135);
		int heightModifierOnline = splitHeight + (isFactionTab ? 140 : 153);
		String onlineValue = "&b" + profile.getOnline();
		ElementText online = new ElementText(onlineValue, widthModifierOnline - (Utils.getStringWidth(onlineValue) / 2), heightModifierOnline);
		online.display();
	}
	
	private void requestUpdate() {
		boolean update = (this.nextPacketRequestMillis - System.currentTimeMillis()) <= 0L;
		if (update) {
			this.nextPacketRequestMillis = System.currentTimeMillis() + TimeUnit.SECONDS.toMillis(15);
			this.profileManager.sendUpdatePacket();
		}
	}

	@Override
	public void save() {
		this.getConfig().setTabPosX(this.getPosX());
		this.getConfig().setTabPosY(this.getPosY());
	}

	@Override
	public boolean canMove() {
		return true;
	}
}
