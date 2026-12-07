package fr.vigoria.client.machines.worktable;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBox;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;

public class ModelWorkTable extends ModelBase {
	
	private final ModelRenderer bone;
	private final ModelRenderer bone2;

	public ModelWorkTable() {
		textureWidth = 128;
		textureHeight = 128;

		bone = new ModelRenderer(this);
		bone.setRotationPoint(0.0F, 24.0F, 0.0F);
		bone.cubeList.add(new ModelBox(bone, 0, 18, -7.0F, -9.0F, -7.0F, 14, 9, 14, 0.0F, false));
		bone.cubeList.add(new ModelBox(bone, 0, 0, -8.0F, -11.0F, -8.0F, 16, 2, 16, 0.0F, false));
		bone.cubeList.add(new ModelBox(bone, 75, 4, -6.0F, -12.0F, -4.5F, 12, 1, 9, 0.0F, false));
		bone.cubeList.add(new ModelBox(bone, 78, 19, 4.0F, -13.0F, -4.5F, 2, 2, 9, 0.1F, false));
		bone.cubeList.add(new ModelBox(bone, 78, 19, -6.0F, -13.0F, -4.5F, 2, 2, 9, 0.1F, true));
		bone.cubeList.add(new ModelBox(bone, 11, 41, -5.0F, -9.0F, -8.0F, 10, 4, 0, 0.0F, false));
		bone.cubeList.add(new ModelBox(bone, 11, 41, -5.0F, -9.0F, 8.0F, 10, 4, 0, 0.0F, false));
		bone.cubeList.add(new ModelBox(bone, 11, 31, 8.0F, -9.0F, -5.0F, 0, 4, 10, 0.0F, false));
		bone.cubeList.add(new ModelBox(bone, 11, 31, -8.0F, -9.0F, -5.0F, 0, 4, 10, 0.0F, true));
		bone.cubeList.add(new ModelBox(bone, 0, 23, 5.0F, -2.0F, -8.0F, 3, 2, 3, 0.02F, false));
		bone.cubeList.add(new ModelBox(bone, 0, 18, -8.0F, -2.0F, -8.0F, 3, 2, 3, 0.02F, false));
		bone.cubeList.add(new ModelBox(bone, 0, 2, 5.0F, -2.0F, 5.0F, 3, 2, 3, 0.02F, false));
		bone.cubeList.add(new ModelBox(bone, 25, 48, 5.0F, -12.0F, 5.0F, 3, 1, 3, 0.0F, false));
		bone.cubeList.add(new ModelBox(bone, 48, 11, -8.0F, -12.0F, 5.0F, 3, 1, 3, 0.0F, false));
		bone.cubeList.add(new ModelBox(bone, 0, 12, 5.0F, -12.0F, -8.0F, 3, 1, 3, 0.0F, false));
		bone.cubeList.add(new ModelBox(bone, 0, 28, -8.0F, -12.0F, -8.0F, 3, 1, 3, 0.0F, false));
		bone.cubeList.add(new ModelBox(bone, 0, 7, -8.0F, -2.0F, 5.0F, 3, 2, 3, 0.02F, false));

		bone2 = new ModelRenderer(this);
		bone2.setRotationPoint(-0.5F, -12.5F, -1.0F);
		bone.addChild(bone2);
		setRotationAngle(bone2, 0.0F, 0.7854F, 0.0F);
		bone2.cubeList.add(new ModelBox(bone2, 103, 4, -0.5F, -0.5F, -2.5F, 1, 1, 5, 0.0F, false));
		bone2.cubeList.add(new ModelBox(bone2, 116, 0, -1.5F, -1.0F, 1.5F, 3, 2, 2, 0.0F, false));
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
