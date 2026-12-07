package fr.vigoria.client.guis.old.added;

import fr.vigoria.client.guis.elements.ElementBlock;
import fr.vigoria.client.guis.elements.actions.ActionCloseInterface;
import fr.vigoria.client.guis.elements.actions.ActionOpenInterface;
import fr.vigoria.client.guis.elements.buttons.ElementButton;
import fr.vigoria.client.guis.elements.texts.ElementText;
import fr.vigoria.client.guis.elements.texts.TextSize;
import fr.vigoria.client.guis.screens.IGuiScreen;
import fr.vigoria.client.utils.Colors;
import fr.vigoria.client.utils.Utils;

public class GuiPunishCategory extends IGuiScreen {
	
	private String player;
	private boolean hasPermission;
	
	public GuiPunishCategory(String player, boolean hasPermission) {
		this.player = player;
		this.hasPermission = hasPermission;
	}
	
	@Override
	public void initInterface() {
		
		ElementButton close = new ElementButton(new ActionCloseInterface(), "&c&lX", this.getSplitWidth() + 70, this.getSplitHeight() - 115, 20, 20, Colors.RED);
		this.addElement("close", close);
		
		ElementButton mute = new ElementButton(new ActionOpenInterface(new GuiPunish("mute", this.player)), "&c&lMute", this.getSplitWidth() - 75, this.getSplitHeight() - 60, 150, 25, Colors.RED);
		this.addElement("mute", mute);
		
		
	if(hasPermission == true) {
		ElementButton ban = new ElementButton(new ActionOpenInterface(new GuiPunish("ban", this.player)), "&c&lBanissement", this.getSplitWidth() - 75, this.getSplitHeight() + 10, 150, 25, Colors.RED);
		this.addElement("ban", ban);
		}
		
		ElementButton kick = new ElementButton(new ActionOpenInterface(new GuiPunish("kick", this.player)), "&c&lKick", this.getSplitWidth() - 75, this.getSplitHeight() - 25, 150, 25, Colors.RED);
		this.addElement("kick", kick);
		
	}

	@Override
	public void updateInterface() {}

	@Override
	public void displayObjects() {
		
		ElementBlock background = new ElementBlock(this.getSplitWidth() - 95, this.getSplitHeight() - 120, 190, 185, Colors.BLACK, 0.8F);
		background.display();
		ElementBlock titleBackground = new ElementBlock(this.getSplitWidth() - 95, this.getSplitHeight() - 120, 190, 30, Colors.ORANGE, 1F);
		titleBackground.display();
		
        ElementText sanctionTitle = new ElementText("§eCatégorie Sanctions", this.getSplitWidth() - 35 - (Utils.getStringWidth("Catégorie Sanctions") / 2), this.getSplitHeight() - 110);
        sanctionTitle.setSize(TextSize.LARGE);
        sanctionTitle.display();
	}

}
