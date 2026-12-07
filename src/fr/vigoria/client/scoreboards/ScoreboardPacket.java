package fr.vigoria.client.scoreboards;

import com.google.common.collect.Lists;
import fr.vigoria.client.utils.PacketUtils;
import net.minecraft.network.INetHandler;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;

import java.io.IOException;
import java.util.List;

public class ScoreboardPacket extends Packet {

	@Override
	public void readPacketData(PacketBuffer reader) throws IOException {
		ScoreboardPacketAction action = PacketUtils.readSafeEnum(ScoreboardPacketAction.class, reader);
		ScoreboardType type = PacketUtils.readSafeEnum(ScoreboardType.class, reader);
		if(action == ScoreboardPacketAction.CREATE) {
			long startingMillis = reader.readLong();
			List<String> lines = Lists.newArrayList();
			int linesCount = reader.readInt();
			for(int count = 0; count < linesCount; count++) {
				String line = PacketUtils.readString(reader);
				lines.add(line);
			}
			Scoreboard scoreboard = new Scoreboard(type, startingMillis, lines);
			ScoreboardManager.getInstance().addScoreboard(scoreboard);
		} else if(action == ScoreboardPacketAction.UPDATE) {
			List<String> lines = Lists.newArrayList();
			int linesCount = reader.readInt();
			for(int count = 0; count < linesCount; count++) {
				String line = PacketUtils.readString(reader);
				lines.add(line);
			}
			Scoreboard scoreboard = ScoreboardManager.getInstance().getScoreboard(type);
			if(scoreboard != null) {
				scoreboard.update(lines);
			} else {
				scoreboard = new Scoreboard(type, 0L, lines);
				scoreboard.setStatus(ScoreboardStatus.STARTED);
				ScoreboardManager.getInstance().addScoreboard(scoreboard);
			}
		} else {
			ScoreboardManager.getInstance().clearScoreboards(type);
		}
	}

	@Override
	public void writePacketData(PacketBuffer writer) throws IOException {}

	@Override
	public void processPacket(INetHandler listener) {}
}
