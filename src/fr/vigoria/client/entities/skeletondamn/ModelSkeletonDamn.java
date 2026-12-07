package fr.vigoria.client.entities.skeletondamn;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBox;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.MathHelper;

public class ModelSkeletonDamn extends ModelBase {
	
	private final ModelRenderer root;
	private final ModelRenderer rightLeg;
	private final ModelRenderer leftLeg;
	private final ModelRenderer rightArm;
	private final ModelRenderer bone12;
	private final ModelRenderer bone13;
	private final ModelRenderer leftArm;
	private final ModelRenderer bone14;
	private final ModelRenderer bone15;
	private final ModelRenderer head;
	private final ModelRenderer bone3;
	private final ModelRenderer bone10;
	private final ModelRenderer body;
	private final ModelRenderer bone;
	private final ModelRenderer bone2;
	private final ModelRenderer bone16;
	private final ModelRenderer bone4;
	private final ModelRenderer bone6;
	private final ModelRenderer bone7;
	private final ModelRenderer bone5;
	private final ModelRenderer bone8;
	private final ModelRenderer bone9;
	private final ModelRenderer bone11;

	public ModelSkeletonDamn() {
		textureWidth = 128;
		textureHeight = 64;

		root = new ModelRenderer(this);
		root.setRotationPoint(0.0F, 22.75F, 0.0F);
		

		rightLeg = new ModelRenderer(this);
		rightLeg.setRotationPoint(3.0F, -11.4F, 0.15F);
		root.addChild(rightLeg);
		rightLeg.cubeList.add(new ModelBox(rightLeg, 97, 10, -1.25F, 0.0F, -0.5F, 2, 12, 2, 0.7F, true));
		rightLeg.cubeList.add(new ModelBox(rightLeg, 69, 9, -1.25F, 11.0F, -2.5F, 2, 1, 2, 0.7F, true));

		leftLeg = new ModelRenderer(this);
		leftLeg.setRotationPoint(-3.0F, -11.4F, 0.15F);
		root.addChild(leftLeg);
		leftLeg.cubeList.add(new ModelBox(leftLeg, 97, 10, -0.75F, 0.0F, -0.5F, 2, 12, 2, 0.7F, false));
		leftLeg.cubeList.add(new ModelBox(leftLeg, 69, 9, -0.75F, 11.0F, -2.5F, 2, 1, 2, 0.7F, false));

		rightArm = new ModelRenderer(this);
		rightArm.setRotationPoint(6.0F, -26.0F, -0.5F);
		root.addChild(rightArm);
		setRotationAngle(rightArm, 0.0F, 0.0F, -0.0436F);
		rightArm.cubeList.add(new ModelBox(rightArm, 116, 8, -0.9F, -2.0F, -1.5F, 3, 12, 3, 0.0F, true));
		rightArm.cubeList.add(new ModelBox(rightArm, 114, 26, 0.0F, 9.0F, -2.0F, 3, 3, 4, 0.0F, true));
		rightArm.cubeList.add(new ModelBox(rightArm, 108, 11, -1.0F, 10.0F, -1.5F, 1, 2, 2, 0.0F, true));

		bone12 = new ModelRenderer(this);
		bone12.setRotationPoint(1.0F, 11.0F, -1.0F);
		rightArm.addChild(bone12);
		setRotationAngle(bone12, 0.3491F, 0.0F, 0.0F);
		

		bone13 = new ModelRenderer(this);
		bone13.setRotationPoint(0.0F, 1.3F, -2.5F);
		bone12.addChild(bone13);
		setRotationAngle(bone13, -0.8727F, 0.0F, 0.0F);
		

		leftArm = new ModelRenderer(this);
		leftArm.setRotationPoint(-6.0F, -26.0F, -0.5F);
		root.addChild(leftArm);
		setRotationAngle(leftArm, 0.0F, 0.0F, 0.0436F);
		leftArm.cubeList.add(new ModelBox(leftArm, 116, 8, -2.1F, -2.0F, -1.5F, 3, 12, 3, 0.0F, false));
		leftArm.cubeList.add(new ModelBox(leftArm, 114, 26, -3.0F, 9.0F, -2.0F, 3, 3, 4, 0.0F, false));
		leftArm.cubeList.add(new ModelBox(leftArm, 108, 11, 0.0F, 10.0F, -1.5F, 1, 2, 2, 0.0F, false));

		bone14 = new ModelRenderer(this);
		bone14.setRotationPoint(-1.0F, 11.0F, -1.0F);
		leftArm.addChild(bone14);
		setRotationAngle(bone14, 0.3491F, 0.0F, 0.0F);
		

		bone15 = new ModelRenderer(this);
		bone15.setRotationPoint(0.0F, 1.3F, -2.5F);
		bone14.addChild(bone15);
		setRotationAngle(bone15, -0.8727F, 0.0F, 0.0F);
		

		head = new ModelRenderer(this);
		head.setRotationPoint(0.0F, -29.0F, -1.0F);
		root.addChild(head);
		head.cubeList.add(new ModelBox(head, 96, 50, -4.0F, -8.0F, -4.0F, 8, 6, 8, 0.0F, true));
		head.cubeList.add(new ModelBox(head, 78, 1, -2.01F, -3.0F, 0.0F, 4, 3, 2, 0.0F, true));
		head.cubeList.add(new ModelBox(head, 79, 8, -1.0F, -2.0F, -0.1F, 2, 3, 2, 0.0F, true));

		bone3 = new ModelRenderer(this);
		bone3.setRotationPoint(-0.5F, -10.1F, -3.0F);
		head.addChild(bone3);
		bone3.cubeList.add(new ModelBox(bone3, 100, 41, -3.0F, 0.95F, -0.4F, 7, 2, 7, -0.02F, true));

		bone10 = new ModelRenderer(this);
		bone10.setRotationPoint(0.0F, -0.7F, -0.5F);
		head.addChild(bone10);
		setRotationAngle(bone10, 0.3491F, 0.0F, 0.0F);
		bone10.cubeList.add(new ModelBox(bone10, 102, 33, -4.0F, -1.5F, -4.5F, 8, 3, 5, 0.1F, true));

		body = new ModelRenderer(this);
		body.setRotationPoint(0.0F, -24.0F, 0.0F);
		root.addChild(body);
		body.cubeList.add(new ModelBox(body, 89, 10, -1.0F, -2.0F, 0.0F, 2, 14, 2, 0.0F, true));
		body.cubeList.add(new ModelBox(body, 92, 0, -6.0F, -4.0F, -3.5F, 12, 2, 6, 0.0F, true));

		bone = new ModelRenderer(this);
		bone.setRotationPoint(0.0F, 24.0F, 0.0F);
		body.addChild(bone);
		bone.cubeList.add(new ModelBox(bone, 53, 45, 1.0F, -18.5F, 0.0F, 3, 1, 1, 0.0F, true));

		bone2 = new ModelRenderer(this);
		bone2.setRotationPoint(0.0F, 24.0F, 0.0F);
		body.addChild(bone2);
		bone2.cubeList.add(new ModelBox(bone2, 53, 45, -4.0F, -18.5F, 0.0F, 3, 1, 1, 0.0F, false));
		bone2.cubeList.add(new ModelBox(bone2, 81, 20, -4.0F, -18.5F, -2.0F, 1, 1, 2, 0.0F, false));
		bone2.cubeList.add(new ModelBox(bone2, 81, 20, 3.0F, -18.5F, -2.0F, 1, 1, 2, 0.0F, true));
		bone2.cubeList.add(new ModelBox(bone2, 22, 38, 1.0F, -18.5F, -2.0F, 2, 1, 1, 0.0F, true));
		bone2.cubeList.add(new ModelBox(bone2, 22, 38, -3.0F, -18.5F, -2.0F, 2, 1, 1, 0.0F, false));

		bone16 = new ModelRenderer(this);
		bone16.setRotationPoint(0.0F, -0.3F, 0.5F);
		bone2.addChild(bone16);
		bone16.cubeList.add(new ModelBox(bone16, 1, 41, 1.0F, -15.6F, 0.0F, 2, 1, 1, 0.3F, true));
		bone16.cubeList.add(new ModelBox(bone16, 0, 35, 2.0F, -14.0F, 0.0F, 1, 1, 1, 0.3F, true));
		bone16.cubeList.add(new ModelBox(bone16, 16, 16, 1.0F, -13.0F, 0.0F, 2, 1, 1, 0.32F, true));
		bone16.cubeList.add(new ModelBox(bone16, 16, 16, -3.0F, -13.0F, 0.0F, 2, 1, 1, 0.32F, false));
		bone16.cubeList.add(new ModelBox(bone16, 1, 41, -3.0F, -15.6F, 0.0F, 2, 1, 1, 0.3F, false));
		bone16.cubeList.add(new ModelBox(bone16, 0, 35, -3.0F, -14.0F, 0.0F, 1, 1, 1, 0.3F, false));

		bone4 = new ModelRenderer(this);
		bone4.setRotationPoint(-1.0F, -1.0F, 0.0F);
		bone2.addChild(bone4);
		bone4.cubeList.add(new ModelBox(bone4, 19, 47, -4.0F, -21.5F, 0.0F, 4, 1, 1, 0.0F, false));
		bone4.cubeList.add(new ModelBox(bone4, 80, 14, -4.0F, -21.5F, -3.0F, 1, 1, 3, 0.0F, false));
		bone4.cubeList.add(new ModelBox(bone4, 58, 3, -4.0F, -21.5F, -4.0F, 4, 1, 1, 0.0F, false));

		bone6 = new ModelRenderer(this);
		bone6.setRotationPoint(-1.0F, -3.0F, 0.0F);
		bone2.addChild(bone6);
		bone6.cubeList.add(new ModelBox(bone6, 19, 47, -4.0F, -21.5F, 0.0F, 4, 1, 1, 0.0F, false));
		bone6.cubeList.add(new ModelBox(bone6, 2, 46, -4.0F, -21.5F, -3.0F, 1, 1, 3, 0.0F, false));
		bone6.cubeList.add(new ModelBox(bone6, 58, 3, -4.0F, -21.5F, -4.0F, 4, 1, 1, 0.0F, false));

		bone7 = new ModelRenderer(this);
		bone7.setRotationPoint(1.0F, -3.0F, 0.0F);
		bone2.addChild(bone7);
		bone7.cubeList.add(new ModelBox(bone7, 19, 47, 0.0F, -21.5F, 0.0F, 4, 1, 1, 0.0F, true));
		bone7.cubeList.add(new ModelBox(bone7, 80, 14, 3.0F, -21.5F, -3.0F, 1, 1, 3, 0.0F, true));
		bone7.cubeList.add(new ModelBox(bone7, 58, 3, 0.0F, -21.5F, -4.0F, 4, 1, 1, 0.0F, true));

		bone5 = new ModelRenderer(this);
		bone5.setRotationPoint(1.0F, -1.0F, 0.0F);
		bone2.addChild(bone5);
		bone5.cubeList.add(new ModelBox(bone5, 19, 47, 0.0F, -21.5F, 0.0F, 4, 1, 1, 0.0F, true));
		bone5.cubeList.add(new ModelBox(bone5, 80, 14, 3.0F, -21.5F, -3.0F, 1, 1, 3, 0.0F, true));
		bone5.cubeList.add(new ModelBox(bone5, 58, 3, 0.0F, -21.5F, -4.0F, 4, 1, 1, 0.0F, true));

		bone8 = new ModelRenderer(this);
		bone8.setRotationPoint(1.0F, 1.0F, 0.0F);
		bone2.addChild(bone8);
		bone8.cubeList.add(new ModelBox(bone8, 19, 47, 0.0F, -21.5F, 0.0F, 4, 1, 1, 0.0F, true));
		bone8.cubeList.add(new ModelBox(bone8, 80, 14, 3.0F, -21.5F, -3.0F, 1, 1, 3, 0.0F, true));
		bone8.cubeList.add(new ModelBox(bone8, 58, 3, 0.0F, -21.5F, -4.0F, 4, 1, 1, 0.0F, true));

		bone9 = new ModelRenderer(this);
		bone9.setRotationPoint(-1.0F, 1.0F, 0.0F);
		bone2.addChild(bone9);
		bone9.cubeList.add(new ModelBox(bone9, 19, 47, -4.0F, -21.5F, 0.0F, 4, 1, 1, 0.0F, false));
		bone9.cubeList.add(new ModelBox(bone9, 80, 14, -4.0F, -21.5F, -3.0F, 1, 1, 3, 0.0F, false));
		bone9.cubeList.add(new ModelBox(bone9, 58, 3, -4.0F, -21.5F, -4.0F, 4, 1, 1, 0.0F, false));

		bone11 = new ModelRenderer(this);
		bone11.setRotationPoint(5.0F, -12.25F, -0.5F);
		bone2.addChild(bone11);
		setRotationAngle(bone11, 0.0F, 0.0F, -0.2182F);
		
	}

