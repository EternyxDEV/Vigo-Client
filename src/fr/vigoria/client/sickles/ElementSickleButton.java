package fr.vigoria.client.sickles;

import fr.vigoria.client.guis.elements.actions.Action;
import fr.vigoria.client.guis.elements.buttons.ElementTexturedButton;
import fr.vigoria.client.guis.elements.texts.ElementText;
import fr.vigoria.client.guis.elements.texts.TextSize;
import fr.vigoria.client.resources.Resource;
import fr.vigoria.client.utils.Utils;

public class ElementSickleButton extends ElementTexturedButton {

	private Sickle sickle;
	
	public ElementSickleButton(Action action, Sickle sickle, int posX, int posY, int width, int height) {
		super(action, Resource.SICKLE_SLOT, posX, posY, width, height);
		this.sickle = sickle;
		
		String title = " &f" + sickle.getType().getAlias();
		this.addLines(title, "");
		this.addLines(sickle.getLines());
	}

	@Override
	public void modifiers() {
		Resource resource = this.sickle.getType().getResource();
		Utils.displayIcon(resource, this.getPosX() - 6, this.getPosY() - 1, 24, 24);
		
		String sickleName = "&f&l" + this.sickle.getType().getAlias();
		ElementText text = new ElementText(sickleName, this.getPosX() + 50 - (int)((Utils.getStringWidth(sickleName) / 2) * 0.8f), this.getPosY() + 5);
		text.setSize(TextSize.SMALL);
		text.display();
		
		String priceName = "&b&lPrix &7: &a&l" + this.sickle.getMoney() + "$";
		ElementText price = new ElementText(priceName, this.getPosX() + 52 - (int)((Utils.getStringWidth(priceName) / 2) * 0.8f), this.getPosY() + 13);
		price.setSize(TextSize.SMALL);
		price.display();
	}
}
