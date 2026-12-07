package fr.vigoria.client.elements;

import java.awt.Color;
import java.util.List;

import org.lwjgl.opengl.GL11;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;

public class EmoticonButton extends GuiButton {

	private int color, mode;
	private List<String> hoveringText = null;

	public EmoticonButton(final int id, final int x, final int y, final int width, final int height, int color, int mode, List<String> hoveringText) {
		super(id, x, y, width, height, "");
		this.id = id;
		this.hoveringText = hoveringText;
		this.color = color;
		this.mode = mode;
	}

	public EmoticonButton(final int id, final int x, final int y, final int width, final int height, int color, int mode) {
		super(id, x, y, width, height, "");
		this.id = id;
		this.color = color;
		this.mode = mode;
	}

	@Override
	public void drawButton(final Minecraft minecraft, final int mouseX, final int mouseY) {
		final FontRenderer font = minecraft.fontRenderer;
		final boolean isHovered = mouseX >= this.field_146128_h && mouseY >= this.field_146129_i && mouseX < this.field_146128_h + field_146120_f && mouseY < this.field_146129_i + field_146121_g;

		GL11.glColor4f((float)1.0F, (float)1.0F, (float)1.0F, (float)1.0F);
		int finalColor = isHovered ? new Color(253, 254, 254, 150).getRGB() : this.color;
		// DEBUG (FOR PLACE BUTTON CORRETLY, SYSTEM IS BAD LOL)
		//this.drawRect(this.field_146128_h, this.field_146129_i, this.field_146128_h + this.width, this.field_146129_i + this.height, finalColor);
		//RoundedRect.drawRoundedRect(this.field_146128_h, this.field_146129_i, this.field_146128_h + this.width, this.field_146129_i + this.height, 3, finalColor);
		// DRAW
		RoundedRect.drawQuarterCircle(GuiScreen.getSplitWidth(), GuiScreen.getSplitHeight(), 80, this.mode, finalColor);

		if ((isHovered) && (this.hoveringText != null)) {
			drawHoveringText(hoveringText, mouseX, this.field_146128_h, Minecraft.getMinecraft().fontRenderer, this.field_146129_i, mouseY);
		}
	}
}
