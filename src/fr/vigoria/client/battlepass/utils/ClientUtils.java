package fr.vigoria.client.battlepass.utils;

import java.util.Iterator;
import java.util.List;
import java.util.Random;

import com.google.common.collect.Lists;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL12;

import fr.vigoria.client.resources.Resource;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;

public class ClientUtils extends Gui
{
	private static Minecraft minecraft;
	private static int mouseX;
	private static int mouseY;
	private static int defaultTextColor = 16777215;

	private static ItemStack itemActivationItem;
	private static int itemActivationTicks;
	private static float itemActivationOffX;
	private static float itemActivationOffY;
	private static final Random random = new Random();

	static {
		ClientUtils.minecraft = Minecraft.getMinecraft();
	}

	public static void drawSizedString(final String value, final int posX, final int posY, boolean font, float size) {
		if(font) {
			GL11.glPushMatrix();
			GL11.glScalef(size, size, size);
			minecraft.fontRenderer.drawStringWithShadow(color(value) + "§r", (int)(posX / size), (int)(posY / size), defaultTextColor);
			GL11.glPopMatrix();
		} else {
			GL11.glPushMatrix();
			GL11.glScalef(size, size, size);
			minecraft.fontRenderer.drawString(color(value) + "§r", (int)(posX / size), (int)(posY / size), defaultTextColor);
			GL11.glPopMatrix();
		}
	}

	public static void drawCenteredSizedString(final String value, final int posX, final int posY, boolean font, float size) {
		if(font) {
			GL11.glPushMatrix();
			GL11.glScalef(size, size, size);
			minecraft.fontRenderer.drawStringWithShadow(value + "§r", (int)(posX / size) - minecraft.fontRenderer.getStringWidth(value) / 2, (int)(posY / size), defaultTextColor);
			GL11.glPopMatrix();
		} else {
			GL11.glPushMatrix();
			GL11.glScalef(size, size, size);
			minecraft.fontRenderer.drawString(value + "§r", (int)(posX / size) - minecraft.fontRenderer.getStringWidth(value) / 2, (int)(posY / size), defaultTextColor);
			GL11.glPopMatrix();
		}
	}

	public static void drawCenteredSizedString(final String value, final int posX, final int posY, boolean font, float size, int color) {
		if(font) {
			GL11.glPushMatrix();
			GL11.glScalef(size, size, size);
			minecraft.fontRenderer.drawStringWithShadow(value + "§r", (int)(posX / size) - minecraft.fontRenderer.getStringWidth(value) / 2, (int)(posY / size), color);
			GL11.glPopMatrix();
		} else {
			GL11.glPushMatrix();
			GL11.glScalef(size, size, size);
			minecraft.fontRenderer.drawString(value + "§r", (int)(posX / size) - minecraft.fontRenderer.getStringWidth(value) / 2, (int)(posY / size), color);
			GL11.glPopMatrix();
		}
	}

	public static void displayIcon(int color, Resource type, float posX, float posY, float width, float height) {
		setGlColor(color);
		displayIcon(type, posX, posY, width, height);
	}

	public static void displayIcon(Resource type, float posX, float posY, float width, float height) {
		GL11.glEnable(3008);
		GL11.glEnable(3042);
		OpenGlHelper.glBlendFunc(770, 771, 1, 0);
		setTexture(type);
		displayImageSized(posX, posY, 0, 0, width, height);
		GL11.glDisable(3042);
		GL11.glDisable(3008);
	}

	public static void renderPlayer(EntityLivingBase entity, int posX, int poxY, int entitySize, float posViewX, float posViewY) {
		GL11.glEnable(GL11.GL_COLOR_MATERIAL);
		GL11.glPushMatrix();
		GL11.glTranslatef((float) posX, (float) poxY, 50.0F);
		GL11.glScalef((float) (-entitySize), (float) entitySize, (float) entitySize);
		GL11.glRotatef(180.0F, 0.0F, 0.0F, 1.0F);
		float yawOffset = entity.renderYawOffset;
		float yaw = entity.rotationYaw;
		float pitch = entity.rotationPitch;
		float rotationYawHead = entity.prevRotationYawHead;
		float yawHead = entity.rotationYawHead;
		GL11.glRotatef(135.0F, 0.0F, 1.0F, 0.0F);
		RenderHelper.enableStandardItemLighting();
		GL11.glRotatef(-135.0F, 0.0F, 1.0F, 0.0F);
		GL11.glRotatef(-((float) Math.atan((double) (posViewY / 40.0F))) * 20.0F, 1.0F, 0.0F, 0.0F);
		entity.renderYawOffset = (float) Math.atan((double) (posViewX / 40.0F)) * 20.0F;
		entity.rotationYaw = (float) Math.atan((double) (posViewX / 40.0F)) * 40.0F;
		entity.rotationPitch = -((float) Math.atan((double) (posViewY / 40.0F))) * 20.0F;
		entity.rotationYawHead = entity.rotationYaw;
		entity.prevRotationYawHead = entity.rotationYaw;
		GL11.glTranslatef(0.0F, 0.0F, 0.0F);
		RenderManager.instance.playerViewY = 180.0F;
		RenderManager.instance.func_147940_a(entity, 0.0D, 0.0D, 0.0D, 0.0F, 1.0F);
		entity.renderYawOffset = yawOffset;
		entity.rotationYaw = yaw;
		entity.rotationPitch = pitch;
		entity.prevRotationYawHead = rotationYawHead;
		entity.rotationYawHead = yawHead;
		GL11.glPopMatrix();
		RenderHelper.disableStandardItemLighting();
		GL11.glDisable(GL12.GL_RESCALE_NORMAL);
		OpenGlHelper.setActiveTexture(OpenGlHelper.lightmapTexUnit);
		GL11.glDisable(GL11.GL_TEXTURE_2D);
		OpenGlHelper.setActiveTexture(OpenGlHelper.defaultTexUnit);
	}

