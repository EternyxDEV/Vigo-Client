package fr.vigoria.client.entities.pirate.boss;

import fr.vigoria.client.resources.Resource;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.entity.Entity;
import net.minecraft.util.ResourceLocation;

public class RendererPirateBoss extends RenderLiving {

	public RendererPirateBoss() {
		super(new ModelPirateBoss(), 2.0f);
	}

	protected ResourceLocation getEntityTexture(Entity entity) {
		return Resource.PIRATE_BOSS.getResource();
	}
}
