package fr.vigoria.client.profiles;

import java.io.IOException;

import fr.vigoria.client.utils.PacketUtils;
import net.minecraft.network.INetHandler;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;

public class ProfilePacket extends Packet {

	private ProfileManager profileManager = ProfileManager.getInstance();
	private ProfilePacketAction action;
	
	public ProfilePacket() {}
	
	public ProfilePacket(ProfilePacketAction action) {
		this.action = action;
	}
	
	@Override
	public void readPacketData(PacketBuffer reader) throws IOException {
		if(reader.isReadable()) {
			ProfilePacketAction action = PacketUtils.readSafeEnum(ProfilePacketAction.class, reader);
			if(action == ProfilePacketAction.UPDATE) {
				String currentServer = PacketUtils.readString(reader);
				if(currentServer.equalsIgnoreCase("Faction")) {
					String faction = PacketUtils.readString(reader);
					String rank = PacketUtils.readString(reader);
					double balance = reader.readDouble();
					int onlinePlayers = reader.readInt();
					int mailboxItems = reader.isReadable() ? reader.readInt() : 0;
					Profile profile = new Profile(rank, faction, currentServer, balance, onlinePlayers, mailboxItems);
					this.profileManager.setProfile(profile);
				} else {
					int onlinePlayers = reader.readInt();
					Profile profile = this.profileManager.getProfile();
					profile.setOnlineInformations(currentServer, onlinePlayers);
				}
			}
		}
	}

	@Override
	public void writePacketData(PacketBuffer writer) throws IOException {
		PacketUtils.writeSafeEnum(this.action, writer);
	}

	@Override
	public void processPacket(INetHandler listener) {}
}
