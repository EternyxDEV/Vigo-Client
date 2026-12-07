package fr.vigoria.client.casino.types.rps;

import fr.vigoria.client.utils.PacketUtils;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class RpsManager {

	private static @Getter RpsManager instance;
	
	public RpsManager() {
		instance = this;
	}

	public void sendSelectMatchPacket(RpsBet bet) {
		RpsPacket packet = new RpsPacket(bet);
		PacketUtils.sendPacket(packet);
	}
	
	public void sendPlayMatchPacket(RpsPlayType play) {
		RpsPacket packet = new RpsPacket(play);
		PacketUtils.sendPacket(packet);
	}

	public void sendDeleteBetPacket() {
		RpsPacket packet = new RpsPacket(RpsPacketAction.DELETE_BET);
		PacketUtils.sendPacket(packet);
	}

	public void sendCancelMatchPacket() {
		RpsPacket packet = new RpsPacket(RpsPacketAction.CANCEL_MATCH);
		PacketUtils.sendPacket(packet);
	}
}
