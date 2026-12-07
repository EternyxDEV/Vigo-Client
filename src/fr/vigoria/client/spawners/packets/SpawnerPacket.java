package fr.vigoria.client.spawners.packets;

import java.io.IOException;
import java.util.List;

import com.google.common.collect.Lists;

import fr.vigoria.client.spawners.Spawner;
import fr.vigoria.client.spawners.SpawnerManager;
import fr.vigoria.client.spawners.guis.GuiSpawner;
import fr.vigoria.client.utils.PacketUtils;
import fr.vigoria.client.utils.Utils;
import net.minecraft.item.ItemStack;
import net.minecraft.network.INetHandler;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;

public class SpawnerPacket extends Packet {
	
	private SpawnerPacketAction action;
	private Spawner spawner;
	
	public SpawnerPacket() {}
	
	public SpawnerPacket(SpawnerPacketAction action) {
		this.action = action;
	}
	
	public SpawnerPacket(Spawner spawner) {
		this.spawner = spawner;
		this.action = SpawnerPacketAction.SET;
	}
	
	@Override
	public void readPacketData(PacketBuffer reader) throws IOException {
		SpawnerPacketAction action = PacketUtils.readSafeEnum(SpawnerPacketAction.class, reader);
		if(action == SpawnerPacketAction.OPEN) {
			List<Spawner> spawners = Lists.newArrayList();
			int size = reader.readInt();
			for(int i = 0; i < size; i++) {
				ItemStack item = reader.readItemStackFromBuffer();
				String name = PacketUtils.readString(reader);
				String uniqueId = PacketUtils.readString(reader);
				boolean upgraded = reader.readBoolean();
				
				Spawner spawner = new Spawner(uniqueId, name, item, upgraded);
				spawners.add(spawner);
			}
			SpawnerManager.getInstance().setSpawners(spawners);
			Utils.displayScreen(new GuiSpawner());
		}
	}
	
	@Override
	public void writePacketData(PacketBuffer writer) throws IOException {
		PacketUtils.writeSafeEnum(this.action, writer);
		if(this.action == SpawnerPacketAction.SET) {
			writer.writeStringToBuffer(this.spawner.getUniqueId());
		}
	}
	
	@Override
	public void processPacket(INetHandler listener) {}

}
