package fr.vigoria.client.scoreboards;

import lombok.Getter;

@Getter
public enum ScoreboardType {

	KOTH("Koth"),
	TOTEM("Totem"),
	BOARDING("&c&lABORDAGE"),
	FARM("Farm")
	;

	private final String name;

	ScoreboardType(String name) {
		this.name = name;
	}
}
