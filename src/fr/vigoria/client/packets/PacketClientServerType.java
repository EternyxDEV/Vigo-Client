package fr.vigoria.client.packets;

import net.minecraft.network.INetHandler;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;

import java.io.IOException;

import fr.vigoria.client.Vigoria;

public class PacketClientServerType extends Packet {

    private boolean minage;

    @Override
    public void readPacketData(PacketBuffer reader) throws IOException {

        this.minage = reader.readBoolean();

    }

    @Override
    public void writePacketData(PacketBuffer reader) throws IOException {

    }

    @Override
    public void processPacket(INetHandler handler) {
        Vigoria.getInstance().setMinage(this.minage);
    }
}
