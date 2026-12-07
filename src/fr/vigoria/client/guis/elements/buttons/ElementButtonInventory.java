package fr.vigoria.client.guis.elements.buttons;

import fr.vigoria.client.guis.elements.ElementItem;
import fr.vigoria.client.guis.elements.actions.Action;
import fr.vigoria.client.resources.Resource;
import fr.vigoria.client.utils.Colors;
import fr.vigoria.client.utils.Utils;
import lombok.Getter;
import lombok.Setter;
import net.minecraft.item.ItemStack;

@Getter @Setter
public class ElementButtonInventory extends ElementTexturedButton {

	private ItemStack item;
	private String name;
	private int sizeX, sizeZ;
	
	public ElementButtonInventory(Action action, ItemStack item, int posX, int posY, int width, int height, int sizeX, int sizeZ) {
		this(action, null, item, item.getDisplayName(), posX, posY, width, height, sizeX, sizeZ);
	}

	public ElementButtonInventory(Action action, Resource resource, ItemStack item, String name, int posX, int posY, int width, int height, int sizeX, int sizeZ) {
		super(action, resource, posX, posY, width, height);
		this.item = item;
		this.name = name;
		this.sizeX = sizeX;
		this.sizeZ = sizeZ;
		this.setSecondColor(Colors.WHITE);
	}

	@Override
	public void display() {
		ElementItem item = new ElementItem(this.item, this.getPosX() + this.sizeX, this.getPosY() + this.sizeZ);
		item.setHoveredInformations(true);
		item.getItem().setStackDisplayName(this.name);
		item.display();
	}

	public void modifiers() {
		String nameValue = Utils.ellipsis(this.getTitle(), 18);
		Utils.displayString(nameValue,this.getPosX() + 25, this.getPosY() + 7);
	}
}
