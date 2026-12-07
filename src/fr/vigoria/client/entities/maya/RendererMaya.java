package fr.vigoria.client.entities.maya;

import fr.vigoria.client.resources.Resource;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.entity.Entity;
import net.minecraft.util.ResourceLocation;

public class RendererMaya extends RenderLiving {

	public RendererMaya() {
		super(new ModelMaya(), 2.0f);
	}

	protected ResourceLocation getEntityTexture(Entity entity) {
		return Resource.MAYA.getResource();
	}
}