	public static String color(String textToTranslate) {
		char[] b = textToTranslate.toCharArray();

		for (int i = 0; i < b.length - 1; i++)
		{
			if (b[i] == '&' && "0123456789AaBbCcDdEeFfKkLlMmNnOoRr".indexOf(b[i + 1]) > -1)
			{
				b[i] = '\u00a7';
				b[i + 1] = Character.toLowerCase(b[i + 1]);
			}
		}
		return new String(b);
	}

	public static void setMousePositions(final int posX, final int posY) {
		ClientUtils.mouseX = posX;
		ClientUtils.mouseY = posY;
	}

	public static int getMouseX() {
		return ClientUtils.mouseX;
	}

	public static int getMouseY() {
		return ClientUtils.mouseY;
	}

	public static int getStringWidth(final String value) {
		return ClientUtils.minecraft.fontRenderer.getStringWidth(value);
	}

	public static String toStringOnOff(boolean value) {
		return value ? "§aON" : "§cOFF";
	}

	public static String toStringOnOffNoColor(boolean value) {
		return value ? "ON" : "OFF";
	}

	public static void setTexture(Resource resources) {
		minecraft.getTextureManager().bindTexture(resources.getResource());
	}

	public static void displayImageSized(float posX, float posY, int u, int v, float width, float height) {
		float scaledX = 1.0F / width;
		float scaledY = 1.0F / height;
		Tessellator tessellator = Tessellator.instance;
		tessellator.startDrawingQuads();
		tessellator.addVertexWithUV(posX, posY + height, 0.0D, u * scaledX, (v + height) * scaledY);
		tessellator.addVertexWithUV(posX + width, posY + height, 0.0D, (u + width) * scaledX, (v + height) * scaledY);
		tessellator.addVertexWithUV(posX + width, posY, 0.0D, (u + width) * scaledX, v * scaledY);
		tessellator.addVertexWithUV(posX, posY, 0.0D, u * scaledX, v * scaledY);
		tessellator.draw();
	}

	public static void displayGradientColor(final int posX, final int posY, final int width, final int height, final int firstColor, final int secondColor) {
		final float firstAlpha = (firstColor >> 24 & 0xFF) / 255.0f;
		final float firstRed = (firstColor >> 16 & 0xFF) / 255.0f;
		final float firstBlue = (firstColor >> 8 & 0xFF) / 255.0f;
		final float firstGreen = (firstColor & 0xFF) / 255.0f;
		final float secondAlpha = (secondColor >> 24 & 0xFF) / 255.0f;
		final float secondRed = (secondColor >> 16 & 0xFF) / 255.0f;
		final float secondBlue = (secondColor >> 8 & 0xFF) / 255.0f;
		final float secondGreen = (secondColor & 0xFF) / 255.0f;
		GL11.glDisable(GL11.GL_TEXTURE_2D);
		GL11.glEnable(GL11.GL_BLEND);
		GL11.glDisable(GL11.GL_ALPHA_TEST);
		OpenGlHelper.glBlendFunc(770, 771, 1, 0);
		GL11.glShadeModel(GL11.GL_SMOOTH);
		final Tessellator tessellator = Tessellator.instance;
		tessellator.startDrawingQuads();
		tessellator.setColorRGBA_F(firstRed, firstBlue, firstGreen, firstAlpha);
		tessellator.addVertex(width, posY, 0.0);
		tessellator.addVertex(posX, posY, 0.0);
		tessellator.setColorRGBA_F(secondRed, secondBlue, secondGreen, secondAlpha);
		tessellator.addVertex(posX, height, 0.0);
		tessellator.addVertex(width, height, 0.0);
		tessellator.draw();
		GL11.glShadeModel(GL11.GL_FLAT);
		GL11.glDisable(GL11.GL_BLEND);
		GL11.glEnable(GL11.GL_ALPHA_TEST);
		GL11.glEnable(GL11.GL_TEXTURE_2D);
	}

