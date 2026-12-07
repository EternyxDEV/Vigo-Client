package fr.vigoria.client.citizens;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

import com.google.common.collect.Lists;

import fr.vigoria.client.utils.PacketUtils;
import net.minecraft.network.INetHandler;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;

public class CitizenPacket extends Packet {
	
	private CitizenManager citizenManager = CitizenManager.getInstance();
	
	public CitizenPacket() {}
	
	@Override
	public void readPacketData(PacketBuffer reader) throws IOException {
		this.citizenManager.clearCitizens();
		int citizensCount = reader.readInt();
		for(int count = 0; count < citizensCount; count++) {
			String alias = PacketUtils.readString(reader);
			String name = PacketUtils.readString(reader);
			int listSize = reader.readInt();
			List<String> lines = Lists.newArrayList();
			for(int linesCount = 0; linesCount < listSize; linesCount++) {
				String line = PacketUtils.readString(reader);
				lines.add(line);
			}
			lines = Lists.reverse(lines);
			Citizen citizen = new Citizen(alias, name, lines);
			this.citizenManager.addCitizen(citizen);
		}
	}
	
	@Override
	public void writePacketData(PacketBuffer writer) throws IOException {}

	@Override
	public void processPacket(INetHandler listener) {}

}
