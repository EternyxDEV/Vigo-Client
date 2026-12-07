package fr.vigoria.client.blocks.generator;

import fr.vigoria.client.utils.Colors;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.Entity;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;

public class StringEntityRender extends Render {

    protected double far = 1.0D;
    protected double _d = 1.0D;
    private Minecraft mc;
    private String toDisplay;
    private double x;
    private double y;
    private double z;
    private double l;
    private double distance;
    private float red;
    private float green;
    private float blue;


    public StringEntityRender(Minecraft mc, String toDisplay, int x, int y, int z, int color) {
        this.mc = mc;
        this.toDisplay = toDisplay;
        this.x = x;
        this.y = y;
        this.z = z;
        this.red = (color >> 16 & 0xFF) / 255.0F;
        this.green = (color >> 8 & 0xFF) / 255.0F;
        this.blue = (color & 0xFF) / 255.0F;;
    }

    private void init() {
        double scale = 1;
        this.x = (this.x * scale - RenderManager.renderPosX + 0.5D);
        this.z = (this.z * scale - RenderManager.renderPosZ + 0.5D);
        this.y = (this.y - RenderManager.renderPosY + 0.5D);
        this.l = (this.distance = Math.sqrt(this.x * this.x + this.z * this.z + this.y * this.y));
        double d;
        if (this.l > this.far) {
            d = this.far / this.l;
            this.x *= d;
            this.z *= d;
            this.y *= d;
            this.l = this.far;
        }
    }

    @Override
    public void doRender(Entity p_76986_1_, double p_76986_2_, double p_76986_4_, double p_76986_6_, float p_76986_8_, float p_76986_9_) {
        if (this.toDisplay.isEmpty()) {
            return;
        }
        this.far = (this.mc.gameSettings.renderDistanceChunks * 12.8D);
        this._d = (1.6D / this.far);
        this.init();
        FontRenderer fontrenderer = this.getFontRendererFromRenderManager();
        this.mc.entityRenderer.disableLightmap(0.0D);
        GL11.glDisable(2896);
        GL11.glDisable(2912);
        int func = GL11.glGetInteger(3009);
        float ref = GL11.glGetFloat(3010);
        GL11.glAlphaFunc(516, 0.0F);
        GL11.glPushMatrix();
        double scale = (this.l * 0.1D + 1.0D) * 0.02666666666666667D;
        float alpha = (float) Math.max(0.0D, 1.0D - this.distance * this._d);
        int slideY = 0;
        GL11.glTranslated(this.x, this.y, this.z);
        GL11.glRotatef(-this.renderManager.playerViewY, 0.0F, 1.0F, 0.0F);
        GL11.glRotatef(this.mc.gameSettings.thirdPersonView == 2 ? -this.renderManager.playerViewX : this.renderManager.playerViewX, 1.0F, 0.0F, 0.0F);
        GL11.glScaled(-scale, -scale, scale);
        GL11.glEnable(3042);
        GL11.glBlendFunc(770, 771);
        int j = fontrenderer.getStringWidth(this.toDisplay) >> 1;
        Tessellator tessellator = Tessellator.instance;

        if (j != 0) {
            alpha = (float) Math.min(1.0D, Math.max(0.0D, 1.0D + this._d * 900.0D - this.distance * this._d));
            GL11.glDisable(3553);
            GL11.glEnable(2929);
            GL11.glDepthMask(false);
            if (this.distance < this.far) {
                GL11.glDepthMask(true);
            }
            GL11.glEnable(32823);
            GL11.glPolygonOffset(1.0F, 3.0F);
            tessellator.startDrawingQuads();
            tessellator.setColorRGBA_F(this.red, this.green, this.blue, 0.5F);
            tessellator.addVertex(-j - 2, slideY - 2, 0.0D);
            tessellator.addVertex(-j - 2, slideY + 9, 0.0D);
            tessellator.addVertex(j + 2, slideY + 9, 0.0D);
            tessellator.addVertex(j + 2, slideY - 2, 0.0D);
            tessellator.draw();
            GL11.glPolygonOffset(1.0F, 1.0F);
            tessellator.startDrawingQuads();
            tessellator.setColorRGBA_F(0.0F, 0.0F, 0.0F, 0.15F);
            tessellator.addVertex(-j - 1, slideY - 1, 0.0D);
            tessellator.addVertex(-j - 1, slideY + 8, 0.0D);
            tessellator.addVertex(j + 1, slideY + 8, 0.0D);
            tessellator.addVertex(j + 1, slideY - 1, 0.0D);
            tessellator.draw();

            GL11.glDisable(2929);
            GL11.glDepthMask(false);
            GL11.glPolygonOffset(1.0F, 7.0F);
            tessellator.startDrawingQuads();
            tessellator.setColorRGBA_F(this.red, this.green, this.blue, 0.15F);
            tessellator.addVertex(-j - 2, slideY - 2, 0.0D);
            tessellator.addVertex(-j - 2, slideY + 9, 0.0D);
            tessellator.addVertex(j + 2, slideY + 9, 0.0D);
            tessellator.addVertex(j + 2, slideY - 2, 0.0D);
            tessellator.draw();
            GL11.glPolygonOffset(1.0F, 5.0F);
            tessellator.startDrawingQuads();
            tessellator.setColorRGBA_F(0.0F, 0.0F, 0.0F, 0.15F);
            tessellator.addVertex(-j - 1, slideY - 1, 0.0D);
            tessellator.addVertex(-j - 1, slideY + 8, 0.0D);
            tessellator.addVertex(j + 1, slideY + 8, 0.0D);
            tessellator.addVertex(j + 1, slideY - 1, 0.0D);
            tessellator.draw();

            GL11.glDisable(32823);
            GL11.glEnable(3553);
            GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
            fontrenderer.drawString(this.toDisplay, -j, slideY, Colors.WHITE.getLightValue());
            GL11.glEnable(2929);
            GL11.glDepthMask(true);
        }
        GL11.glDisable(3042);
        GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
        GL11.glEnable(3553);
        GL11.glPopMatrix();

        GL11.glAlphaFunc(func, ref);
        GL11.glEnable(2912);
        GL11.glEnable(2896);
        this.mc.entityRenderer.enableLightmap(0.0D);
        this.shadowSize = 0.0F;
    }

    @Override
    protected ResourceLocation getEntityTexture(Entity p_110775_1_) {
        return null;
    }
}
