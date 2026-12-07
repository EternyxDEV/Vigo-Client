package fr.vigoria.client.blocks.crates.vigornite;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBox;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;

public class ModelCrateVigornite extends ModelBase {
	
	private final ModelRenderer root;
	private final ModelRenderer bone;
	private final ModelRenderer bone5;
	private final ModelRenderer cube_r1;
	private final ModelRenderer cube_r2;
	private final ModelRenderer cube_r3;
	private final ModelRenderer cube_r4;
	private final ModelRenderer bone2;
	private final ModelRenderer cube_r5;
	private final ModelRenderer cube_r6;
	private final ModelRenderer cube_r7;
	private final ModelRenderer cube_r8;
	private final ModelRenderer cube_r9;
	private final ModelRenderer cube_r10;
	private final ModelRenderer cube_r11;
	private final ModelRenderer cube_r12;
	private final ModelRenderer cube_r13;
	private final ModelRenderer cube_r14;
	private final ModelRenderer cube_r15;
	private final ModelRenderer cube_r16;

	public ModelCrateVigornite() {
		textureWidth = 128;
		textureHeight = 128;

		root = new ModelRenderer(this);
		root.setRotationPoint(0.0F, 23.5F, 0.0F);
		

		bone = new ModelRenderer(this);
		bone.setRotationPoint(0.0F, 0.0F, 0.0F);
		root.addChild(bone);
		

		bone5 = new ModelRenderer(this);
		bone5.setRotationPoint(0.0F, 0.0F, 0.0F);
		bone.addChild(bone5);
		bone5.cubeList.add(new ModelBox(bone5, 0, 17, -8.668F, -6.94F, -5.788F, 17, 7, 11, -0.1F, false));
		bone5.cubeList.add(new ModelBox(bone5, 48, 26, -7.92F, -8.64F, -5.04F, 15, 7, 10, 0.0F, false));
		bone5.cubeList.add(new ModelBox(bone5, 49, 76, -9.76F, -1.28F, -7.2F, 4, 2, 4, 0.0F, false));
		bone5.cubeList.add(new ModelBox(bone5, 49, 76, 5.76F, -1.28F, -7.2F, 4, 2, 4, 0.0F, true));
		bone5.cubeList.add(new ModelBox(bone5, 49, 76, 5.76F, -1.28F, 3.2F, 4, 2, 4, 0.0F, true));
		bone5.cubeList.add(new ModelBox(bone5, 49, 76, -9.76F, -1.28F, 3.2F, 4, 2, 4, 0.0F, false));
		bone5.cubeList.add(new ModelBox(bone5, 0, 36, -9.0F, -8.28F, -6.12F, 18, 2, 12, 0.0F, false));

		cube_r1 = new ModelRenderer(this);
		cube_r1.setRotationPoint(-8.28F, -6.48F, -5.4F);
		bone5.addChild(cube_r1);
		setRotationAngle(cube_r1, 0.0869F, 0.0076F, -0.0869F);
		cube_r1.cubeList.add(new ModelBox(cube_r1, 0, 0, -1.08F, -1.62F, -1.08F, 2, 7, 2, 0.0F, true));

		cube_r2 = new ModelRenderer(this);
		cube_r2.setRotationPoint(-8.28F, -6.48F, 5.4F);
		bone5.addChild(cube_r2);
		setRotationAngle(cube_r2, -0.0869F, -0.0076F, -0.0869F);
		cube_r2.cubeList.add(new ModelBox(cube_r2, 0, 0, -1.08F, -1.62F, -1.8F, 2, 7, 2, 0.0F, true));

		cube_r3 = new ModelRenderer(this);
		cube_r3.setRotationPoint(8.28F, -6.48F, 5.4F);
		bone5.addChild(cube_r3);
		setRotationAngle(cube_r3, -0.0869F, 0.0076F, 0.0869F);
		cube_r3.cubeList.add(new ModelBox(cube_r3, 0, 0, -1.8F, -1.62F, -1.8F, 2, 7, 2, 0.0F, false));

		cube_r4 = new ModelRenderer(this);
		cube_r4.setRotationPoint(8.28F, -6.48F, -5.4F);
		bone5.addChild(cube_r4);
		setRotationAngle(cube_r4, 0.0869F, -0.0076F, 0.0869F);
		cube_r4.cubeList.add(new ModelBox(cube_r4, 0, 0, -1.8F, -1.62F, -1.08F, 2, 7, 2, 0.0F, false));

		bone2 = new ModelRenderer(this);
		bone2.setRotationPoint(0.0F, -8.4329F, 6.48F);
		bone.addChild(bone2);
		bone2.cubeList.add(new ModelBox(bone2, 0, 0, -9.92F, -2.3671F, -13.68F, 20, 3, 14, 0.0F, false));
		bone2.cubeList.add(new ModelBox(bone2, 65, 76, -1.83F, -1.8271F, -14.61F, 4, 5, 2, -0.02F, false));
		bone2.cubeList.add(new ModelBox(bone2, 63, 89, -2.83F, -4.8271F, -14.11F, 6, 5, 0, -0.02F, false));

		cube_r5 = new ModelRenderer(this);
		cube_r5.setRotationPoint(-8.46F, -6.48F, -6.48F);
		bone2.addChild(cube_r5);
		setRotationAngle(cube_r5, 0.7854F, 0.0F, -0.0873F);
		cube_r5.cubeList.add(new ModelBox(cube_r5, 60, 63, -1.8F, -2.43F, -8.37F, 3, 2, 10, 0.02F, false));

		cube_r6 = new ModelRenderer(this);
		cube_r6.setRotationPoint(-8.46F, -6.48F, -6.48F);
		bone2.addChild(cube_r6);
		setRotationAngle(cube_r6, -0.7854F, 0.0F, -0.0873F);
		cube_r6.cubeList.add(new ModelBox(cube_r6, 54, 0, -1.8F, -2.43F, -2.43F, 3, 2, 10, 0.0F, true));

		cube_r7 = new ModelRenderer(this);
		cube_r7.setRotationPoint(8.46F, -6.48F, -6.48F);
		bone2.addChild(cube_r7);
		setRotationAngle(cube_r7, -0.7854F, 0.0F, 0.0873F);
		cube_r7.cubeList.add(new ModelBox(cube_r7, 54, 0, -1.8F, -2.43F, -2.43F, 3, 2, 10, 0.0F, false));

		cube_r8 = new ModelRenderer(this);
		cube_r8.setRotationPoint(-8.28F, -0.9271F, -11.88F);
		bone2.addChild(cube_r8);
		setRotationAngle(cube_r8, -0.0437F, -0.0019F, 0.0436F);
		cube_r8.cubeList.add(new ModelBox(cube_r8, 20, 68, -2.52F, -1.8F, -2.52F, 5, 3, 5, 0.0F, true));
		cube_r8.cubeList.add(new ModelBox(cube_r8, 102, 104, -2.52F, -4.8F, -2.52F, 5, 3, 5, 0.0F, true));

		cube_r9 = new ModelRenderer(this);
		cube_r9.setRotationPoint(-8.28F, -0.9271F, -1.08F);
		bone2.addChild(cube_r9);
		setRotationAngle(cube_r9, 0.0437F, 0.0019F, 0.0436F);
		cube_r9.cubeList.add(new ModelBox(cube_r9, 20, 68, -2.52F, -1.8F, -2.52F, 5, 3, 5, 0.0F, true));

		cube_r10 = new ModelRenderer(this);
		cube_r10.setRotationPoint(8.28F, -0.9271F, -1.08F);
		bone2.addChild(cube_r10);
		setRotationAngle(cube_r10, 0.0437F, -0.0019F, -0.0436F);
		cube_r10.cubeList.add(new ModelBox(cube_r10, 20, 68, -2.52F, -1.8F, -2.52F, 5, 3, 5, 0.0F, false));

		cube_r11 = new ModelRenderer(this);
		cube_r11.setRotationPoint(-8.1366F, -4.2209F, -1.2241F);
		bone2.addChild(cube_r11);
		setRotationAngle(cube_r11, 1.6143F, 1.5271F, 1.6579F);
		cube_r11.cubeList.add(new ModelBox(cube_r11, 102, 104, -2.52F, -1.5F, -2.52F, 5, 3, 5, 0.0F, true));

		cube_r12 = new ModelRenderer(this);
		cube_r12.setRotationPoint(8.1366F, -4.2209F, -1.2241F);
		bone2.addChild(cube_r12);
		setRotationAngle(cube_r12, 1.6143F, -1.5271F, -1.6579F);
		cube_r12.cubeList.add(new ModelBox(cube_r12, 102, 104, -2.52F, -1.5F, -2.52F, 5, 3, 5, 0.0F, false));

		cube_r13 = new ModelRenderer(this);
		cube_r13.setRotationPoint(8.28F, -0.9271F, -11.88F);
		bone2.addChild(cube_r13);
		setRotationAngle(cube_r13, -0.0437F, 0.0019F, -0.0436F);
		cube_r13.cubeList.add(new ModelBox(cube_r13, 102, 104, -2.52F, -4.8F, -2.52F, 5, 3, 5, 0.0F, false));
		cube_r13.cubeList.add(new ModelBox(cube_r13, 20, 68, -2.52F, -1.8F, -2.52F, 5, 3, 5, 0.0F, false));

		cube_r14 = new ModelRenderer(this);
		cube_r14.setRotationPoint(0.17F, 3.3729F, -14.11F);
		bone2.addChild(cube_r14);
		setRotationAngle(cube_r14, 0.0F, 0.0F, -3.1416F);
		cube_r14.cubeList.add(new ModelBox(cube_r14, 63, 89, -3.0F, -2.5F, 0.0F, 6, 5, 0, -0.02F, false));

		cube_r15 = new ModelRenderer(this);
		cube_r15.setRotationPoint(8.46F, -6.48F, -6.48F);
		bone2.addChild(cube_r15);
		setRotationAngle(cube_r15, 0.7854F, 0.0F, 0.0873F);
		cube_r15.cubeList.add(new ModelBox(cube_r15, 60, 63, -1.8F, -2.43F, -8.37F, 3, 2, 10, 0.02F, true));

		cube_r16 = new ModelRenderer(this);
		cube_r16.setRotationPoint(0.0F, -4.3471F, -6.48F);
		bone2.addChild(cube_r16);
		setRotationAngle(cube_r16, 0.7854F, 0.0F, 0.0F);
		cube_r16.cubeList.add(new ModelBox(cube_r16, 52, 43, -1.36F, -3.24F, -5.76F, 3, 9, 9, 0.0F, false));
		cube_r16.cubeList.add(new ModelBox(cube_r16, 0, 93, -8.64F, -2.88F, -5.76F, 17, 8, 8, 0.0F, false));
	}

	@Override
	public void render(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
		root.render(f5);
	}

	public void setRotationAngle(ModelRenderer modelRenderer, float x, float y, float z) {
		modelRenderer.rotateAngleX = x;
		modelRenderer.rotateAngleY = y;
		modelRenderer.rotateAngleZ = z;
	}
}