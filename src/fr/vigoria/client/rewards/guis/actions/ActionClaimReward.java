package fr.vigoria.client.rewards.guis.actions;

import fr.vigoria.client.guis.elements.actions.Action;
import fr.vigoria.client.rewards.RewardManager;
import fr.vigoria.client.utils.Utils;

public class ActionClaimReward implements Action {

	private final int day;
	
	public ActionClaimReward(int day) {
		this.day = day;
	}
	
	@Override
	public void execute() {
		RewardManager.getInstance().sendClaimRewardPacket(day);
		Utils.closeCurrentScreen();
	}
}
