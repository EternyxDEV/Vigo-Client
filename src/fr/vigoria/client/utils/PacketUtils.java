package fr.vigoria.client.utils;

import java.io.IOException;

import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import org.apache.commons.lang3.EnumUtils;

public class PacketUtils {

	public static void sendPacket(Packet packet) {
		Utils.minecraft.thePlayer.sendQueue.addToSendQueue(packet);
	}

	public static String readString(PacketBuffer reader) throws IOException {
		return  reader.readStringFromBuffer(999999);
	}

	public static <E extends Enum> E readSafeEnum(Class<? extends Enum> enumClazz, PacketBuffer reader) {
		try {
			String enumName = reader.readStringFromBuffer(9999);
			return (E) EnumUtils.getEnum(enumClazz, enumName);
		} catch (Exception ignored) {
			return null;
		}
	}

	public static void writeSafeEnum(Enum enumClazz, PacketBuffer writer) {
		try {
			writer.writeStringToBuffer(enumClazz.name());
		} catch (Exception ignored) {}
	}
}