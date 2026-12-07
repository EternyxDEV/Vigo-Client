package fr.vigoria.client.spawners;

import lombok.Getter;
import lombok.Setter;
import net.minecraft.item.ItemStack;

@Getter @Setter
public class Spawner {
	
	private String uniqueId;
	private String name;
	private ItemStack item;
	private boolean upgraded;
	
	public Spawner(String uniqueId, String name, ItemStack item, boolean upgraded) {
		this.uniqueId = uniqueId;
		this.name = name;
		this.item = item;
		this.upgraded = upgraded;
	}
}
