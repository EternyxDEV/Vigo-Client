package fr.vigoria.client.guis.elements.actions;

import fr.vigoria.client.utils.Utils;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.multiplayer.GuiConnecting;
import net.minecraft.client.multiplayer.ServerData;

public class ActionConnect implements Action {

	private final GuiScreen screen;
	private final ServerData data;
	
	public ActionConnect(GuiScreen screen, ServerData data) {
		this.screen = screen;
		this.data = data;
	}
	
	public ActionConnect(GuiScreen screen, String adress, int port) {
		this(screen, new ServerData("Vigoria", adress + ":" + port));
	}
	
	@Override
	public void execute() {
		Utils.displayScreen(new GuiConnecting(this.screen, Utils.minecraft, this.data));
	}

}
