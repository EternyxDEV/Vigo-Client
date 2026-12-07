package fr.vigoria.client.reserve;

import fr.vigoria.client.guis.elements.actions.Action;
import fr.vigoria.client.packets.PacketServerReserve;
import net.minecraft.client.Minecraft;

public class ActionRecupReserve implements Action {

    private ReserveItem current;
    private String text;

    public ActionRecupReserve(ReserveItem current, String text) {
        this.current = current;
        this.text = text;
    }

    @Override
    public void execute() {

        Minecraft.getMinecraft().thePlayer.sendQueue.addToSendQueue(new PacketServerReserve(this.current.getItem(), Integer.valueOf(this.text)));

    }
}
