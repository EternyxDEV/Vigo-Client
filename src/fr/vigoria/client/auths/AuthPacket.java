package fr.vigoria.client.auths;

import fr.vigoria.client.utils.PacketUtils;
import fr.vigoria.client.utils.Utils;
import net.minecraft.network.INetHandler;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;

import java.io.IOException;

public class AuthPacket extends Packet {

	public AuthPacket() {}
	
	@Override
	public void readPacketData(PacketBuffer reader) throws IOException {
		AuthPacketAction action = PacketUtils.readSafeEnum(AuthPacketAction.class, reader);
		if(action == AuthPacketAction.OPEN) {
			String title = PacketUtils.readString(reader);
			Utils.displayScreen(new GuiAuth(title));
		} else {
			Utils.closeCurrentScreen();
		}
	}

	@Override
	public void writePacketData(PacketBuffer writer) throws IOException {}

	@Override
	public void processPacket(INetHandler listener) {}

}
