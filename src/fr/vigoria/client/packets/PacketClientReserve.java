package fr.vigoria.client.packets;

import java.io.IOException;

import fr.vigoria.client.Vigoria;
import fr.vigoria.client.reserve.ReserveActions;
import fr.vigoria.client.reserve.ReserveItem;
import net.minecraft.network.INetHandler;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;

public class PacketClientReserve extends Packet {

    /*
     *  FIELDS
     */

    private ReserveActions action;
    private ReserveItem item;

    /*
     *  METHODS
     */

    @Override
    public void readPacketData(PacketBuffer buffer) throws IOException {

        this.action = ReserveActions.getAction(buffer.readInt());

        if(action.equals(ReserveActions.REGISTER))
            this.item = new ReserveItem(buffer.readItemStackFromBuffer(), buffer.readInt());
    }

    @Override
    public void writePacketData(PacketBuffer buffer) throws IOException {

    }

    @Override
    public void processPacket(INetHandler handler) {

        Vigoria.getInstance().reserveManager.handlePacket(this);
    }

    public ReserveActions getAction() {

        return this.action;
    }

    public ReserveItem getItem() {

        return this.item;
    }
}
