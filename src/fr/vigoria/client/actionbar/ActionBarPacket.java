package fr.vigoria.client.actionbar;

import fr.vigoria.client.utils.PacketUtils;
import net.minecraft.client.Minecraft;
import net.minecraft.network.INetHandler;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;

import java.io.IOException;

/** Receives server actionbar messages and displays them in the HUD. */
public final class ActionBarPacket extends Packet {

    private String message;
    private int displayTicks;

    @Override
    public void readPacketData(PacketBuffer reader) throws IOException {
        this.message = PacketUtils.readString(reader);
        this.displayTicks = reader.readInt();
    }

    @Override
    public void writePacketData(PacketBuffer writer) throws IOException {
    }

    @Override
    public void processPacket(INetHandler listener) {
        Minecraft minecraft = Minecraft.getMinecraft();
        if (minecraft.ingameGUI != null) {
            minecraft.ingameGUI.showActionBarMessage(this.message, this.displayTicks);
        }
    }
}
