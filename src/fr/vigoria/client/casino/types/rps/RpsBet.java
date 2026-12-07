package fr.vigoria.client.casino.types.rps;

import fr.vigoria.client.utils.PacketUtils;
import lombok.Getter;
import lombok.Setter;
import net.minecraft.client.Minecraft;
import net.minecraft.item.ItemStack;
import net.minecraft.network.PacketBuffer;

import java.io.IOException;

@Getter
public class RpsBet {

	private final String uniqueId;
	private final String creator;
	private final RpsBetType type;
	private @Setter ItemStack item;
	private @Setter double money;
	private final long expirationMillis;
	
	public RpsBet(String uniqueId, String creator, RpsBetType type, long expirationMillis) {
		this.uniqueId = uniqueId; 
		this.creator = creator;
		this.type = type;
		this.expirationMillis = expirationMillis;
	}
	
	public long getRemaining() {
		return this.expirationMillis - System.currentTimeMillis();
	}

	public boolean isOwner() {
		return Minecraft.getMinecraft().thePlayer.getCommandSenderName().equalsIgnoreCase(this.creator);
	}

	public static RpsBet fromBuffer(PacketBuffer reader) throws IOException {
		String uniqueId = PacketUtils.readString(reader);
		String participant = PacketUtils.readString(reader);
		RpsBetType type = PacketUtils.readSafeEnum(RpsBetType.class, reader);
		long expirationMillis = reader.readLong();
		RpsBet bet = new RpsBet(uniqueId, participant, type, expirationMillis);
		if(type == RpsBetType.ITEM) {
			ItemStack item = reader.readItemStackFromBuffer();
			bet.setItem(item);
		} else {
			double money = reader.readDouble();
			bet.setMoney(money);
		}
		return bet;
	}
}
