package fr.vigoria.client.spawners;

import fr.vigoria.client.guis.elements.ElementItem;
import fr.vigoria.client.guis.elements.actions.Action;
import fr.vigoria.client.guis.elements.buttons.ElementTexturedButton;
import fr.vigoria.client.resources.Resource;
import fr.vigoria.client.utils.Utils;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class ElementSpawnerItem extends ElementTexturedButton {
	
	private Spawner spawner;
	private ElementItem stand;
	
	public ElementSpawnerItem(Action action, Spawner spawner, int posX, int posY, int width, int height) {
		super(action, Resource.SPAWNER_STAND, posX, posY, width, height);
		this.setHoverResource(Resource.SPAWNER_STAND_HOVER);
		this.spawner = spawner;
		this.integrateItemDescription(spawner.getItem());
		this.stand = new ElementItem(spawner.getItem(), this.getPosX() + 5, this.getPosY() + 4);
		this.stand.setHoveredInformations(true);
	}
	
	@Override
	public void display() {	
		super.display();
		this.stand.setSide(this.isSide());
		this.stand.display();
	}

	public void modifiers() {
		if(this.stand.isHovered()) {
			this.setCancel(true);
		}	
		Resource resource = this.spawner.isUpgraded() ? Resource.UPGRADE_ICON : Resource.NOT_UPGRADE_ICON;
		Utils.displayIcon(resource, this.getPosX() + 20, this.getPosY() - 3, 8, 9);
	}

}
