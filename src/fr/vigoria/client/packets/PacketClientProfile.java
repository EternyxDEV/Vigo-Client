package fr.vigoria.client.packets;

import java.io.IOException;

import fr.vigoria.client.guis.old.added.GuiProfile;
import fr.vigoria.client.utils.ProfileInfo;
import fr.vigoria.client.utils.Utils;
import net.minecraft.network.INetHandler;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;

public class PacketClientProfile extends Packet {

	private String player;
	private double money;
	private int kills;
	private int deaths;
	private String rank;
	private String faction;
	private double ratio;
	
	@Override
	public void readPacketData(PacketBuffer buffer) throws IOException {
		this.player = buffer.readStringFromBuffer(32767);
		this.money = buffer.readDouble();
		this.kills = buffer.readInt();
		this.deaths = buffer.readInt();
		this.rank = buffer.readStringFromBuffer(32767);
		this.faction = buffer.readStringFromBuffer(32767);
		this.ratio = buffer.readDouble();
	}

	@Override
	public void writePacketData(PacketBuffer buffer) throws IOException {
	}

	@Override
	public void processPacket(INetHandler handler) {

		ProfileInfo.getInstance().setInformations(this.player, this.money, this.kills, this.deaths, this.rank, this.faction, this.ratio);
		Utils.displayScreen(new GuiProfile());
	}

}
