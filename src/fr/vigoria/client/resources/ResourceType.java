package fr.vigoria.client.resources;

import lombok.Getter;

@Getter
public enum ResourceType {

	GUIS("textures/vigoria/guis/"),
	BLOCKS("textures/vigoria/blocks/"),
	BLOCKS_MODELS("textures/vigoria/blocks/models/", ".obj"),
	BATTLEPASS("textures/vigoria/battlepass/"),
	EMOTES("textures/vigoria/emoticons/"),
	ENTITIES("textures/vigoria/entities/"),
	;

	private final String path;
	private final String fileExtension;

	ResourceType(String path) {
		this(path, ".png");
	}

	ResourceType(String path, String fileExtension) {
		this.path = path;
		this.fileExtension = fileExtension;
	}
}