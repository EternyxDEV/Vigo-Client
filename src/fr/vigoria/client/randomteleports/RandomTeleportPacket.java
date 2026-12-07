package fr.vigoria.client.randomteleports;

import java.io.IOException;

import fr.vigoria.client.utils.PacketUtils;
import fr.vigoria.client.utils.Utils;
import net.minecraft.network.INetHandler;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;

public class RandomTeleportPacket extends Packet {
	
	private RandomTeleportPacketAction action;
	
	public RandomTeleportPacket() {}
	
	public RandomTeleportPacket(RandomTeleportPacketAction action) {
		this.action = action;
	}
	
	@Override
	public void readPacketData(PacketBuffer reader) throws IOException {
		RandomTeleportPacketAction action = PacketUtils.readSafeEnum(RandomTeleportPacketAction.class, reader);
		if(action == RandomTeleportPacketAction.OPEN) {
			Utils.displayScreen(new GuiRandomTeleport());
		}
	}
	
	@Override
	public void writePacketData(PacketBuffer writer) throws IOException {
		PacketUtils.writeSafeEnum(this.action, writer);
	}
	
	@Override
	public void processPacket(INetHandler listener) {}

}
