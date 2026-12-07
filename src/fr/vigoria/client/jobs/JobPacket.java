package fr.vigoria.client.jobs;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import fr.vigoria.client.utils.PacketUtils;
import fr.vigoria.client.utils.Utils;
import net.minecraft.item.ItemStack;
import net.minecraft.network.INetHandler;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;

import java.io.IOException;
import java.util.List;
import java.util.Map;

public class JobPacket extends Packet {

	public JobPacket() {}
	
	@Override
	public void readPacketData(PacketBuffer reader) throws IOException {
		JobPacketAction action = PacketUtils.readSafeEnum(JobPacketAction.class, reader);
		if(action == JobPacketAction.OPEN_GUI) {
			List<Job> jobs = Lists.newArrayList();
			int jobsCount = reader.readInt();
			for(int count = 0; count < jobsCount; count++) {
				JobType type = PacketUtils.readSafeEnum(JobType.class, reader);
				int currentLevel = reader.readInt();
				double experience = reader.readDouble();
				double neededExperience = reader.readDouble();

				int levelsCount = reader.readInt();
				Map<Integer, JobLevel> levels = Maps.newHashMap();
				for(int i = 0; i < levelsCount; i++) {
					int level = reader.readInt();
					int levelNeededExperience = reader.readInt();
					List<ItemStack> rewards = Lists.newArrayList();
					int currentRewardsCount = reader.readInt();
					for(int rewardsCount = 0; rewardsCount < currentRewardsCount; rewardsCount++) {
						ItemStack reward = reader.readItemStackFromBuffer();
						rewards.add(reward);
					}
					List<ItemStack> lockedCrafts = Lists.newArrayList();
					int currentLockedCraftsCount = reader.readInt();
					for(int craftsCount = 0; craftsCount < currentLockedCraftsCount; craftsCount++) {
						ItemStack lockedCraft = reader.readItemStackFromBuffer();
						lockedCrafts.add(lockedCraft);
					}
					JobLevel jobLevel = new JobLevel(level, levelNeededExperience, rewards, lockedCrafts);
					levels.put(level, jobLevel);
				}
				Job job = new Job(type, currentLevel, experience, neededExperience, levels);
				jobs.add(job);
			}
			Utils.displayScreen(new GuiJobs(jobs));
		} else if(action == JobPacketAction.DISPLAY_EXPERIENCE_EARNED) {
			JobType type = PacketUtils.readSafeEnum(JobType.class, reader);
			double experience = reader.readDouble();
			int currentLevel = reader.readInt();
			int currentExperience = reader.readInt();
			int neededExperience = reader.readInt();
			JobManager.getInstance().setLatestExperience(new JobExperience(type, (int) experience,
					currentLevel, currentExperience, neededExperience));
		}
	}

	@Override
	public void writePacketData(PacketBuffer writer) throws IOException {}

	@Override
	public void processPacket(INetHandler listener) {}

	public enum JobPacketAction {
		OPEN_GUI,
		DISPLAY_EXPERIENCE_EARNED
		;
	}

}
