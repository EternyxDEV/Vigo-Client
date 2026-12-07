package fr.vigoria.client.rankings;

import java.util.List;

import com.google.common.collect.Lists;

import fr.vigoria.client.rankings.datas.RankingFarmer;
import fr.vigoria.client.rankings.datas.RankingFighter;
import fr.vigoria.client.utils.PacketUtils;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class RankingManager {

	private static @Getter RankingManager instance;
	private List<RankingFighter> rankingFighters;
	private List<RankingFarmer> rankingFarmers;
	private RankingPacketAction actions;
	
	public RankingManager() {
		instance = this;
		this.rankingFighters = Lists.newArrayList();
	}
	
	public void sendInformation(RankingPacketAction action) {
		RankingPacket packet = new RankingPacket(action);
		PacketUtils.sendPacket(packet);
	}
}
