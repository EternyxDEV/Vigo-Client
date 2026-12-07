package fr.vigoria.client.cosmetics.profile;

import java.util.List;

import com.google.common.collect.Lists;

import fr.vigoria.client.cosmetics.cosmetics.CosmeticType;
import lombok.Data;

@Data
public class CosmeticProfile {

	private String name;
	private CosmeticType head, wings, emote;
	private List<CosmeticType> cosmetics;

	public CosmeticProfile(String playerName) {
		this.name = playerName;
		this.cosmetics = Lists.newArrayList();
	}

	//TODO Cosmetics
	public boolean isEquipped(CosmeticType type) {
		if (this.getHead() != null || this.getWings() != null) {
			if(this.getHead() == type || this.getWings() == type) {
				return true;
			}
		}
		return false;
	}

	public boolean hasCosmetic(CosmeticType type) {
		for(CosmeticType cosmeticType : this.cosmetics) {
			if(cosmeticType == type) {
				return true;
			}
		}
		return false;
	}
	
	public boolean isUnlocked(CosmeticType type) {
		for(CosmeticType cosmeticType : this.cosmetics) {
			if(cosmeticType == type) {
				return true;
			}
		}
		return false;
	}

	public CosmeticType getUnlockedCosmetics(CosmeticType type) {
		for(CosmeticType cosmeticType : this.cosmetics) {
			if(cosmeticType == type) {
				return cosmeticType;
			}
		}
		return null;
	}
}
