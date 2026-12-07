package fr.vigoria.client.rewards;

import java.util.List;
import com.google.common.collect.Lists;
import fr.vigoria.client.utils.PacketUtils;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class RewardManager {

	private static @Getter RewardManager instance;
	private @Setter List<Reward> rewards;
	private RewardProfile profile;
	
	public RewardManager() {
		instance = this;
		this.rewards = Lists.newArrayList();
	}
	
	public void sendClaimRewardPacket(int day) {
		RewardPacket packet = new RewardPacket(RewardPacketAction.CLAIM, day);
		PacketUtils.sendPacket(packet);
	}
}
