package fr.vigoria.client.guis.old.added;

import fr.vigoria.client.guis.screens.IGuiScreen;
import fr.vigoria.client.guis.screens.Unsized;
import fr.vigoria.client.utils.Utils;
import net.minecraft.util.ResourceLocation;

public class GuiEvent extends IGuiScreen implements Unsized {
	
	private final ResourceLocation gui = new ResourceLocation("textures/gui/planning.png");

	@Override
	public void initInterface() {
	
		
	}

	@Override
	public void updateInterface() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void displayObjects() {
		Utils.displayIcon(gui, 225, 100, this.getSplitWidth() + 35, this.getSplitHeight() + 25);
		
	}
}