	@Override
	public void render(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
		this.setRotationAngles(f, f1, f2, f3, f4, f5, entity);
		root.render(f5);
	}

	public void setRotationAngle(ModelRenderer modelRenderer, float x, float y, float z) {
		modelRenderer.rotateAngleX = x;
		modelRenderer.rotateAngleZ = z;
	}

	public void setRotationAngles(float p_78087_1_, float p_78087_2_, float p_78087_3_, float p_78087_4_, float p_78087_5_, float p_78087_6_, Entity p_78087_7_) {
		this.head.rotateAngleY = p_78087_4_ / (180F / (float) Math.PI);
		this.head.rotateAngleX = p_78087_5_ / (180F / (float) Math.PI);
		this.rightArm.rotateAngleX = MathHelper.cos(p_78087_1_ * 0.6662F + (float) Math.PI) * 2.0F * p_78087_2_ * 0.5F;
		this.leftArm.rotateAngleX = MathHelper.cos(p_78087_1_ * 0.6662F) * 2.0F * p_78087_2_ * 0.5F;
		this.rightArm.rotateAngleZ = 0.0F;
		this.leftArm.rotateAngleZ = 0.0F;
		this.rightArm.rotateAngleZ += MathHelper.cos(p_78087_3_ * 0.09F) * 0.05F + 0.05F;
		this.leftArm.rotateAngleZ -= MathHelper.cos(p_78087_3_ * 0.09F) * 0.05F + 0.05F;
		this.rightArm.rotateAngleX += MathHelper.sin(p_78087_3_ * 0.067F) * 0.05F;
		this.leftArm.rotateAngleX -= MathHelper.sin(p_78087_3_ * 0.067F) * 0.05F;
		this.leftLeg.rotateAngleX = MathHelper.cos(p_78087_1_ * 0.6662F) * 1.4F * p_78087_2_ * 0.5F;
		this.rightLeg.rotateAngleX = MathHelper.cos(p_78087_1_ * 0.6662F + (float)Math.PI) * 1.4F * p_78087_2_ * 0.5F;
	}
}