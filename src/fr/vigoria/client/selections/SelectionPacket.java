package fr.vigoria.client.selections;

import fr.vigoria.client.utils.PacketUtils;
import fr.vigoria.client.utils.Utils;
import net.minecraft.network.INetHandler;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;

import java.io.IOException;

public class SelectionPacket extends Packet {

	private SelectionPacketAction action;
	private String server;

	public SelectionPacket() {}

	public SelectionPacket(SelectionPacketAction action, String server) {
		this.action = action;
		this.server = server;
	}
	
	@Override
	public void readPacketData(PacketBuffer reader) throws IOException {
		SelectionPacketAction action = PacketUtils.readSafeEnum(SelectionPacketAction.class, reader);
		if(action == SelectionPacketAction.OPEN) {
			Utils.displayScreen(new GuiSelection());
		}
	}
	
	@Override
	public void writePacketData(PacketBuffer writer) throws IOException {
		PacketUtils.writeSafeEnum(this.action, writer);
		if(this.action == SelectionPacketAction.CONNECT) {
			writer.writeStringToBuffer(this.server);
		}
	}
	
	@Override
	public void processPacket(INetHandler listener) {}
}
