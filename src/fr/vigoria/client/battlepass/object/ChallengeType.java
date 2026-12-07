package fr.vigoria.client.battlepass.object;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import lombok.Getter;
import lombok.Setter;

public class ChallengeType {
	
	@SerializedName("type")
	@Expose
	@Getter @Setter private String type;
	@SerializedName("goalCaption")
	@Expose
	@Getter @Setter private String goalCaption;
	@SerializedName("notif")
	@Expose
	@Getter @Setter private String notif;
	@SerializedName("goal")
	@Expose
	@Getter @Setter private int goal;
	@SerializedName("premium")
	@Expose
	@Getter @Setter private boolean premium;
	@SerializedName("hard")
	@Expose
	@Getter @Setter private boolean hard;
	@SerializedName("daily")
	@Expose
	@Getter @Setter private boolean daily;
	@SerializedName("starsReward")
	@Expose
	@Getter @Setter private int starsReward;
	@SerializedName("week")
	@Expose
	@Getter @Setter private int week;

	public ChallengeType(String type, boolean premium, boolean hard, boolean daily, String goalCaption, String notif, int goal, int starsReward, int weekChallenge) {
		this.type = type;
		this.goalCaption = goalCaption;
		this.notif = notif;
		this.goal = goal;
		this.premium = premium;
		this.hard = hard;
		this.daily = daily;
		this.starsReward = starsReward;
		this.week = weekChallenge;
	}
}