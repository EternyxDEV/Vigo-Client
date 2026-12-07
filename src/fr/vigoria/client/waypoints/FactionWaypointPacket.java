package fr.vigoria.client.waypoints;

import fr.vigoria.client.utils.PacketUtils;
import net.minecraft.network.INetHandler;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;

import java.io.IOException;

public final class FactionWaypointPacket extends Packet {
    private final int x, y, z;

    public FactionWaypointPacket() { this(0, 0, 0); }
    public FactionWaypointPacket(int x, int y, int z) {
        this.x = x; this.y = y; this.z = z;
    }

    @Override
    public void readPacketData(PacketBuffer reader) throws IOException {
        String sender = PacketUtils.readString(reader);
        int dimension = reader.readInt();
        int x = reader.readInt(), y = reader.readInt(), z = reader.readInt();
        FactionWaypoint.add(sender, dimension, x, y, z);
    }

    @Override
    public void writePacketData(PacketBuffer writer) throws IOException {
        writer.writeInt(x);
        writer.writeInt(y);
        writer.writeInt(z);
    }

    @Override
    public void processPacket(INetHandler listener) {}
}
