package fr.vigoria.client.entities.scorpion;

import org.lwjgl.opengl.GL11;

import fr.vigoria.client.resources.Resource;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.ResourceLocation;

public class RenderScorpion extends RenderLiving {

    public RenderScorpion() {
        super(new ModelScorpion(), 0.5f);
    }

    @Override
    protected ResourceLocation getEntityTexture(Entity entity) {
        return Resource.SCORPION.getResource();
    }
    
    @Override
    protected void preRenderCallback(EntityLivingBase entityLivingBase, float param) {
    	GL11.glScaled(3, 3, 3);
        GL11.glPushMatrix();
        GL11.glPopMatrix();
        GL11.glScalef(0.48F, 0.48F, 0.48F);
    }
}