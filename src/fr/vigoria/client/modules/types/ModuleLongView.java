package fr.vigoria.client.modules.types;

import fr.vigoria.client.modules.Module;
import fr.vigoria.client.utils.Utils;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumChatFormatting;

public class ModuleLongView extends Module {

	private int previousRenderDistance;

	public ModuleLongView(int posX, int posY) {
		super("Longue vue", posX, posY, 0, 10);
		this.previousRenderDistance = -1;
	}

	@Override
	public boolean canDisplay() {
		return true;
	}

	@Override
	public void display(int width, int height, boolean edit) {
		String message = "&7Entitées autour&7: &e" + Utils.minecraft.renderGlobal.getCountTileEntitiesRendered();
		if(edit) {
			Utils.displayString(message, this.getPosX(), this.getPosY());
		}
		this.setWidth(Utils.getStringWidth(EnumChatFormatting.getTextWithoutFormattingCodes(message)));

		int renderDistance = Utils.minecraft.gameSettings.renderDistanceChunks;
		ItemStack hand = Utils.minecraft.thePlayer.inventory.getCurrentItem();
	 	if((hand != null && hand.getItem() == Items.long_view)) {
 			if(renderDistance != 2) {
 				this.previousRenderDistance = renderDistance;
 					Utils.minecraft.gameSettings.renderDistanceChunks = 2;
 			}
	 		Utils.displayString(message, this.getPosX(), this.getPosY());
 	 	} else {
 	 		if(renderDistance != this.previousRenderDistance && this.previousRenderDistance != -1) {
 	 			 Utils.minecraft.gameSettings.renderDistanceChunks = this.previousRenderDistance;
 	 			this.previousRenderDistance = -1;
 	 		}
 	 	}
	}
	
	@Override
	public boolean canMove() {
		return true;
	}

	@Override
	public void save() {
		this.getConfig().setLongViewPosX(this.getPosX());
		this.getConfig().setLongViewPosY(this.getPosY());
	}
}
