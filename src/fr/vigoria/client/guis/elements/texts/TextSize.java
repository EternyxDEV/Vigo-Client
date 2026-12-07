package fr.vigoria.client.guis.elements.texts;

import lombok.Getter;

@Getter
public enum TextSize {

	DEMI_DEFAULT(0.9F),
	DEFAULT(1.0F),

	DEMI_LARGE(1.3F),
	LARGE(1.5F),
	EXTRA_LARGE(2.0F),
	EXTANDED_LARGE(3.0F),
	ULTRA_LARGE(5.0F),

	SMALL(0.8F),
	DEMI_SMALL(0.7F),
	EXTRA_SMALL(0.5F),
	ULTRA_SMALL(0.3F),
	;

	private float size;
	
	TextSize(float size) {
		this.size = size;
	}
}
