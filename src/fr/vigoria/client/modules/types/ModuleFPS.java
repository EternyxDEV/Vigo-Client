package fr.vigoria.client.modules.types;

import fr.vigoria.client.modules.Module;
import fr.vigoria.client.utils.Utils;
import net.minecraft.client.Minecraft;
import net.minecraft.util.EnumChatFormatting;

public class ModuleFPS extends Module {

	private final String value;

	public ModuleFPS(String value, int posX, int posY) {
		super("FPS", posX, posY, 15, 10);
		this.value = value;
	}

	@Override
	public boolean canDisplay() {
		return this.getConfig().isEnableFPS();
	}

	@Override
	public void display(int width, int height, boolean edit) {
		int fps = Minecraft.debugFPS;
		String displayValue = this.getFpsColor(fps).toString() + fps + " " + this.value.replace('&', '\u00a7');
		this.setWidth(Utils.getStringWidth(EnumChatFormatting.getTextWithoutFormattingCodes(displayValue)));
		Utils.displayString(displayValue, this.getPosX(), this.getPosY());
	}

	private EnumChatFormatting getFpsColor(int fps) {
		if (fps <= 20) return EnumChatFormatting.DARK_RED;   // &4
		if (fps <= 40) return EnumChatFormatting.RED;        // &c
		if (fps <= 60) return EnumChatFormatting.GREEN;      // &a
		return EnumChatFormatting.DARK_GREEN;                // &2
	}

	@Override
	public void save() {
		this.getConfig().setFpsDisplayPosX(this.getPosX());
		this.getConfig().setFpsDisplayPosY(this.getPosY());
	}

	@Override
	public boolean canMove() {
		return true;
	}
}