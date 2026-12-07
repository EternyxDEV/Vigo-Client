package fr.vigoria.client.battlepass.types;

import lombok.Getter;

@Getter
public enum RewardType {

	TITLE(1, "Titre", "§7"),
	AURA(2, "Aura", "§d"),
	COSTUME(3, "Costume", "§6"),
	ARGENT(4, "Argent", "§5"),
	XP(5, "XP", "§b"),
	ITEM(6, "Item", "§f"),
	KIT(7, "Kit", "§2"),
	PET(8, "Famillier", "§a"),
	;

	public @Getter int value;
	public @Getter String categoryName, categoryColor;

	private RewardType(int value, String categoryName, String categoryColor) {
		this.value = value;
		this.categoryName = categoryName;
		this.categoryColor = categoryColor;

	}

	public static RewardType getRewardTypeByName(String name) {
		for(RewardType rewards : RewardType.values()) {
			if(rewards.getCategoryName().equalsIgnoreCase(name)) {
				return rewards;
			}
		}
		return null;
	}
}
