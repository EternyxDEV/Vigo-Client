package fr.vigoria.client.casino.types.rps;

import fr.vigoria.client.resources.Resource;
import lombok.Getter;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;

@Getter
public enum RpsPlayType {

	ROCK("&7&lPierre", new ItemStack(Blocks.stone), Resource.BUTTON_RPS_ROCK, Resource.BUTTON_RPS_ROCK_HOVER),
	PAPER("&f&lFeuille", new ItemStack(Items.paper), Resource.BUTTON_RPS_PAPER, Resource.BUTTON_RPS_PAPER_HOVER),
	SCISSORS("&e&lCiseaux", new ItemStack(Items.shears), Resource.BUTTON_RPS_SCISSORS, Resource.BUTTON_RPS_SCISSORS_HOVER)
	;

	private final String name;
	private final ItemStack item;
	private final Resource resource, hoverResource;
	
	RpsPlayType(String name, ItemStack item, Resource resource, Resource hoverResource) {
		this.name = name;
		this.item = item;
		this.resource = resource;
		this.hoverResource = hoverResource;
	}
}
