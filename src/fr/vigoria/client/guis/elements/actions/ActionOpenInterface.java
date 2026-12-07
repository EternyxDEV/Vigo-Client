package fr.vigoria.client.guis.elements.actions;

import fr.vigoria.client.utils.Utils;
import net.minecraft.client.gui.GuiScreen;

public class ActionOpenInterface implements Action {

	private final GuiScreen screen;
	
	public ActionOpenInterface(GuiScreen screen) {
		this.screen = screen;
	}
	 
	@Override
	public void execute() {
		Utils.displayScreen(this.screen);
	}
}
