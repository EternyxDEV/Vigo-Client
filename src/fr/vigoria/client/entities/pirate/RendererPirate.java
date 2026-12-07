package fr.vigoria.client.entities.pirate;

import fr.vigoria.client.entities.maya.ModelMaya;
import fr.vigoria.client.resources.Resource;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.entity.Entity;
import net.minecraft.util.ResourceLocation;

public class RendererPirate extends RenderLiving {

	public RendererPirate() {
		super(new ModelPirate(), 2.0f);
	}

	protected ResourceLocation getEntityTexture(Entity entity) {
		return Resource.PIRATE.getResource();
	}
}
