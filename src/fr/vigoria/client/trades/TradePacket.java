package fr.vigoria.client.trades;

import com.google.common.collect.Lists;
import fr.vigoria.client.trades.guis.GuiTrade;
import fr.vigoria.client.utils.PacketUtils;
import fr.vigoria.client.utils.Utils;
import net.minecraft.network.INetHandler;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;

import java.io.IOException;
import java.util.List;

public class TradePacket extends Packet {

	private final TradeManager tradeManager = TradeManager.getInstance();
	private TradePacketAction action;
	private int value;
	private double money;
	
	public TradePacket() {}
	
	public TradePacket(TradePacketAction action, int value) {
		this(action);
		this.value = value;
	}
	
	public TradePacket(double money) {
		this(TradePacketAction.MONEY);
		this.money = money;
	}
	
	public TradePacket(TradePacketAction action) {
		this.action = action;
	}
	
	@Override
	public void readPacketData(PacketBuffer reader) throws IOException {
		TradePacketAction action = PacketUtils.readSafeEnum(TradePacketAction.class, reader);
		if(action == TradePacketAction.OPEN || action == TradePacketAction.UPDATE) {
			List<TradePlayer> participants = Lists.newArrayList();
			int participantsCount = reader.readInt();
			for(int count = 0; count < participantsCount; count++) {
				TradePlayer participant = new TradePlayer();
				participant.readDatas(reader);
				participants.add(participant);
			}
			Trade trade = new Trade(participants);
			if(trade.isReady()) {
				trade.startTimer();
			}
			this.tradeManager.setTrade(trade);
			if(action == TradePacketAction.OPEN) {
				Utils.displayScreen(new GuiTrade());
			}
		} else if(action == TradePacketAction.CLOSE) {
			Utils.closeCurrentScreen();
		}
	}

	@Override
	public void writePacketData(PacketBuffer writer) throws IOException {
		PacketUtils.writeSafeEnum(this.action, writer);
		if(action == TradePacketAction.SELECT || action == TradePacketAction.CREDITS) {
			writer.writeInt(this.value);
		} else if(action == TradePacketAction.MONEY) {
			writer.writeDouble(this.money);
		}
	}

	@Override
	public void processPacket(INetHandler listener) {}
}
