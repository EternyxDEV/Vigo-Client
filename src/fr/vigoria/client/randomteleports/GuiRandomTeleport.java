package fr.vigoria.client.randomteleports;

import fr.vigoria.client.guis.elements.actions.ActionCloseInterface;
import fr.vigoria.client.guis.elements.buttons.ElementTexturedButton;
import fr.vigoria.client.guis.screens.IGuiScreen;
import fr.vigoria.client.guis.screens.Unsized;
import fr.vigoria.client.resources.Resource;
import fr.vigoria.client.utils.Colors;
import fr.vigoria.client.utils.Utils;
import lombok.Getter;

@Getter
public class GuiRandomTeleport extends IGuiScreen implements Unsized {
	
	
	public GuiRandomTeleport() {}

	@Override
	public void initInterface() {
		ElementTexturedButton close = new ElementTexturedButton(new ActionCloseInterface(), Resource.BUTTON_CLOSE, this.getSplitWidth() + 145, this.getSplitHeight() - 92, 18, 18);
		this.addElement("close", close);
	}

	@Override
	public void updateInterface() {}

	@Override
	public void displayObjects() {
        this.displayDefaultBackground();
        Utils.displayIcon(Colors.WHITE.getLightValue(), Resource.BACKGROUND_RANDOMTELEPORT, this.getSplitWidth() - 250, this.getSplitHeight() - 200, 500, 400);
        
        ElementTexturedButton randomteleport = new ElementTexturedButton(new ActionRandomTeleport(), Resource.BUTTON_RANDOMTELEPORT, 
        		this.getSplitWidth() - 119, this.getSplitHeight() - 5, 85, 60);
        randomteleport.setHoverResource(Resource.BUTTON_RANDOMTELEPORT_HOVER);
        this.addElement("randomteleport", randomteleport);
	}
}
