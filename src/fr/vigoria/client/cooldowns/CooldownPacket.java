package fr.vigoria.client.cooldowns;

import fr.vigoria.client.utils.PacketUtils;
import net.minecraft.item.ItemStack;
import net.minecraft.network.INetHandler;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;

import java.io.IOException;
import java.util.concurrent.TimeUnit;

public class CooldownPacket extends Packet {

	public CooldownPacket() {}

	@Override
	public void readPacketData(PacketBuffer reader) throws IOException {
		CooldownType type = PacketUtils.readSafeEnum(CooldownType.class, reader);
		String alias = PacketUtils.readString(reader);
		int duration = reader.readInt();
		long expirationMillis = System.currentTimeMillis() + TimeUnit.SECONDS.toMillis(duration);
		Cooldown cooldown = new Cooldown(type, alias, expirationMillis);
		CooldownManager.getInstance().addCooldown(cooldown);
	}

	@Override
	public void writePacketData(PacketBuffer writer) throws IOException {}

	@Override
	public void processPacket(INetHandler listener) {}
}
