package fr.vigoria.client.packets;

import net.minecraft.client.Minecraft;
import net.minecraft.item.ItemStack;
import net.minecraft.network.INetHandler;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;

import java.io.IOException;

public class PacketServerReserve extends Packet {

    /*
     *  FIELDS
     */

    private ItemStack item;
    private int count;

    /*
     *  CONSTRUCTOR
     */

    public PacketServerReserve(ItemStack item, int count) {

        this.item = item;
        this.count = count;
    }

    /*
     *  METHODS
     */

    @Override
    public void readPacketData(PacketBuffer buffer) throws IOException {

    }

    @Override
    public void writePacketData(PacketBuffer buffer) throws IOException {

        buffer.writeStringToBuffer(Minecraft.getMinecraft().getSession().getUsername());
        buffer.writeItemStackToBuffer(this.item);
        buffer.writeInt(this.count);
    }

    @Override
    public void processPacket(INetHandler handler) {

    }
}
