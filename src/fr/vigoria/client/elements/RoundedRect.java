package fr.vigoria.client.elements;

import java.nio.IntBuffer;

import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.util.ResourceLocation;

public class RoundedRect {

	//Modes:
	// 0 = Top Left
	// 1 = Top Right
	// 2 = Bottom Left
	// 3 = Bottom Right
	public static void drawQuarterCircle(int x, int y, int radius, int mode, int color) {
		setupOverlayRendering();
		disableDefaults();
		GL11.glColor4d(getRedFromHex(color),getGreenFromHex(color),getBlueFromHex(color),getAlphaFromHex(color));
		GL11.glBegin(GL11.GL_POLYGON);
		GL11.glVertex2d(x, y);
		if(mode==0) {
			for (int i = 0; i <= 90; i++) {
				GL11.glVertex2d(x + (Math.sin((i * 3.141526D / 180)) * (radius*-1)), y + (Math.cos((i * 3.141526D / 180)) * (radius*-1)));
			}
		} else if(mode==1) {
			for (int i = 90; i <= 180; i++) {
				GL11.glVertex2d(x + (Math.sin((i * 3.141526D / 180)) * radius), y + (Math.cos((i * 3.141526D / 180)) * radius));
			}
		} else if(mode==2) {
			for (int i = 90; i <= 180; i++) {
				GL11.glVertex2d(x + (Math.sin((i * 3.141526D / 180)) * (radius*-1)), y + (Math.cos((i * 3.141526D / 180)) * (radius*-1)));
			}
		} else if(mode==3) {
			for (int i = 0; i <= 90; i++) {
				GL11.glVertex2d(x + (Math.sin((i * 3.141526D / 180)) * radius), y + (Math.cos((i * 3.141526D / 180)) * radius));
			}
		} else {
		}
		GL11.glEnd();
		//enableDefaults(); 
	}
	

	/* ##### UTILITY METHODS ##### */
	public static double getAlphaFromHex(int color) {
		return((double)((color >> 24 & 0xff) / 255F));
	}

	public static double getRedFromHex(int color) {
		return((double)((color >> 16 & 0xff) / 255F));
	}

	public static double getGreenFromHex(int color) {
		return((double)((color >> 8 & 0xff) / 255F));
	}

	public static double getBlueFromHex(int color) {
		return((double)((color & 0xff) / 255F));
	}

	public static void setupGradient() {
		GL11.glDisable(3553 /*GL_TEXTURE_2D*/);
		GL11.glEnable(3042 /*GL_BLEND*/);
		GL11.glDisable(3008 /*GL_ALPHA_TEST*/);
		GL11.glShadeModel(7425 /*GL_SMOOTH*/);
	}

	public static void unsetupGradient() {
		GL11.glShadeModel(7424 /*GL_FLAT*/);
		GL11.glDisable(3042 /*GL_BLEND*/);
		GL11.glEnable(3008 /*GL_ALPHA_TEST*/);
		GL11.glEnable(3553 /*GL_TEXTURE_2D*/);
	}

	public static void setupOverlayRendering() {
		ScaledResolution scaledResolution = new ScaledResolution(Minecraft.getMinecraft(), Minecraft.getMinecraft().displayWidth, Minecraft.getMinecraft().displayHeight);
		GL11.glClear(256);
		GL11.glMatrixMode(GL11.GL_PROJECTION);
		GL11.glLoadIdentity();
		GL11.glOrtho(0.0D, scaledResolution.getScaledWidth(), scaledResolution.getScaledHeight(), 0.0D, 1000D, 3000D);
		GL11.glMatrixMode(5888 /*GL_MODELVIEW0_ARB*/);
		GL11.glLoadIdentity();
		GL11.glTranslatef(0.0F, 0.0F, -2000F);
		//GL11.glScalef(Minecraft.getMinecraft().gameSettings.guiScale, Minecraft.getMinecraft().gameSettings.guiScale, Minecraft.getMinecraft().gameSettings.guiScale);
	}

	public static void disableDefaults() {
		GL11.glEnable(GL11.GL_BLEND);
		GL11.glDisable(GL11.GL_LIGHTING);
		GL11.glDisable(GL11.GL_TEXTURE_2D);
	}
	
	public static void enableDefaults() {
		GL11.glDisable(GL11.GL_BLEND);
		GL11.glEnable(GL11.GL_TEXTURE_2D);
		GL11.glEnable(GL11.GL_LIGHTING);
	}
	
	public static void disableLighting() {
		GL11.glDisable(GL11.GL_LIGHTING);
	}
}