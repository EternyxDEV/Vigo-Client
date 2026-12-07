package fr.vigoria.client.guis.elements.buttons;

import fr.vigoria.client.guis.elements.actions.Action;
import fr.vigoria.client.resources.Resource;
import fr.vigoria.client.utils.Colors;
import fr.vigoria.client.utils.Utils;
import lombok.Getter;
import lombok.Setter;

@Getter
public class ElementTexturedButton extends ElementButton {

	private @Setter Resource resource, hoverResource;

	public ElementTexturedButton(Action action, Resource resource, int posX, int posY, int width, int height) {
		this(action, resource, "", posX, posY, width, height);
	}
	
	public ElementTexturedButton(Action action, Resource resource, String title, int posX, int posY, int width, int height) {
		super(action, title, posX, posY, width, height, Colors.WHITE);
		this.resource = resource;
	}

	@Override
	public void display() {
		Colors color = this.isHovered() && this.hoverResource == null ? Colors.LIGHT_GRAY : this.getColor();
		Resource currentResource = !this.isActive() ? this.resource : (this.isHovered() ? (this.hoverResource != null ? this.hoverResource : this.resource) : this.resource);
		Utils.displayIcon(color.getLightValue(), currentResource, this.getPosX(), this.getPosY(), this.getWidth(), this.getHeight());
		this.modifiers();
		this.displayHoverLines();
	}
}
