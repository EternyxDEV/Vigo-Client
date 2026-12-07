package fr.vigoria.client.battlepass.utils;

import java.util.List;

import com.google.common.collect.Lists;

import fr.vigoria.client.battlepass.object.PlayerChallenge;
import fr.vigoria.client.cosmetics.emoticons.AnimatedEntity;
import lombok.Getter;
import lombok.Setter;
import net.minecraft.client.Minecraft;

@Getter @Setter
public class ClientProfile {

	@Getter public static ClientProfile instance;
	private Minecraft mc;

	// BATTLEPASS
	public List<PlayerChallenge> questArray;
	public String palier, stars;
	public boolean isPremium;
	
	// EMOTICONS
	public List<AnimatedEntity> emoticonsPlayers;

	public ClientProfile() {
		instance = this;
		this.mc = Minecraft.getMinecraft();
		
		this.emoticonsPlayers = Lists.newArrayList();
	}
	
	// EMOTICONS
	public AnimatedEntity getEntity(String playerName) {
		for(AnimatedEntity entities : this.emoticonsPlayers) {
			if(entities.getPlayerName().equals(playerName)) {
				return entities;
			}
		}
		return null;
	}

	public void removeEntity(String playerName) {
		AnimatedEntity entity = null;
		for(AnimatedEntity entities : this.emoticonsPlayers) {
			if(entities.getPlayerName().equals(playerName)) {
				entity = entities;
			}
		}
		if(entity != null) this.emoticonsPlayers.remove(entity);
	}
}
