package fr.vigoria.client.reserve;

import java.util.ArrayList;
import java.util.List;

import fr.vigoria.client.packets.PacketClientReserve;
import net.minecraft.client.Minecraft;

public class ReserveManager {

    /*
     *  FIELDS
     */

    private List<ReserveItem> reserve;

    /*
     *  CONSTRUCTOR
     */

    public ReserveManager() {

        this.reserve = new ArrayList<ReserveItem>();
    }

    /*
     *  METHODS
     */

    public void handlePacket(PacketClientReserve packet) {

        switch (packet.getAction()) {

            case CLEAR:

                this.reserve.clear();
                break;

            case REGISTER:

                this.reserve.add(packet.getItem());
                break;

            case OPEN:

                Minecraft.getMinecraft().displayGuiScreen(new GuiReserve(this.reserve));
                break;
        }
    }
}
