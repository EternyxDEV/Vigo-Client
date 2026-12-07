package fr.vigoria.client.machines.unenchanter;

import net.minecraft.inventory.InventoryBasic;

public class InventoryUnenchanter extends InventoryBasic {

	private ContainerUnenchanter container;
	
	public InventoryUnenchanter(ContainerUnenchanter container) {
		super("Unenchanter", true, 2);
		this.container = container;
	}
}
