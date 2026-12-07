package fr.vigoria.client.packets;

import java.io.IOException;

import fr.vigoria.client.guis.old.added.GuiPunishCategory;
import fr.vigoria.client.utils.Utils;
import net.minecraft.network.INetHandler;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;

public class PacketClientSanction extends Packet {

	private String player;
	private boolean hasPermission;
	
	@Override
	public void readPacketData(PacketBuffer buffer) throws IOException {
		this.player = buffer.readStringFromBuffer(32767);
		this.hasPermission = buffer.readBoolean();
	}

	@Override
	public void writePacketData(PacketBuffer buffer) throws IOException {
	}

	@Override
	public void processPacket(INetHandler handler) {

		Utils.displayScreen(new GuiPunishCategory(this.player, this.hasPermission));
	}

}
