package fr.vigoria.client.guis.elements.buttons;

import java.util.List;

import com.google.common.collect.Lists;

import fr.vigoria.client.guis.elements.actions.Action;
import fr.vigoria.client.utils.Colors;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class ElementButtonQuantity extends ElementButton {

	private List<Integer> amounts = Lists.newArrayList(1, 2, 8, 16, 20, 32, 48, 64, 128, 256);
	private int amountSelected, quantity;
	private String prefix;

	public ElementButtonQuantity(Action action, String title, int posX, int posY, int width, int height) {
		super(action, title, posX, posY, width, height, Colors.LIGHT_GREEN);
		this.prefix = title;
		this.updateQuantity();
	}

	public void updateQuantity() {
		this.quantity = this.amounts.get(this.amountSelected);
		String finalTitle = "&l" + this.prefix + quantity;
		this.setTitle(finalTitle);
	}

	@Override
	public void display() {
		String finalTitle = (this.isHovered() ? "&6&l" : "&f&l") + this.prefix + quantity;
		this.setTitle(finalTitle);
		//Pas de backgrounds
		this.modifiers();
	}
}
