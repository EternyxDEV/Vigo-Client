package fr.vigoria.client.rankings;

import java.io.IOException;
import java.util.List;

import com.google.common.collect.Lists;

import fr.vigoria.client.rankings.datas.RankingFarmer;
import fr.vigoria.client.rankings.datas.RankingFighter;
import fr.vigoria.client.utils.PacketUtils;
import fr.vigoria.client.utils.Utils;
import net.minecraft.network.INetHandler;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;

public class RankingPacket extends Packet {

	private final RankingManager rankingManager = RankingManager.getInstance();
	private RankingPacketAction action;
	
	public RankingPacket() {}
	
	public RankingPacket(RankingPacketAction action) {
		this.action = action;
	}
	
	@Override
	public void readPacketData(PacketBuffer reader) throws IOException {
		RankingPacketAction action = PacketUtils.readSafeEnum(RankingPacketAction.class, reader);
		if(action == RankingPacketAction.OPEN) {
			Utils.displayScreen(new GuiRanking());
		}
		if(action == RankingPacketAction.OPEN_FIGHTER) {
			List<RankingFighter> fighters = Lists.newArrayList();
			int size = reader.readInt();
			for(int count = 0; count < size; count++) {
				RankingFighter data = this.readRankingFighter(reader);
				fighters.add(data);
			}
			this.rankingManager.setRankingFighters(fighters);
		}
		if(action == RankingPacketAction.OPEN_FARMER) {
			List<RankingFarmer> farmers = Lists.newArrayList();
			int size = reader.readInt();
			for(int count = 0; count < size; count++) {
				RankingFarmer data = this.readRankingFarmer(reader);
				farmers.add(data);
			}
			this.rankingManager.setRankingFarmers(farmers);
		}
		this.rankingManager.setActions(action);
	}

	@Override
	public void writePacketData(PacketBuffer writer) throws IOException {
		PacketUtils.writeSafeEnum(this.action, writer);
	}
	
	@Override
	public void processPacket(INetHandler listener) {}
	
	public RankingFighter readRankingFighter(PacketBuffer reader) throws IOException {
		RankingFighter fighter = RankingFighter.builder()
				.badge(PacketUtils.readSafeEnum(RankingBadge.class, reader))
				.tagName(PacketUtils.readString(reader))
				.allPoints(reader.readInt())
				.duelPtsWin(reader.readInt())
				.duelPtsLost(reader.readInt())
				.powerPts(reader.readInt())
				.killsPts(reader.readInt())
				.deathsPts(reader.readInt())
				.kothWinPts(reader.readInt())
				.totemWinPts(reader.readInt())
				.boardingWinPts(reader.readInt())
				.mayasKilledPts(reader.readInt())
				.skeletonKilledPts(reader.readInt())
				.pirateKilledPts(reader.readInt())
				.scorpionKilledPts(reader.readInt())
				.mobsKilledPts(reader.readInt())
				.moneyPts(reader.readInt())
				.build();
		return fighter;
	}
	
	public RankingFarmer readRankingFarmer(PacketBuffer reader) throws IOException {
		RankingFarmer farmer = RankingFarmer.builder()
				.badge(PacketUtils.readSafeEnum(RankingBadge.class, reader))
				.tagName(PacketUtils.readString(reader))
				.allPoints(reader.readInt())
				.powerPts(reader.readInt())
				.killsPts(reader.readInt())
				.deathsPts(reader.readInt())
				.kothWinPts(reader.readInt())
				.totemWinPts(reader.readInt())
				.boardingWinPts(reader.readInt())
				.mayasKilledPts(reader.readInt())
				.skeletonKilledPts(reader.readInt())
				.pirateKilledPts(reader.readInt())
				.scorpionKilledPts(reader.readInt())
				.mobsKilledPts(reader.readInt())
				.blockPlacedPts(reader.readInt())
				.carrotsBreakPts(reader.readInt())
				.potatoesBreakPts(reader.readInt())
				.pumpkinBreakPts(reader.readInt())
				.netherwartBreakPts(reader.readInt())
				.melonBreakPts(reader.readInt())
				.orangeBreakPts(reader.readInt())
				.grapeBreakPts(reader.readInt())
				.strawberryBreakPts(reader.readInt())
				.strawberryAncestralBreakPts(reader.readInt())
				.currantBreakPts(reader.readInt())
				.currantAncestralBreakPts(reader.readInt())
				.moneyPts(reader.readInt())
				.build();
		return farmer;
	}
}
