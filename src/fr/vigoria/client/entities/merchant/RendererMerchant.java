package fr.vigoria.client.entities.merchant;

import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.entity.Entity;
import net.minecraft.util.ResourceLocation;
import fr.vigoria.client.resources.Resource;

public class RendererMerchant extends RenderLiving {

	public RendererMerchant() {
		super(new ModelMerchant(), 2.0f);
	}

	protected ResourceLocation getEntityTexture(Entity entity) {
		return Resource.MAYA.getResource();
	}
}
