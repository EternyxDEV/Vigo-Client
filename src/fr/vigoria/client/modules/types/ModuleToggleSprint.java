package fr.vigoria.client.modules.types;

import fr.vigoria.client.modules.Module;
import fr.vigoria.client.utils.Utils;
import net.minecraft.util.EnumChatFormatting;

public class ModuleToggleSprint extends Module {
	private final String value;

	public ModuleToggleSprint(String value, int posX, int posY) {
		super("ToggleSprint", posX, posY, 15, 10);
		this.value = value;
	}

	@Override
	public boolean canDisplay() {
		// This module shows the feature's state, so keep it visible when Sprint is off too.
		return true;
	}

	@Override
	public void display(int width, int height, boolean edit) {
		String displayValue = this.value + Utils.toStringOnOff(this.getConfig().isEnableToggleSprint());
		this.setWidth(Utils.getStringWidth(EnumChatFormatting.getTextWithoutFormattingCodes(displayValue)));
		Utils.displayString(displayValue, this.getPosX(), this.getPosY());
	}
	
	@Override
	public void save() {
		this.getConfig().setToggleSprintPosX(this.getPosX());
		this.getConfig().setToggleSprintPosY(this.getPosY());
	}
	
	@Override
	public boolean canMove() {
		return true;
	}
}
