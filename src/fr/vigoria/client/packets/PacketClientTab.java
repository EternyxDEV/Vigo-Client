package fr.vigoria.client.packets;

import java.io.IOException;

import fr.vigoria.client.utils.TabInfo;
import net.minecraft.network.INetHandler;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;

public class PacketClientTab extends Packet {
	
	private String rank;
	private double money;

	@Override
	public void readPacketData(PacketBuffer reader) throws IOException {
		
		this.rank = reader.readStringFromBuffer(32767);
		this.money = reader.readDouble();
	}

	@Override
	public void writePacketData(PacketBuffer reader) throws IOException {
		
	}

	@Override
	public void processPacket(INetHandler handler) {
		TabInfo.getInstance().setInformations(this.rank, this.money);

	}

}
