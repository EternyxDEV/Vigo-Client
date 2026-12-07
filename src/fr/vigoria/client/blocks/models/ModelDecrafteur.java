package fr.vigoria.client.blocks.models;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBox;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;

public class ModelDecrafteur extends ModelBase {
	private final ModelRenderer bone;
	private final ModelRenderer bone3;
	private final ModelRenderer bone2;
	private final ModelRenderer bone4;
	private final ModelRenderer bone5;

	public ModelDecrafteur() {
		textureWidth = 64;
		textureHeight = 64;

		bone = new ModelRenderer(this);
		bone.setRotationPoint(0.0F, 24.0F, 0.0F);
		bone.cubeList.add(new ModelBox(bone, 0, 11, -6.0F, -4.0F, -3.0F, 12, 2, 6, 0.0F, false));
		bone.cubeList.add(new ModelBox(bone, 0, 0, -6.0F, -13.0F, -4.0F, 14, 3, 8, 0.0F, false));
		bone.cubeList.add(new ModelBox(bone, 26, 24, -6.0F, -10.0F, -4.0F, 14, 5, 0, 0.0F, false));
		bone.cubeList.add(new ModelBox(bone, 20, 19, -6.0F, -10.0F, 4.0F, 14, 5, 0, 0.0F, false));
		bone.cubeList.add(new ModelBox(bone, 0, 27, 8.0F, -10.0F, -4.0F, 0, 5, 8, 0.0F, false));
		bone.cubeList.add(new ModelBox(bone, 0, 19, -10.0F, -12.0F, -3.0F, 7, 3, 6, 0.0F, false));
		bone.cubeList.add(new ModelBox(bone, 32, 31, 3.0F, -2.0F, -4.0F, 3, 2, 8, 0.0F, false));
		bone.cubeList.add(new ModelBox(bone, 18, 29, -6.0F, -2.0F, -4.0F, 3, 2, 8, 0.0F, false));
		bone.cubeList.add(new ModelBox(bone, 36, 0, -3.0F, -10.0F, -1.5F, 6, 4, 3, 0.0F, false));
		bone.cubeList.add(new ModelBox(bone, 0, 28, -4.0F, -6.0F, -2.5F, 8, 2, 5, 0.0F, false));

		bone3 = new ModelRenderer(this);
		bone3.setRotationPoint(1.5F, -13.5F, 0.0F);
		bone.addChild(bone3);
		setRotationAngle(bone3, 0.0F, -0.7854F, 0.0F);
		bone3.cubeList.add(new ModelBox(bone3, 36, 11, -0.5F, -0.5F, -4.0F, 1, 1, 6, 0.0F, false));
		bone3.cubeList.add(new ModelBox(bone3, 33, 41, -2.5F, -1.5F, 2.0F, 5, 2, 2, 0.0F, false));

		bone2 = new ModelRenderer(this);
		bone2.setRotationPoint(-11.0F, -10.0F, 0.0F);
		bone.addChild(bone2);
		bone2.cubeList.add(new ModelBox(bone2, 25, 41, -1.0F, -3.0F, -2.0F, 2, 3, 4, 0.0F, false));

		bone4 = new ModelRenderer(this);
		bone4.setRotationPoint(4.0F, -8.0F, 0.0F);
		bone.addChild(bone4);
		setRotationAngle(bone4, 0.0F, 0.0F, 0.7854F);
		bone4.cubeList.add(new ModelBox(bone4, 0, 40, -3.0F, -4.0F, -1.5F, 3, 6, 3, -0.02F, false));

		bone5 = new ModelRenderer(this);
		bone5.setRotationPoint(-4.0F, -8.0F, 0.0F);
		bone.addChild(bone5);
		setRotationAngle(bone5, 0.0F, 0.0F, 1.9635F);
		bone5.cubeList.add(new ModelBox(bone5, 13, 39, -3.0F, -4.0F, -1.5F, 3, 7, 3, -0.02F, false));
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