package fr.vigoria.client.entities.skeletondamn;

import org.lwjgl.opengl.GL11;

import fr.vigoria.client.resources.Resource;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.ResourceLocation;

public class RenderSkeletonDamn extends RenderLiving {

    public RenderSkeletonDamn() {
        super(new ModelSkeletonDamn(), 0.5f);
    }

    @Override
    protected ResourceLocation getEntityTexture(Entity entity) {
        return Resource.SKELETONDAMN.getResource();
    }
    
    @Override
    protected void preRenderCallback(EntityLivingBase entityLivingBase, float param) {
    	GL11.glScaled(3, 3, 3);
        GL11.glPushMatrix();
        GL11.glPopMatrix();
        GL11.glScalef(0.30F, 0.30F, 0.30F);
    }
}