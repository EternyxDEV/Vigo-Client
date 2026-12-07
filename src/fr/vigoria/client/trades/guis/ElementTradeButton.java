package fr.vigoria.client.trades.guis;

import fr.vigoria.client.guis.elements.ElementBlock;
import fr.vigoria.client.guis.elements.ElementItem;
import fr.vigoria.client.guis.elements.actions.Action;
import fr.vigoria.client.guis.elements.buttons.ElementButton;
import fr.vigoria.client.utils.Colors;
import net.minecraft.item.ItemStack;

public class ElementTradeButton extends ElementButton {

	private final ItemStack item;
	private boolean selected;
	
	public ElementTradeButton(Action action, ItemStack item, int posX, int posY, int width, int height) {
		super(action, "", posX, posY, width, height, Colors.WHITE);
		this.item = item;
		this.selected = false;
	}

	public void updateStatus() {
		this.selected = !this.selected;
	}
	
	@Override
	public void display() {
		Colors color = this.isHovered() ? Colors.LIGHT_GRAY : this.selected ? Colors.LIGHT_GREEN : null;
		if(color != null) {
			ElementBlock background = new ElementBlock(this.getPosX(), this.getPosY(), this.getWidth(), this.getHeight(), color, 1.0F, false);
			background.display();
		}
		int itemModifier = this.getWidth() / 2 - 8;
		ElementItem stand = new ElementItem(this.item, this.getPosX() + itemModifier, this.getPosY() + itemModifier);
		stand.display();
	}
}
