package fr.vigoria.client.battlepass.types;

import java.awt.Color;

import fr.vigoria.client.battlepass.utils.ColorsReferency;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter @AllArgsConstructor
public enum BattleRarety {
	
	NULL(10000, "", "", new Color(204, 209, 217, 50).getRGB(), new Color(204, 209, 217, 50).getRGB(), ColorsReferency.WHITE.getMin()), 
	
	DEFAULT(0, "Commun", "§7", new Color(127, 140, 141, 200).getRGB(), new Color(91, 94, 94, 200).getRGB(), ColorsReferency.LIGHT_GRAY.getMin()),
	RARE(1, "Rare", "§e", new Color(74, 137, 220, 200).getRGB(), new Color(59, 175, 218, 200).getRGB(), ColorsReferency.LIGHT_BLUE.getMin()),
	EPIC(2, "Epique", "§5",  new Color(155, 89, 182, 200).getRGB(), new Color(46, 38, 48, 200).getRGB(), ColorsReferency.PURPLE.getMin()),
	LEGENDARY(3, "Légendaire", "§6", new Color(252, 110, 81, 200).getRGB(), new Color(244, 208, 63, 200).getRGB(), new Color(235, 140, 84).getRGB()),
	;

	@Getter public int value;
	@Getter public String raretyName, raretyColor;
	@Getter private int colors, hoveredColor, contourColors;
	
	public static BattleRarety getRaretyTypeByName(String name) {
		for(BattleRarety raretys : BattleRarety.values()) {
			if(raretys.getRaretyName().equalsIgnoreCase(name)) {
				return raretys;
			}
		}
		return null;
	}
}
