package fr.vigoria.client.selections;

import fr.vigoria.client.guis.elements.actions.ActionCloseInterface;
import fr.vigoria.client.guis.elements.actions.ActionExecuteCommand;
import fr.vigoria.client.guis.elements.buttons.ElementTexturedButton;
import fr.vigoria.client.guis.screens.IGuiScreen;
import fr.vigoria.client.guis.screens.Unsized;
import fr.vigoria.client.resources.Resource;
import fr.vigoria.client.utils.Utils;

public class GuiSelection extends IGuiScreen implements Unsized {

	@Override
	public void initInterface() {
		ElementTexturedButton close = new ElementTexturedButton(new ActionCloseInterface(), Resource.BUTTON_CLOSE, this.getSplitWidth() + 145, this.getSplitHeight() - 92, 18, 18);
		this.addElement("close", close);

		ElementTexturedButton faction = new ElementTexturedButton(() -> SelectionManager.getInstance().selectServer("Factions"), Resource.BUTTON_FACTION, this.getSplitWidth() - 70, this.getSplitHeight() - 20, 70, 85);
		faction.addLines(
				"&f&l➜ &7Cliquez pour rejoindre le",
				"&7serveur &6&lFACTIONS",
				"",
				"&7&oCe serveur possède une",
				"&f&ofile d'attente&7&o."
		);

		faction.setHoverResource(Resource.BUTTON_FACTION_HOVER);
		this.addElement("faction", faction);
		
		ElementTexturedButton minage = new ElementTexturedButton(() -> SelectionManager.getInstance().selectServer("Minage"), Resource.BUTTON_MINING, this.getSplitWidth() + 5, this.getSplitHeight() - 20, 70, 85);
		minage.addLines(
				"&f&l➜ &7Cliquez pour rejoindre le",
				"&7serveur &a&lMINAGE",
				"",
				"&7&oRécoltez des ressources",
				"&7&oque vous pourrez récupérer",
				"&7&oen rejoignant le &f&oFACTIONS&7&o."
		);

		minage.setHoverResource(Resource.BUTTON_MINING_HOVER);
		this.addElement("minage", minage);
	}

	@Override
	public void updateInterface() {}

	@Override
	public void displayObjects() {
		Utils.displayIcon(Resource.BACKGROUND_SELECTION, this.getSplitWidth() - 250, this.getSplitHeight() - 200, 500, 400);
	}
}
