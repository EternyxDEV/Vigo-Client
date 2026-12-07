package fr.vigoria.client.cosmetics.profile;

import java.util.List;

import com.google.common.collect.Lists;

import fr.vigoria.client.cosmetics.cosmetics.CosmeticType;
import lombok.Getter;

public class CosmeticsManager {

	@Getter private static CosmeticsManager instance;
	@Getter private List<CosmeticProfile> profiles;

	public CosmeticsManager() {
		instance = this;
		profiles = Lists.newArrayList();
	}
	
	public boolean hasCosmetic(CosmeticProfile profile, CosmeticType type) {
		if (profile.getHead() == type || profile.getWings() == type || profile.getEmote() == type) {
			return true;
		}
		return false;
	}

	public CosmeticProfile getProfileByName(String name) {
		for (CosmeticProfile profile : this.profiles) {
			if (profile.getName().equalsIgnoreCase(name)) {
				return profile;
			}
		}
		return null;
	}
	
}
