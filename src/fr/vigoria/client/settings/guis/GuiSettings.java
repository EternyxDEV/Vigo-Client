package fr.vigoria.client.settings.guis;

import fr.vigoria.client.configs.ConfigManager;
import fr.vigoria.client.guis.elements.actions.ActionCloseInterface;
import fr.vigoria.client.guis.elements.actions.ActionLastPage;
import fr.vigoria.client.guis.elements.actions.ActionNextPage;
import fr.vigoria.client.guis.elements.actions.ActionOpenInterface;
import fr.vigoria.client.guis.elements.buttons.ElementTexturedButton;
import fr.vigoria.client.guis.elements.texts.ElementText;
import fr.vigoria.client.guis.elements.texts.TextSize;
import fr.vigoria.client.guis.screens.paginations.GuiPagination;
import fr.vigoria.client.resources.Resource;
import fr.vigoria.client.settings.ActionProcessSettings;
import fr.vigoria.client.settings.Settings;
import fr.vigoria.client.settings.SettingsManager;
import fr.vigoria.client.utils.Utils;

public class GuiSettings extends GuiPagination {
	
	private final SettingsManager settingsManager = SettingsManager.getInstance();
	
	@Override
	public void initInterface() {
		this.initPagination("settings", this.settingsManager.getSettings(), 4);
		
		ElementTexturedButton close = new ElementTexturedButton(new ActionCloseInterface(), Resource.BUTTON_CLOSE, 
				this.getSplitWidth() + 120, this.getSplitHeight() - 110, 24, 24);
		this.addElement("close", close);
		
		ElementTexturedButton back = new ElementTexturedButton(new ActionLastPage(this), Resource.BUTTON_LEFT,
				this.getSplitWidth() + 50, this.getSplitHeight() - 66, 20, 20);
		back.setHoverResource(Resource.BUTTON_LEFT_HOVER);
		this.addElement("page-back", back);
		
		ElementTexturedButton next = new ElementTexturedButton(new ActionNextPage(this), Resource.BUTTON_RIGHT,
				this.getSplitWidth() + 80, this.getSplitHeight() - 66, 20, 20);
		next.setHoverResource(Resource.BUTTON_RIGHT_HOVER);
		this.addElement("page-next", next);
		
		ElementTexturedButton deplace = new ElementTexturedButton(new ActionOpenInterface(new GuiMovingModule(this)), Resource.BUTTON_MOVE_ELEMENTS, 
				this.getSplitWidth() + 110, this.getSplitHeight() - 66, 20, 20);
		deplace.setHoverResource(Resource.BUTTON_MOVE_ELEMENTS_HOVER);
		deplace.addLines("&e&lDéplacer les mods");
		this.addElement("deplace", deplace);
	}
	
	@Override
	public void contentPage() {
		Settings settings = this.settingsManager.getSettings().get(this.getCurrentObject());
		if(settings !=  null) {
			int widthModifier = this.getSplitWidth() - 90;
			int heightModifier = this.getSplitHeight() - 40 + (this.getCurrentData() * 24);
			
			Utils.displayIcon(Resource.BUTTON, widthModifier, heightModifier, 180, 22);
			
			String name = settings.getName();
			ElementText textName = new ElementText(name, widthModifier + 8, heightModifier + 3);
			textName.display();
			
			String description = settings.getDescription();
			ElementText textDescription = new ElementText(description, widthModifier + 8, heightModifier + 13);
			textDescription.setSize(TextSize.DEMI_SMALL);
			textDescription.display();
			
			Resource resource = settings.active() ? Resource.BUTTON_YES : Resource.BUTTON_NO;
			ElementTexturedButton button = new ElementTexturedButton(new ActionProcessSettings(settings), resource, widthModifier + 153, heightModifier + 3, 20, 16);
			button.addLines("&6Cliquez-ici &epour " + (settings.active() ? "&cdésactiver" : "&aactiver") + " &ecette &6option&e..");
			button.setSide(true);
			if(this.getCurrentData() == this.getMaximumData()) {
				button.setSide(false);
			}
			this.addElement(this.getKey() + this.getCurrentObject(), button);
		}
	}
	
	@Override
	public void updateInterface() {}
	
	@Override
	public void displayObjects() {
		this.displayDefaultBackground();
		Utils.displayIcon(Resource.BACKGROUND_OPTIONS, this.getSplitWidth() - 159, this.getSplitHeight() - 120, 320, 240);
		
		this.displayPage();
	}
	
	@Override
	public void onGuiClosed() {
		ConfigManager.getInstance().saveOptions();
	}
}
