package fr.vigoria.client.utils;

import org.lwjgl.opengl.GL11;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;

public class TextRenderer {

	/*
	 *  METHODS
	 */
	
	public void renderScaledText(String text, int x, int y, float scale, int color) {
		
		GL11.glPushMatrix();
		GL11.glScalef(scale, scale, scale);
		this.renderText(text, x, y, color);
		GL11.glPopMatrix();
	}
	
	public void renderScaledCenteredText(String text, int x, int y, float scale, int color) {
		
		GL11.glPushMatrix();
		GL11.glScalef(scale, scale, scale);
		this.renderCenteredText(text, x, y, color);
		GL11.glPopMatrix();
	}
	
	public void renderText(String text, int x, int y, int color) {
		
		Gui.drawString(Minecraft.getMinecraft().fontRenderer, text, x, y, color);
	}
	
	public void renderCenteredText(String text, int x, int y, int color) {
		
		Gui.drawCenteredString(Minecraft.getMinecraft().fontRenderer, text, x, y, color);
	}
	
	public void renderCenteredTextWithSmallerText(String text, int x, int y, int color, String secondText) {
		
		this.renderCenteredText(text, x, y, color);
		this.renderScaledText(secondText, x * 2 + Minecraft.getMinecraft().fontRenderer.getStringWidth(text) + 5, y * 2 + 5, 0.5F, color);
	}
}
