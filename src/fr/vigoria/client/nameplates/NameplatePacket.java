package fr.vigoria.client.nameplates;

import fr.vigoria.client.utils.PacketUtils;
import net.minecraft.network.INetHandler;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;

import java.io.IOException;

public final class NameplatePacket extends Packet {

    @Override
    public void readPacketData(PacketBuffer reader) throws IOException {
        String playerName = PacketUtils.readString(reader);
        String displayName = PacketUtils.readString(reader);
        String faction = PacketUtils.readString(reader);
        String rank = PacketUtils.readString(reader);
        boolean anonymous = reader.readBoolean();
        NameplateInfo.update(playerName, displayName, faction, rank, anonymous);
    }

    @Override
    public void writePacketData(PacketBuffer writer) throws IOException {
    }

    @Override
    public void processPacket(INetHandler listener) {
    }
}