	public static void displayRoundedGradientColor(final int posX, final int posY, final int width, final int height, final int firstColor, final int secondColor) {
		final float firstAlpha = (firstColor >> 24 & 0xFF) / 255.0f;
		final float firstRed = (firstColor >> 16 & 0xFF) / 255.0f;
		final float firstBlue = (firstColor >> 8 & 0xFF) / 255.0f;
		final float firstGreen = (firstColor & 0xFF) / 255.0f;
		final float secondAlpha = (secondColor >> 24 & 0xFF) / 255.0f;
		final float secondRed = (secondColor >> 16 & 0xFF) / 255.0f;
		final float secondBlue = (secondColor >> 8 & 0xFF) / 255.0f;
		final float secondGreen = (secondColor & 0xFF) / 255.0f;
		GL11.glDisable(GL11.GL_TEXTURE_2D);
		GL11.glEnable(GL11.GL_BLEND);
		GL11.glDisable(GL11.GL_ALPHA_TEST);
		OpenGlHelper.glBlendFunc(770, 771, 1, 0);
		GL11.glShadeModel(GL11.GL_SMOOTH);
		final Tessellator tessellator = Tessellator.instance;
		tessellator.startDrawingQuads();
		tessellator.setColorRGBA_F(firstRed, firstBlue, firstGreen, firstAlpha);
		tessellator.addVertex(width, posY, 0.0);
		tessellator.addVertex(posX, posY, 0.0);
		tessellator.setColorRGBA_F(secondRed, secondBlue, secondGreen, secondAlpha);
		tessellator.addVertex(posX, height, 0.0);
		tessellator.addVertex(width, height, 0.0);
		tessellator.draw();
		GL11.glShadeModel(GL11.GL_FLAT);
		GL11.glDisable(GL11.GL_BLEND);
		GL11.glEnable(GL11.GL_ALPHA_TEST);
		GL11.glEnable(GL11.GL_TEXTURE_2D);
	}

	public static void displayImageSized(final int posX, final int posY, final int u, final int v, final int width, final int height) {
		final float scaledX = 1.0f / width;
		final float scaledY = 1.0f / height;
		final Tessellator tessellator = Tessellator.instance;
		tessellator.startDrawingQuads();
		tessellator.addVertexWithUV(posX, posY + height, 0.0, u * scaledX, (v + height) * scaledY);
		tessellator.addVertexWithUV(posX + width, posY + height, 0.0, (u + width) * scaledX, (v + height) * scaledY);
		tessellator.addVertexWithUV(posX + width, posY, 0.0, (u + width) * scaledX, v * scaledY);
		tessellator.addVertexWithUV(posX, posY, 0.0, u * scaledX, v * scaledY);
		tessellator.draw();
	}

	public static int getColor(int red, int green, int blue, int alpha) {
		return ((alpha * 65536 * 256) + (red * 65536) + (green * 256) + blue);
	}

	public static  void setGlColor(int color) {
		float alpha = (float) (color >> 24 & 255) / 255.0F;
		setGlColor(color, alpha);
	}

	public static void setGlColor(int color, float transparency) {
		float red = (float) (color >> 16 & 255) / 255.0F;
		float blue = (float) (color >> 8 & 255) / 255.0F;
		float green = (float) (color & 255) / 255.0F;
		GL11.glColor4f(red, blue, green, transparency);
	}

	public static List<String> truncateText(String text, int maxLength) {
		String[] split = text.split(" ");
		List<String> result = Lists.newArrayListWithCapacity(split.length);
		String sentence = "";
		String[] var5 = split;
		int var6 = split.length;

		for(int var7 = 0; var7 < var6; ++var7) {
			String word = var5[var7];
			if (sentence.length() + word.length() + 1 >= maxLength) {
				result.add(sentence);
				sentence = "";
			}

			sentence = sentence + word + " ";
		}

		result.add(sentence);
		return result;
	}

	public static List<String> truncateText(List<String> lines, int maxLength) {
		List<String> finalLines = Lists.newArrayList();
		Iterator var3 = lines.iterator();

		while(var3.hasNext()) {
			String line = (String)var3.next();
			List<String> multipliedLines = truncateText(line, maxLength);
			finalLines.addAll(multipliedLines);
		}

		return finalLines;
	}


	public static boolean isInteger(String string) {
		boolean isInteger = true;
		try {
			Integer.parseInt(string);
		} catch (NumberFormatException exception) {
			isInteger = false;
		}
		return isInteger;
	}
}
