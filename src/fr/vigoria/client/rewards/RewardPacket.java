package fr.vigoria.client.rewards;

import java.io.IOException;
import java.util.List;

import com.google.common.collect.Lists;
import fr.vigoria.client.rewards.guis.GuiReward;
import fr.vigoria.client.utils.PacketUtils;
import fr.vigoria.client.utils.Utils;
import net.minecraft.item.ItemStack;
import net.minecraft.network.INetHandler;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;

public class RewardPacket extends Packet {

	private RewardPacketAction action;
	private int day;
	
	public RewardPacket() {}
	
	public RewardPacket(RewardPacketAction action, int day) {
		this.action = action;
		this.day = day;
	}
	
	@Override
	public void readPacketData(PacketBuffer reader) throws IOException {
		RewardPacketAction action = PacketUtils.readSafeEnum(RewardPacketAction.class, reader);
		if(action == RewardPacketAction.OPEN) {
			int currentReward = reader.readInt();
			long nextRewardMillis = reader.readLong();
			RewardProfile profile = new RewardProfile(currentReward, nextRewardMillis);
			RewardManager.getInstance().setProfile(profile);
			List<Reward> rewards = Lists.newArrayList();
			int rewardsCount = reader.readInt();
			for(int count = 0; count < rewardsCount; count++) {
				int day = reader.readInt();
				List<ItemStack> items = Lists.newArrayList();
				int itemsCount = reader.readInt();
				for(int itemCount = 0; itemCount < itemsCount; itemCount++) {
					ItemStack item = reader.readItemStackFromBuffer();
					items.add(item);
				}
				Reward reward = new Reward(day, items);
				rewards.add(reward);
			}
			RewardManager.getInstance().setRewards(rewards);
			Utils.displayScreen(new GuiReward());
		}
	}

	@Override
	public void writePacketData(PacketBuffer writer) throws IOException {
		PacketUtils.writeSafeEnum(this.action, writer);
		if(this.action == RewardPacketAction.CLAIM) {
			writer.writeInt(this.day);
		}
	}

	@Override
	public void processPacket(INetHandler listener) {}
}
