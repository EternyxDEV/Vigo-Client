package fr.vigoria.client.casino.types.rps;

import java.io.IOException;
import java.util.List;
import com.google.common.collect.Lists;
import fr.vigoria.client.casino.types.rps.guis.GuiRps;
import fr.vigoria.client.casino.types.rps.guis.GuiRpsMatchs;
import fr.vigoria.client.utils.PacketUtils;
import fr.vigoria.client.utils.Utils;
import net.minecraft.item.ItemStack;
import net.minecraft.network.INetHandler;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;

public class RpsPacket extends Packet {

	private RpsPacketAction action;
	private RpsBet bet;
	private RpsPlayType play;
	
	public RpsPacket() {}

	public RpsPacket(RpsPacketAction action) {
		this.action = action;
	}
	
	
	public RpsPacket(RpsBet bet) {
		this(RpsPacketAction.SELECT_MATCH);
		this.bet = bet;
	}
	
	public RpsPacket(RpsPlayType play) {
		this(RpsPacketAction.PLAY_MATCH);
		this.play = play;
	}
	
	@Override
	public void readPacketData(PacketBuffer reader) throws IOException {
		RpsPacketAction action = PacketUtils.readSafeEnum(RpsPacketAction.class, reader);
		if(action == RpsPacketAction.OPEN) {
			List<RpsBet> bets = Lists.newArrayList();
			int betsCount = reader.readInt();
			for(int count = 0; count < betsCount; count++) {
				bets.add(RpsBet.fromBuffer(reader));
			}
			Utils.displayScreen(new GuiRpsMatchs(bets));
		} else if(action == RpsPacketAction.SELECT_MATCH) {
			List<RpsParticipant> participants = Lists.newArrayList();
			int participantsCount = reader.readInt();
			for(int count = 0; count < participantsCount; count++) {
				String name = PacketUtils.readString(reader);
				RpsParticipant participant = new RpsParticipant(name);
				participants.add(participant);
			}
			ItemStack item = reader.readItemStackFromBuffer();
			RpsMatch match = new RpsMatch(participants, item);
			Utils.displayScreen(new GuiRps(match));
		} else if(action == RpsPacketAction.PLAY_MATCH) {
			if(!(Utils.minecraft.currentScreen instanceof GuiRps)) {
				return;
			}
			GuiRps guiRps = (GuiRps) Utils.minecraft.currentScreen;
			RpsMatch match = guiRps.getMatch();
			int participantsCount = reader.readInt();
			for(int count = 0; count < participantsCount; count++) {
				String name = PacketUtils.readString(reader);
				RpsPlayType play = PacketUtils.readSafeEnum(RpsPlayType.class, reader);
				int points = reader.readInt();
				RpsParticipant participant = new RpsParticipant(name, play, points);
				if(match != null) {
					RpsParticipant current = match.foundParticipant(participant);
					current.update(participant);
					match.startCooldown();
				}
			}
			String message = PacketUtils.readString(reader);
			if(match != null) {
				match.setMessage(message);
				match.startCooldown();
			}
		} else if(action == RpsPacketAction.CANCEL_MATCH) {
			if(Utils.minecraft.currentScreen == null) {
				return;
			}
			if(!(Utils.minecraft.currentScreen instanceof GuiRps)) {
				return;
			}
			Utils.closeCurrentScreen();
		}
	}

	@Override
	public void writePacketData(PacketBuffer writer) throws IOException {
		PacketUtils.writeSafeEnum(this.action, writer);
		if(this.action == RpsPacketAction.SELECT_MATCH) {
			writer.writeStringToBuffer(this.bet.getUniqueId());
		} else if(this.action == RpsPacketAction.PLAY_MATCH) {
			PacketUtils.writeSafeEnum(this.play, writer);
		}
	}

	@Override
	public void processPacket(INetHandler listener) {}
}
