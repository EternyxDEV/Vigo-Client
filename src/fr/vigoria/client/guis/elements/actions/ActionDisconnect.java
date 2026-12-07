package fr.vigoria.client.guis.elements.actions;

import fr.vigoria.client.guis.GuiHome;
import fr.vigoria.client.utils.Utils;

public class ActionDisconnect implements Action {

    @Override
    public void execute() {
        Utils.minecraft.theWorld.sendQuittingDisconnectingPacket();
        Utils.minecraft.loadWorld(null);
        Utils.minecraft.displayGuiScreen(new GuiHome());
    }
}
