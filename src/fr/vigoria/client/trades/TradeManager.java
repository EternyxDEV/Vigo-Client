package fr.vigoria.client.trades;

import fr.vigoria.client.utils.PacketUtils;
import lombok.Getter;
import lombok.Setter;

@Getter
public class TradeManager {

	private static @Getter TradeManager instance;
	private @Setter Trade trade;
	
	public TradeManager() {
		instance = this;
	}
	
	public void sendMoneyPacket(double money) {
		TradePacket packet = new TradePacket(money);
		PacketUtils.sendPacket(packet);
	}
	
	public void sendCreditsPacket(int credits) {
		TradePacket packet = new TradePacket(TradePacketAction.CREDITS, credits);
		PacketUtils.sendPacket(packet);
	}
	
	public void sendCancelPacket() {
		TradePacket packet = new TradePacket(TradePacketAction.CLOSE);
		PacketUtils.sendPacket(packet);
	}
	
	public void sendReadyPacket() {
		TradePacket packet = new TradePacket(TradePacketAction.READY);
		PacketUtils.sendPacket(packet);
	}
	
	public void sendSelectPacket(int index) {
		TradePacket packet = new TradePacket(TradePacketAction.SELECT, index);
		PacketUtils.sendPacket(packet);
	}
}
