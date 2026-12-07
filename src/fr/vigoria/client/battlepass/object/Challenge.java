package fr.vigoria.client.battlepass.object;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class Challenge {

	@SerializedName("questType")
	@Expose
	private ChallengeType questType;

	public Challenge(ChallengeType questType) {
		this.questType = questType;
	}
}
