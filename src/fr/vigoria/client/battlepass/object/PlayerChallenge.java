package fr.vigoria.client.battlepass.object;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import lombok.Getter;
import lombok.Setter;

public class PlayerChallenge {

	@SerializedName("playerName")
	@Expose
	@Getter private String playerName;
	@SerializedName("quest")
	@Expose
	@Getter private Challenge quest;
	@SerializedName("progress")
	@Expose
	@Getter @Setter private int progress;
	@SerializedName("successNumber")
	@Expose
	@Getter @Setter private int successNumber;

	public PlayerChallenge(String playerName, Challenge quest, int progress, int successNumber) {
		this.playerName = playerName;
		this.quest = quest;
		this.progress = progress;
		this.successNumber = successNumber;
	}
}
