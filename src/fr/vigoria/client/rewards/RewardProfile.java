package fr.vigoria.client.rewards;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class RewardProfile {
	
	private int currentReward;
	private long nextRewardMillis;
	
	public RewardProfile(int currentReward, long nextRewardMillis) {
		this.currentReward = currentReward;
		this.nextRewardMillis = nextRewardMillis;
	}
	
	public boolean hasClaimReward(int day) {
		return this.currentReward > day;
	}
	
	public long getRemaining() {
		return this.nextRewardMillis - System.currentTimeMillis();
	}
	
	public boolean canClaimReward() {
		return this.getRemaining() > 0L;
	}
	
	public boolean isCurrentReward(int day) {
		return this.currentReward != day;
	}
}
