package fr.vigoria.client.sickles;

import java.util.List;

import fr.vigoria.client.guis.elements.actions.ActionCloseInterface;
import fr.vigoria.client.guis.elements.buttons.ElementTexturedButton;
import fr.vigoria.client.guis.elements.texts.ElementText;
import fr.vigoria.client.guis.elements.texts.TextSize;
import fr.vigoria.client.guis.screens.IGuiScreen;
import fr.vigoria.client.guis.screens.Unsized;
import fr.vigoria.client.profiles.ProfileManager;
import fr.vigoria.client.resources.Resource;
import fr.vigoria.client.sickles.actions.ActionSelectSickle;
import fr.vigoria.client.sickles.actions.ActionUnlockSickle;
import fr.vigoria.client.utils.Colors;
import fr.vigoria.client.utils.Utils;
import lombok.Getter;
import lombok.Setter;

@Getter
public class GuiSickle extends IGuiScreen implements Unsized {
	
	private SickleManager sickleManager = SickleManager.getInstance();
	private List<Sickle> sickles = this.sickleManager.getSickles();
	private @Setter Sickle current;
	private String message = "&cSelectionnez une amélioration !";
	
	@Override
	public void initInterface() {
		ElementTexturedButton close = new ElementTexturedButton(new ActionCloseInterface(), Resource.BUTTON_CLOSE, this.getSplitWidth() + 145, this.getSplitHeight() - 92, 18, 18);
		close.setHoverResource(Resource.BUTTON_CLOSE_HOVER);
		this.addElement("close", close);
	}
	
	public void resetInformations() {
		this.current = null;
		this.clearOld("confirm");
		this.clearOld("cancel");
	}

	public void activeElements(boolean value) {
		this.setElementsStatus("close", value);
		this.setElementsStatus("sickles", value);
	}
	
	@Override
	public void updateInterface() {}
	
	@Override
	public void displayObjects() {
		this.displayDefaultBackground();
		Utils.displayIcon(Colors.WHITE.getLightValue(), Resource.BACKGROUND_SICKLE, this.getSplitWidth() - 250, this.getSplitHeight() - 200, 500, 400);
		
		String moneyValue = "&a" + Utils.formattingMoney(ProfileManager.getInstance().getProfile().getMoney()) + "$";
		ElementText money = new ElementText(moneyValue, this.getSplitWidth() + 62 - (Utils.getStringWidth(moneyValue) / 2), this.getSplitHeight() - 43);
		money.display();
		
		int size = this.sickles.size();
		for(int count = 0; count < size; count++) {
			Sickle sickle = this.sickles.get(count);
			int heightModifier = this.getSplitHeight() - 27 + (count * 27);
			ElementSickleButton button = new ElementSickleButton(new ActionSelectSickle(this, sickle), sickle, this.getSplitWidth() - 97, heightModifier, 90, 22);
			this.addElement("sickle-" + count, button);
		}
		
		if(this.current == null) {
			String infoValue = "&cSelectionnez une amélioration !";
			List<String> lines = Utils.truncateText(infoValue, 20);
			for(int count = 0; count < lines.size(); count++) {
				String line = "&c" + lines.get(count);
				int heightModifier = this.getSplitHeight() + 20 + (count * 10);
				ElementText information = new ElementText(line, this.getSplitWidth() + 64 - (Utils.getStringWidth(line) / 2), heightModifier);
				information.display();
			}
		}
		
		if(this.current != null) {
			
			String improved = "&b&lType d'amélioration :";
			ElementText textImproved = new ElementText(improved, this.getSplitWidth() + 63 - (int)((Utils.getStringWidth(improved) / 2) * 0.8f), this.getSplitHeight() + 5);
			textImproved.setSize(TextSize.SMALL);
			textImproved.display();
			
			String sickleName = "&a" + this.current.getType().getAlias();
			ElementText text = new ElementText(sickleName, this.getSplitWidth() + 64 - (int)((Utils.getStringWidth(sickleName) / 2) * 0.8f), this.getSplitHeight() + 14);
			text.setSize(TextSize.SMALL);
			text.display();
			
			boolean isLevelMax = this.current.isMaxLevel();
			int level = this.current.getLevel();
			int maxLevel = this.current.getMaxLevel();
			if(!isLevelMax) {
				ElementTexturedButton upgrade = new ElementTexturedButton(new ActionUnlockSickle(this), Resource.BUTTON_SHOP_BUY, 
						this.getSplitWidth() + 32, this.getSplitHeight() + 62, 65, 24);
				upgrade.setHoverResource(Resource.BUTTON_SHOP_BUY_HOVER);
				this.addElement("upgrade", upgrade);
			}
			
			for(int starsCount = 0; starsCount < maxLevel; starsCount++) {
				int widthModifier = this.getSplitWidth() + 48 + (starsCount * 12);
				Resource resource = level > starsCount ? Resource.BUTTON_CASINO_COINFLIP_HOVER : Resource.BUTTON_CASINO_COINFLIP;
				Utils.displayIcon(resource, widthModifier, this.getSplitHeight() + 23, 10, 10);
			}
			
			String priceValue = "&b&lPrix :";
			ElementText priceDisplay = new ElementText(priceValue, this.getSplitWidth() + 65 - (int)((Utils.getStringWidth(priceValue) / 2) * 0.8f), this.getSplitHeight() + 40);
			priceDisplay.setSize(TextSize.SMALL);
			priceDisplay.display();
			
			String priceName = isLevelMax ? "&cNiv max" : "&a" + this.current.getMoney() + "$";
			ElementText price = new ElementText(priceName, this.getSplitWidth() + 65 - (int)((Utils.getStringWidth(priceName) / 2) * 0.8f), this.getSplitHeight() + 50);
			price.setSize(TextSize.SMALL);
			price.display();
		}
	}
}
