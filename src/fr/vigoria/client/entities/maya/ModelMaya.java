package fr.vigoria.client.entities.maya;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBox;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.MathHelper;

public class ModelMaya extends ModelBase {
	private final ModelRenderer head;
	private final ModelRenderer box1;
	private final ModelRenderer box2;
	private final ModelRenderer bone3;
	private final ModelRenderer bone2;
	private final ModelRenderer body;
	private final ModelRenderer collier;
	private final ModelRenderer cape;
	private final ModelRenderer leftArm;
	private final ModelRenderer rightArm;
	private final ModelRenderer epee;
	private final ModelRenderer leftLeg;
	private final ModelRenderer rightLeg;

	public ModelMaya() {
		textureWidth = 128;
		textureHeight = 128;

		head = new ModelRenderer(this);
		head.setRotationPoint(0.0F, 0.0F, 0.0F);
		head.cubeList.add(new ModelBox(head, 0, 112, -4.0F, -9.0F, -4.0F, 8, 8, 8, 0.0F, true));
		head.cubeList.add(new ModelBox(head, 33, 117, -5.0F, -8.0F, -3.9F, 10, 1, 9, 0.0F, true));

		box1 = new ModelRenderer(this);
		box1.setRotationPoint(1.5F, -4.5F, -5.0F);
		head.addChild(box1);
		setRotationAngle(box1, 0.0F, -0.3054F, 0.0F);
		box1.cubeList.add(new ModelBox(box1, 67, 0, -1.95F, -5.5F, -1.0F, 5, 11, 1, 0.0F, false));

		box2 = new ModelRenderer(this);
		box2.setRotationPoint(-1.5F, -4.5F, -5.0F);
		head.addChild(box2);
		setRotationAngle(box2, 0.0F, 0.3054F, 0.0F);
		box2.cubeList.add(new ModelBox(box2, 67, 0, -3.15F, -5.5F, -1.0F, 5, 11, 1, 0.0F, true));

		bone3 = new ModelRenderer(this);
		bone3.setRotationPoint(0.0F, -12.5F, -3.0F);
		head.addChild(bone3);
		setRotationAngle(bone3, 0.0F, 0.0F, 0.7854F);
		

		bone2 = new ModelRenderer(this);
		bone2.setRotationPoint(0.0F, -12.5F, -4.0F);
		head.addChild(bone2);
		setRotationAngle(bone2, 0.0F, 0.0F, -0.7854F);
		

		body = new ModelRenderer(this);
		body.setRotationPoint(0.0F, 0.0F, 0.0F);
		body.cubeList.add(new ModelBox(body, 81, 110, -4.0F, 0.0F, -3.0F, 8, 12, 6, 0.0F, true));
		body.cubeList.add(new ModelBox(body, 118, 109, -2.0F, 2.0F, -4.0F, 4, 5, 1, 0.0F, true));
		body.cubeList.add(new ModelBox(body, 124, 117, -3.0F, 1.0F, -4.0F, 1, 4, 1, 0.0F, true));
		body.cubeList.add(new ModelBox(body, 124, 117, 2.0F, 1.0F, -4.0F, 1, 4, 1, 0.0F, false));
		body.cubeList.add(new ModelBox(body, 0, 106, -3.0F, -1.0F, -2.5F, 6, 1, 5, 0.0F, true));
		body.cubeList.add(new ModelBox(body, 0, 90, -5.0F, 12.0F, -3.0F, 10, 9, 6, 0.0F, true));

		collier = new ModelRenderer(this);
		collier.setRotationPoint(0.0F, 24.0F, 0.0F);
		body.addChild(collier);
		

		cape = new ModelRenderer(this);
		cape.setRotationPoint(0.0F, 0.0F, 4.5F);
		body.addChild(cape);
		setRotationAngle(cape, 0.1745F, 0.0F, 0.0F);
		

		leftArm = new ModelRenderer(this);
		leftArm.setRotationPoint(-5.0F, 2.0F, 0.0F);
		leftArm.cubeList.add(new ModelBox(leftArm, 40, 9, -3.0F, -2.0F, -2.0F, 4, 12, 4, 0.0F, false));
		leftArm.cubeList.add(new ModelBox(leftArm, 94, 18, -5.0F, 2.0F, -5.0F, 1, 11, 11, 0.0F, false));
		leftArm.cubeList.add(new ModelBox(leftArm, 57, 19, -4.0F, 10.0F, -2.0F, 3, 1, 4, 0.0F, false));
		leftArm.cubeList.add(new ModelBox(leftArm, 57, 12, -4.0F, 8.0F, -2.0F, 1, 2, 4, 0.0F, false));

		rightArm = new ModelRenderer(this);
		rightArm.setRotationPoint(5.0F, 2.0F, 0.0F);
		rightArm.cubeList.add(new ModelBox(rightArm, 40, 9, -1.0F, -2.0F, -2.0F, 4, 12, 4, 0.0F, true));
		rightArm.cubeList.add(new ModelBox(rightArm, 57, 19, 1.0F, 10.0F, -2.0F, 3, 1, 4, 0.0F, true));
		rightArm.cubeList.add(new ModelBox(rightArm, 57, 12, 3.0F, 8.0F, -2.0F, 1, 2, 4, 0.0F, true));

		epee = new ModelRenderer(this);
		epee.setRotationPoint(-5.0F, 22.0F, 0.0F);
		rightArm.addChild(epee);
		epee.cubeList.add(new ModelBox(epee, 37, 56, 5.0F, -15.0F, -22.0F, 2, 4, 19, 0.0F, true));
		epee.cubeList.add(new ModelBox(epee, 37, 56, 5.0F, -14.5F, -24.0F, 2, 3, 2, 0.0F, true));
		epee.cubeList.add(new ModelBox(epee, 85, 56, 6.0F, -11.0F, -22.0F, 0, 3, 19, 0.0F, true));
		epee.cubeList.add(new ModelBox(epee, 84, 80, 6.0F, -18.0F, -22.0F, 0, 3, 19, 0.0F, true));
		epee.cubeList.add(new ModelBox(epee, 0, 45, 5.0F, -14.0F, -3.0F, 2, 2, 7, 0.0F, true));
		epee.cubeList.add(new ModelBox(epee, 0, 54, 4.5F, -14.5F, 4.0F, 3, 3, 2, 0.0F, true));

		leftLeg = new ModelRenderer(this);
		leftLeg.setRotationPoint(-1.9F, 12.0F, 0.0F);
		leftLeg.cubeList.add(new ModelBox(leftLeg, 0, 66, -2.0F, 0.0F, -2.0F, 4, 12, 4, 0.0F, false));
		leftLeg.cubeList.add(new ModelBox(leftLeg, 0, 62, -2.0F, 11.0F, -4.0F, 4, 1, 2, 0.0F, true));

		rightLeg = new ModelRenderer(this);
		rightLeg.setRotationPoint(1.9F, 12.0F, 0.0F);
		rightLeg.cubeList.add(new ModelBox(rightLeg, 0, 66, -2.0F, 0.0F, -2.0F, 4, 12, 4, 0.0F, true));
		rightLeg.cubeList.add(new ModelBox(rightLeg, 0, 62, -2.0F, 11.0F, -4.0F, 4, 1, 2, 0.0F, true));
	}

	@Override
	public void render(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
		this.setRotationAngles(f, f1, f2, f3, f4, f5, entity);
		head.render(f5);
		body.render(f5);
		leftArm.render(f5);
		rightArm.render(f5);
		leftLeg.render(f5);
		rightLeg.render(f5);
	}

	public void setRotationAngle(ModelRenderer modelRenderer, float x, float y, float z) {
		modelRenderer.rotateAngleX = x;
		modelRenderer.rotateAngleY = y;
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
		this.leftLeg.rotateAngleY = 0.0F;
		this.rightLeg.rotateAngleY = 0.0F;

		float yOffset = Math.abs(MathHelper.sin(p_78087_3_ * 0.1F)) * 0.01F; // Ajustez la vitesse et l'amplitude selon vos besoins
		this.box1.offsetY = yOffset;
		this.box2.offsetY = yOffset;
	}
}