package fr.vigoria.client.utils;

import java.awt.Color;

import lombok.Getter;

@Getter
public enum Colors {

	GRAY(new Color(48,48,48), new Color(27,26,26)), 
	ORANGE(new Color(255,176,60), new Color(192,110,31)),
	BLUE(new Color(0,166,255), new Color(0, 79, 152)),
	WHITE(new Color(254, 254, 254), new Color(207,186,165)), 
	RED(new Color(212, 58, 68), new Color(199, 66, 75)),
	BLACK(new Color(48,48,48), new Color(27,26,26)),
	PINK(new Color(142, 68, 173), new Color(155, 89, 182)),

	LIGHT_GRAY(new Color(204,209,217), new Color(170,178,189)),
	GREEN(new Color(53, 213, 0), new Color(31, 178, 0)),
	DARK_GREEN(new Color(64, 160, 92), new Color(42, 77, 63)),
	LIGHT_GREEN(new Color(179, 198, 15), new Color(121, 152, 14));
	
	private int lightValue, darkValue;
	
	Colors(Color lightValue, Color darkValue) {
		this.lightValue = lightValue.getRGB();
		this.darkValue = darkValue.getRGB();
	}
	
	public int getLightValue() {
		return lightValue;
	}

	public int getDarkValue() {
		return darkValue;
	}
}
