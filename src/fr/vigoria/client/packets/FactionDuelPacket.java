package fr.vigoria.client.packets;

import net.minecraft.client.Minecraft;
import net.minecraft.network.INetHandler;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;

import java.io.IOException;

public class FactionDuelPacket extends Packet {

    private long timestamp;

    @Override
    public void readPacketData(PacketBuffer p_148837_1_) throws IOException {
        timestamp = p_148837_1_.readLong();
    }

    @Override
    public void writePacketData(PacketBuffer p_148840_1_) throws IOException {

    }

    @Override
    public void processPacket(INetHandler p_148833_1_) {
        Minecraft.getMinecraft().ingameGUI.setDuelTimestamp(timestamp);
    }
}
