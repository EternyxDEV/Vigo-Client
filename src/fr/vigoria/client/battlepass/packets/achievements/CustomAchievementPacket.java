package fr.vigoria.client.battlepass.packets.achievements;

import java.io.IOException;

import fr.vigoria.client.Vigoria;
import net.minecraft.network.INetHandler;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;

public class CustomAchievementPacket extends Packet {

	private String prefix;
	private String challengeName;
	private int min;
	private int max;
	private int item;
	
	@Override
	public void readPacketData(PacketBuffer reader) throws IOException {
		this.prefix = reader.readStringFromBuffer(32767);
		this.challengeName = reader.readStringFromBuffer(32767);
		this.min = reader.readInt();
		this.max = reader.readInt();
		this.item = reader.readInt();
	}

	@Override
	public void writePacketData(PacketBuffer reader) throws IOException {
	}
	
	@Override
	public void processPacket(INetHandler handler) {
		CustomAchievement.getInstance().setPacket(this.prefix, this.challengeName, this.min, this.max, this.item);
		//TODO Display Achievement
		if(min != Integer.MAX_VALUE && max != Integer.MAX_VALUE) {
			Vigoria.getInstance().displayAchievement(prefix, challengeName + " - " + min + "/" + max, Integer.valueOf(item));	
		} else {
			Vigoria.getInstance().displayAchievement(prefix, challengeName, Integer.valueOf(item));
		}
	}	
}
