package fr.vigoria.client.blocks.models;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBox;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;

public class ModelFermenteur extends ModelBase {
	private final ModelRenderer bone;
	private final ModelRenderer bone3;
	private final ModelRenderer bone4;
	private final ModelRenderer bone2;

	public ModelFermenteur() {
		textureWidth = 64;
		textureHeight = 64;

		bone = new ModelRenderer(this);
		bone.setRotationPoint(0.0F, 24.0F, 0.0F);
		bone.cubeList.add(new ModelBox(bone, 30, 46, -8.0F, -11.0F, -8.0F, 2, 11, 2, 0.0F, false));
		bone.cubeList.add(new ModelBox(bone, 0, 0, -8.0F, -11.0F, -6.0F, 16, 3, 12, 0.0F, false));
		bone.cubeList.add(new ModelBox(bone, 27, 3, 8.0F, -8.0F, -6.0F, 0, 6, 12, 0.0F, false));
		bone.cubeList.add(new ModelBox(bone, 0, 22, -8.0F, -8.0F, -6.0F, 0, 6, 12, 0.0F, false));
		bone.cubeList.add(new ModelBox(bone, 0, 40, -6.0F, -8.0F, 8.0F, 12, 6, 0, 0.0F, false));
		bone.cubeList.add(new ModelBox(bone, 28, 26, -4.0F, -23.0F, -3.0F, 8, 12, 8, 0.0F, false));
		bone.cubeList.add(new ModelBox(bone, 0, 15, -4.5F, -22.0F, -3.5F, 9, 10, 9, 0.0F, false));
		bone.cubeList.add(new ModelBox(bone, 0, 0, -1.0F, -19.0F, -5.4F, 2, 5, 2, 0.0F, false));
		bone.cubeList.add(new ModelBox(bone, 36, 21, -6.0F, -11.0F, 6.0F, 12, 3, 2, 0.0F, false));
		bone.cubeList.add(new ModelBox(bone, 8, 46, 6.0F, -11.0F, -8.0F, 2, 11, 2, 0.0F, false));
		bone.cubeList.add(new ModelBox(bone, 22, 44, 6.0F, -11.0F, 6.0F, 2, 11, 2, 0.0F, false));
		bone.cubeList.add(new ModelBox(bone, 0, 46, -8.0F, -11.0F, 6.0F, 2, 11, 2, 0.0F, false));

		bone3 = new ModelRenderer(this);
		bone3.setRotationPoint(6.0F, -11.5F, 4.0F);
		bone.addChild(bone3);
		bone3.cubeList.add(new ModelBox(bone3, 0, 7, -1.0F, -0.5F, -1.0F, 2, 1, 2, 0.0F, false));
		bone3.cubeList.add(new ModelBox(bone3, 0, 7, -1.0F, -1.5F, -1.0F, 2, 1, 2, 0.0F, false));
		bone3.cubeList.add(new ModelBox(bone3, 0, 7, -1.0F, -2.5F, -1.0F, 2, 1, 2, 0.0F, false));
		bone3.cubeList.add(new ModelBox(bone3, 0, 7, 0.0F, -0.5F, 1.0F, 2, 1, 2, 0.0F, false));
		bone3.cubeList.add(new ModelBox(bone3, 0, 7, -13.0F, -0.5F, 1.0F, 2, 1, 2, 0.0F, false));

		bone4 = new ModelRenderer(this);
		bone4.setRotationPoint(-12.0F, 0.0F, -2.0F);
		bone3.addChild(bone4);
		setRotationAngle(bone4, 0.0F, 0.3927F, 0.0F);
		bone4.cubeList.add(new ModelBox(bone4, 0, 7, -1.0F, -0.5F, -1.0F, 2, 1, 2, 0.0F, false));

		bone2 = new ModelRenderer(this);
		bone2.setRotationPoint(-7.0F, 0.0F, -5.0F);
		bone.addChild(bone2);
		bone2.cubeList.add(new ModelBox(bone2, 4, 17, 14.0F, -12.0F, 2.0F, 1, 1, 1, 0.0F, false));
		bone2.cubeList.add(new ModelBox(bone2, 4, 15, 13.0F, -12.0F, 3.0F, 1, 1, 1, 0.0F, false));
		bone2.cubeList.add(new ModelBox(bone2, 0, 15, 13.0F, -12.0F, 1.0F, 1, 1, 1, 0.0F, false));
		bone2.cubeList.add(new ModelBox(bone2, 8, 4, 11.0F, -12.0F, 4.0F, 1, 1, 1, 0.0F, false));
		bone2.cubeList.add(new ModelBox(bone2, 6, 7, 11.0F, -12.0F, 3.0F, 1, 1, 1, 0.0F, false));
		bone2.cubeList.add(new ModelBox(bone2, 6, 0, 11.0F, -12.0F, 2.0F, 1, 1, 1, 0.0F, false));
		bone2.cubeList.add(new ModelBox(bone2, 8, 2, 12.0F, -12.0F, 4.0F, 1, 1, 1, 0.0F, false));
		bone2.cubeList.add(new ModelBox(bone2, 4, 10, 13.0F, -12.0F, 2.0F, 1, 1, 1, 0.0F, false));
		bone2.cubeList.add(new ModelBox(bone2, 0, 10, 12.0F, -12.0F, 2.0F, 1, 1, 1, 0.0F, false));
		bone2.cubeList.add(new ModelBox(bone2, 7, 9, 12.0F, -12.0F, 3.0F, 1, 1, 1, 0.0F, false));
		bone2.cubeList.add(new ModelBox(bone2, 0, 17, 15.0F, -11.5F, 2.0F, 1, 1, 1, 0.0F, false));
	}

	@Override
	public void render(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
		bone.render(f5);
	}

	public void setRotationAngle(ModelRenderer modelRenderer, float x, float y, float z) {
		modelRenderer.rotateAngleX = x;
		modelRenderer.rotateAngleY = y;
		modelRenderer.rotateAngleZ = z;
	}
}