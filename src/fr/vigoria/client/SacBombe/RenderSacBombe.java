package fr.vigoria.client.SacBombe;


import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderManager;
import org.lwjgl.opengl.GL11;
import net.minecraft.entity.Entity;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;

public class RenderSacBombe extends Render
{
    private static final ResourceLocation C4Textures = new ResourceLocation("textures/vigoria/cosmetics/sac_bombe_pirate.png");

    ModelSacBombe model = new ModelSacBombe();

    public RenderSacBombe() {
    }


    protected void preRenderCallback(EntitySacBombe par1EntityGhost, float par2) {
        GL11.glScalef(1.0F, 1.0F, 1.0F);
    }



    @Override
    public void doRender(Entity p_76986_1_, double p_76986_2_, double p_76986_4_, double p_76986_6_, float p_76986_8_, float p_76986_9_) {
        GL11.glPushMatrix();
        GL11.glTranslatef((float)p_76986_2_ + 0.5F, (float)p_76986_4_ + 0.65F, (float)p_76986_6_ + 0.5F);
        GL11.glRotatef(180.0F - p_76986_8_, 0.0F, 1.0F, 0.0F);

        float var10 = -p_76986_1_.rotationPitch;
        float var11 = -p_76986_1_.rotationPitch;

        if (var11 < 0.0F) {
            var11 = 0.0F;
        }

        if (var10 > 0.0F) {
            GL11.glRotatef(MathHelper.sin(var10) * var10 * var11 / 10.0F, 1.0F, 0.0F, 0.0F);
        }

        float o = 0.625F;
        GL11.glScalef(o, -o, -o);
        this.bindTexture(C4Textures);

        this.bindTexture(C4Textures);
        this.model.render(p_76986_1_, 0, 0, 0, 0, 0, 0.0625F);

        GL11.glPopMatrix();
    }


    @Override
    protected ResourceLocation getEntityTexture(Entity p_110775_1_) {
        return C4Textures;
    }
}