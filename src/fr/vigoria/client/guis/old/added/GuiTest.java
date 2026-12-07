package fr.vigoria.client.guis.old.added;

import fr.vigoria.client.guis.elements.ElementBlock;
import fr.vigoria.client.guis.elements.actions.ActionCloseInterface;
import fr.vigoria.client.guis.elements.buttons.ElementButton;
import fr.vigoria.client.guis.elements.texts.ElementText;
import fr.vigoria.client.guis.elements.texts.TextSize;
import fr.vigoria.client.guis.screens.IGuiScreen;
import fr.vigoria.client.guis.screens.Unsized;
import fr.vigoria.client.resources.Resource;
import fr.vigoria.client.utils.Colors;
import fr.vigoria.client.utils.Utils;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.settings.GameSettings;

public class GuiTest extends IGuiScreen implements Unsized {

	private GuiScreen guiScreen;
	private GameSettings settings;
    public GuiButton buttonElement;
 
    @Override
    public void updateInterface() {
    
    }
   
    public void resetInfos() {
  
    }
   
    public void activeElements(boolean value) {
        this.setElementsStatus("close", value);
        this.setElementsStatus("informationhud", value);
        this.setElementsStatus("deplacerhud", value);
        this.setElementsStatus("macroshud", value);
    }

    @Override
    public void displayObjects() {
        this.displayDefaultBackground();
        //Utils.displayIcon(Colors.WHITE.getLightValue(), Resource.BACKGROUND_AUCTION, this.getSplitWidth() - 190, this.getSplitHeight() - 130, 380, 260);
   
        ElementBlock background = new ElementBlock(this.getSplitWidth() - 220, this.getSplitHeight() - 160, 440, 340, Colors.BLACK, 0.6F);
        background.display();
               
        ElementBlock titleBackground = new ElementBlock(this.getSplitWidth() - 220, this.getSplitHeight() - 160, 440, 30, Colors.ORANGE, 1F);
        titleBackground.display();
        
        Utils.displayIcon(Resource.LOGO, this.getSplitWidth() - 60, this.getSplitHeight() - 205, 120, 100);
        
        String informationsValue = "&6&lRéglages Vigoria";
        ElementText informations = new ElementText(informationsValue, this.getSplitWidth() - 20 - (Utils.getStringWidth(informationsValue) / 2), this.getSplitHeight() - 120);
        informations.setSize(TextSize.LARGE);
        informations.display();
        
        
		 ElementButton close = new ElementButton(new ActionCloseInterface(), "&c&lX",  this.getSplitWidth() + 165, this.getSplitHeight() - 115, 20, 20, Colors.RED);
	     this.addElement("close", close);
	     close.display();

	        
    }
    
	@Override
	public void initInterface() {
		
	}
}