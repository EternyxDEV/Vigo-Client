package fr.vigoria.client.battlepass.packets;

import net.minecraft.network.INetHandler;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;

import java.io.IOException;

public class AddRewardPacket extends Packet {
    
	private String obj;

    public AddRewardPacket(String obj) {
        this.obj = obj;
    }
    
    @Override
    public void readPacketData(PacketBuffer p_148837_1_) throws IOException {}

    @Override
    public void writePacketData(PacketBuffer reader) throws IOException {
        reader.writeStringToBuffer(this.obj);
    }

    @Override
    public void processPacket(INetHandler p_148833_1_) {}
}
