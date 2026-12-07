package fr.vigoria.client.sickles;

import java.io.IOException;
import java.util.List;

import com.google.common.collect.Lists;

import fr.vigoria.client.utils.PacketUtils;
import fr.vigoria.client.utils.Utils;
import net.minecraft.item.ItemStack;
import net.minecraft.network.INetHandler;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;

public class SicklePacket extends Packet {
	
	private SickleManager skillManager = SickleManager.getInstance();
	private SickleType type;

	public SicklePacket() {}
	
	public SicklePacket(SickleType type) {
		this.type = type;
	}
	
	@Override
	public void readPacketData(PacketBuffer reader) throws IOException {
		List<Sickle> sickles = Lists.newArrayList();
		int sicklesCount = reader.readInt();
		for(int count = 0; count < sicklesCount; count++) {
			String typeValue = PacketUtils.readString(reader);
			SickleType type = SickleType.getType(typeValue);
			int level = reader.readInt();
			int maxLevel = reader.readInt();
			double money = 0.0D;
			if(level < maxLevel) {
				money = reader.readDouble();
			}
			List<String> lines = Lists.newArrayList();
			int levelsCount = reader.readInt();
			for(int index = 0; index < levelsCount; index++) {
				String line = PacketUtils.readString(reader);
				lines.add(line);
			}
			Sickle sickle = new Sickle(type, level, maxLevel, money, lines);
			sickles.add(sickle);
		}
		this.skillManager.updateInformations(sickles);
		Utils.displayScreen(new GuiSickle());
	}
	
	@Override
	public void writePacketData(PacketBuffer writer) throws IOException {
		writer.writeStringToBuffer(this.type.name());
	}

	@Override
	public void processPacket(INetHandler listener) {}
	
}
