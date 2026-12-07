package fr.vigoria.client.machines.unenchanter;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBox;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;

public class ModelUnenchanter extends ModelBase {

	private final ModelRenderer bone;
	private final ModelRenderer bone5;
	private final ModelRenderer bone9;
	private final ModelRenderer bone10;
	private final ModelRenderer bone6;
	private final ModelRenderer bone7;
	private final ModelRenderer bone8;
	private final ModelRenderer bone4;
	private final ModelRenderer bone2;
	private final ModelRenderer bone3;

	public ModelUnenchanter() {
		textureWidth = 128;
		textureHeight = 128;

		bone = new ModelRenderer(this);
		bone.setRotationPoint(0.0F, 24.0F, 0.0F);
		// Solid lower plate: the original 10x10 foot left a large opening where
		// the terrain below the machine showed through.
		bone.cubeList.add(new ModelBox(bone, 0, 0, -7.0F, -1.0F, -7.0F, 14, 1, 14, 0.0F, false));
		bone.cubeList.add(new ModelBox(bone, 48, 23, -3.0F, -2.0F, -3.0F, 6, 1, 6, 0.0F, false));
		bone.cubeList.add(new ModelBox(bone, 0, 43, -3.0F, -11.0F, -3.0F, 6, 2, 6, 0.0F, false));
		bone.cubeList.add(new ModelBox(bone, 42, 10, -2.0F, -9.0F, -3.0F, 4, 1, 1, 0.0F, false));
		bone.cubeList.add(new ModelBox(bone, 42, 8, -2.0F, -9.0F, 2.0F, 4, 1, 1, 0.0F, false));
		bone.cubeList.add(new ModelBox(bone, 0, 51, -2.0F, -11.0F, -2.0F, 4, 9, 4, 0.0F, false));
		bone.cubeList.add(new ModelBox(bone, 0, 0, -7.0F, -12.0F, -7.0F, 14, 1, 14, 0.0F, false));
		bone.cubeList.add(new ModelBox(bone, 24, 34, -6.0F, -12.1F, -6.85F, 12, 9, 0, 0.0F, false));
		bone.cubeList.add(new ModelBox(bone, 24, 34, -6.0F, -12.1F, 6.85F, 12, 9, 0, 0.0F, false));
		bone.cubeList.add(new ModelBox(bone, 0, 10, 6.9F, -11.7F, -7.05F, 0, 9, 14, 0.0F, false));
		bone.cubeList.add(new ModelBox(bone, 0, 1, -6.9F, -11.7F, -7.05F, 0, 9, 14, 0.0F, false));
		bone.cubeList.add(new ModelBox(bone, 28, 15, -5.0F, -13.01F, 0.9F, 10, 2, 6, 0.0F, false));
		bone.cubeList.add(new ModelBox(bone, 19, 50, -3.0F, -14.0F, 0.9F, 6, 2, 5, 0.0F, false));
		bone.cubeList.add(new ModelBox(bone, 0, 0, -0.5F, -14.7F, -6.5F, 1, 2, 6, -0.01F, false));

		bone5 = new ModelRenderer(this);
		bone5.setRotationPoint(4.0F, -13.31F, 1.9F);
		bone.addChild(bone5);
		setRotationAngle(bone5, 0.0F, 0.384F, 0.0F);
		bone5.cubeList.add(new ModelBox(bone5, 79, 8, -1.0F, -0.5F, -1.0F, 2, 1, 2, -0.2F, false));

		bone9 = new ModelRenderer(this);
		bone9.setRotationPoint(-4.0F, -13.31F, 4.9F);
		bone.addChild(bone9);
		setRotationAngle(bone9, 0.0F, -0.384F, 0.0F);
		bone9.cubeList.add(new ModelBox(bone9, 79, 8, -1.0F, -0.5F, -1.0F, 2, 1, 2, -0.2F, true));

		bone10 = new ModelRenderer(this);
		bone10.setRotationPoint(-4.0F, -13.31F, 1.9F);
		bone.addChild(bone10);
		setRotationAngle(bone10, 0.0F, 0.5236F, 0.0F);
		bone10.cubeList.add(new ModelBox(bone10, 79, 8, -1.0F, -0.5F, -1.0F, 2, 1, 2, -0.2F, true));

		bone6 = new ModelRenderer(this);
		bone6.setRotationPoint(4.4F, -13.31F, 4.2F);
		bone.addChild(bone6);
		setRotationAngle(bone6, 0.0F, -0.8378F, 0.0F);
		bone6.cubeList.add(new ModelBox(bone6, 79, 8, -1.0F, -0.5F, -1.0F, 2, 1, 2, -0.2F, false));

		bone7 = new ModelRenderer(this);
		bone7.setRotationPoint(6.0F, -12.21F, 3.6F);
		bone.addChild(bone7);
		setRotationAngle(bone7, 0.0F, 0.192F, 0.0F);
		bone7.cubeList.add(new ModelBox(bone7, 79, 8, -1.0F, -0.5F, -1.0F, 2, 1, 2, -0.2F, false));

		bone8 = new ModelRenderer(this);
		bone8.setRotationPoint(4.5F, -13.91F, 2.8F);
		bone.addChild(bone8);
		setRotationAngle(bone8, 0.0F, 0.192F, 0.0F);
		bone8.cubeList.add(new ModelBox(bone8, 79, 8, -1.5F, -0.5F, -1.0F, 2, 1, 2, -0.2F, false));

		bone4 = new ModelRenderer(this);
		bone4.setRotationPoint(0.0F, -15.15F, 2.75F);
		bone.addChild(bone4);
		setRotationAngle(bone4, -0.5672F, 0.0F, 0.0F);
		bone4.cubeList.add(new ModelBox(bone4, 41, 52, -2.5F, -4.2336F, -1.4909F, 5, 4, 4, 0.0F, false));
		bone4.cubeList.add(new ModelBox(bone4, 0, 8, -1.5F, -0.2336F, -1.4909F, 3, 2, 3, 0.0F, false));

		bone2 = new ModelRenderer(this);
		bone2.setRotationPoint(2.0F, -13.25F, -3.5F);
		bone.addChild(bone2);
		setRotationAngle(bone2, 0.0F, 0.0F, 0.2618F);
		bone2.cubeList.add(new ModelBox(bone2, 42, 37, -2.0F, -1.0F, -3.0F, 6, 2, 6, 0.0F, false));
		bone2.cubeList.add(new ModelBox(bone2, 24, 43, -2.0F, 0.0F, -3.0F, 6, 1, 6, 0.11F, false));

		bone3 = new ModelRenderer(this);
		bone3.setRotationPoint(-2.0F, -13.25F, -3.5F);
		bone.addChild(bone3);
		setRotationAngle(bone3, 0.0F, 0.0F, -0.2618F);
		bone3.cubeList.add(new ModelBox(bone3, 42, 0, -4.0F, -1.0F, -3.0F, 6, 2, 6, 0.0F, false));
		bone3.cubeList.add(new ModelBox(bone3, 42, 45, -4.0F, 0.0F, -3.0F, 6, 1, 6, 0.1F, false));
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
