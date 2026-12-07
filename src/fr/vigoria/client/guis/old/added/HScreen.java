package fr.vigoria.client.guis.old.added;

import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL12;
import fr.vigoria.client.resources.Resource;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.ResourceLocation;

public class HScreen extends GuiScreen {

	// HAIZEN SCREEN
	public static void renderPlayerWithRotation(int x, int y, int scale, float rot, EntityLivingBase entity, boolean displayName) {
		GL11.glEnable(GL11.GL_COLOR_MATERIAL);
		GL11.glPushMatrix();
		GL11.glTranslatef(x, y, 50.0F);
		GL11.glScalef(-scale, scale, scale);
		GL11.glRotatef(180.0F, 0.0F, 0.0F, 1.0F);
		float cacheYaw = entity.renderYawOffset;
		float cacheRotationYaw = entity.rotationYaw;
		float cacheRotationPitch = entity.rotationPitch;
		float cacheRotationPrevYawHead = entity.prevRotationYawHead;
		float cacheRotationHead = entity.rotationYawHead;
		GL11.glRotatef(135.0F, 0.0F, 1.0F, 0.0F);
		RenderHelper.enableStandardItemLighting();
		GL11.glRotatef(-135.0F, 0.0F, 1.0F, 0.0F);
		entity.renderYawOffset = rot;
		entity.rotationYaw = rot;
		entity.rotationPitch = 0.0F;
		entity.rotationYawHead = entity.rotationYaw;
		entity.prevRotationYawHead = entity.rotationYaw;
		GL11.glTranslatef(0.0F, entity.yOffset, 0.0F);
		RenderManager.instance.playerViewY = 180.0F;
		RenderManager.instance.renderEntityWithPosYaw(entity, 0.0D, 0.0D, 0.0D, 0.0F, 1.0F);
		entity.renderYawOffset = cacheYaw;
		entity.rotationYaw = cacheRotationYaw;
		entity.rotationPitch = cacheRotationPitch;
		entity.prevRotationYawHead = cacheRotationPrevYawHead;
		entity.rotationYawHead = cacheRotationHead;
		GL11.glPopMatrix();
		RenderHelper.disableStandardItemLighting();
		GL11.glDisable(GL12.GL_RESCALE_NORMAL);
		OpenGlHelper.setActiveTexture(OpenGlHelper.lightmapTexUnit);
		GL11.glDisable(GL11.GL_TEXTURE_2D);
		OpenGlHelper.setActiveTexture(OpenGlHelper.defaultTexUnit);
	}
	
	public void setGlColor(int color) {
		float alpha = (float) (color >> 24 & 255) / 255.0F;
		this.setGlColor(color, alpha);
	}

	public void setGlColor(int color, float transparency) {
		float red = (float)(color >> 16 & 255) / 255.0F;
		float blue = (float)(color >> 8 & 255) / 255.0F;
		float green = (float)(color & 255) / 255.0F;
		GL11.glColor4f(red, blue, green, transparency);
	}

	public static void drawIcon(Resource resource, int posX, int posY, int width, int height) {
		GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
		GL11.glDisable(GL11.GL_ALPHA_TEST);
		GL11.glEnable(GL11.GL_BLEND);
		setTexture(resource.getResource());
		drawImageSized(posX, posY, 0, 0, width, height);
		GL11.glEnable(GL11.GL_BLEND);
		GL11.glEnable(GL11.GL_ALPHA_TEST);
	}
	
	public static void drawIcon(ResourceLocation resource, int posX, int posY, int width, int height) {
		GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
		GL11.glDisable(GL11.GL_ALPHA_TEST);
		GL11.glEnable(GL11.GL_BLEND);
		setTexture(resource);
		drawImageSized(posX, posY, 0, 0, width, height);
		GL11.glEnable(GL11.GL_BLEND);
		GL11.glEnable(GL11.GL_ALPHA_TEST);
	}

	public static void drawBlurIcon(Resource resource, int posX, int posY, int width, int height) {
		GL11.glEnable(3008);
		GL11.glEnable(3042);
		setTexture(resource.getResource());
		drawImageSized(posX, posY, 0, 0, width, height);
		GL11.glDisable(3042);
		GL11.glDisable(3008);
	}

	public static void drawImageSized(int posX, int posY, int u, int v, int width, int height) {
		float scaledX = 1.0F / width;
		float scaledY = 1.0F / height;
		Tessellator tessellator = Tessellator.instance;
		tessellator.startDrawingQuads();
		tessellator.addVertexWithUV(posX + 0, posY + height, zLevel, (u + 0) * scaledX, (v + height) * scaledY);
		tessellator.addVertexWithUV(posX + width, posY + height, zLevel, (u + width) * scaledX, (v + height) * scaledY);
		tessellator.addVertexWithUV(posX + width, posY + 0, zLevel, (u + width) * scaledX, (v + 0) * scaledY);
		tessellator.addVertexWithUV(posX + 0, posY + 0, zLevel, (u + 0) * scaledX, (v + 0) * scaledY);
		tessellator.draw();
	}
}
