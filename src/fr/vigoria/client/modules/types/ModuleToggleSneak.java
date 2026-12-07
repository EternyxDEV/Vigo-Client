package fr.vigoria.client.modules.types;

import fr.vigoria.client.modules.Module;
import fr.vigoria.client.utils.Utils;
import net.minecraft.util.EnumChatFormatting;

public class ModuleToggleSneak extends Module {
	private final String value;

	public ModuleToggleSneak(String value, int posX, int posY) {
		super("ToggleSneak", posX, posY, 15, 11);
		this.value = value;
	}

	@Override
	public boolean canDisplay() {
		return this.getConfig().isEnableToggleSneak() && this.getConfig().isEnableOtherHud();
	}

	@Override
	public void display(int width, int height, boolean edit) {
		String displayValue = this.value + Utils.toStringOnOff(this.getConfig().isEnableToggleSneak());
		this.setWidth(Utils.getStringWidth(EnumChatFormatting.getTextWithoutFormattingCodes(displayValue)));
		Utils.displayString(displayValue, this.getPosX(), this.getPosY());
	}
	
	@Override
	public void save() {
		this.getConfig().setToggleSneakPosX(this.getPosX());
		this.getConfig().setToggleSneakPosY(this.getPosY());
	}
	
	@Override
	public boolean canMove() {
		return true;
	}
}
