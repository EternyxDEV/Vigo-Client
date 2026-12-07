package fr.vigoria.client.entities.scorpion;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBox;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;

public class ModelScorpion extends ModelBase {
	private final ModelRenderer t1;
	private final ModelRenderer t4;
	private final ModelRenderer t6;
	private final ModelRenderer t8;
	private final ModelRenderer t10;
	private final ModelRenderer t12;
	private final ModelRenderer t23;
	private final ModelRenderer t24;
	private final ModelRenderer t25;
	private final ModelRenderer t26;
	private final ModelRenderer patte1;
	private final ModelRenderer patte2;
	private final ModelRenderer patte3;
	private final ModelRenderer patte4;
	private final ModelRenderer patte5;
	private final ModelRenderer patte6;
	private final ModelRenderer patte7;
	private final ModelRenderer patte8;

	public ModelScorpion() {
		textureWidth = 64;
		textureHeight = 64;

		t1 = new ModelRenderer(this);
		t1.setRotationPoint(0.0F, 24.0F, 0.0F);
		t1.cubeList.add(new ModelBox(t1, 0, 46, -5.0F, -4.0F, -8.0F, 9, 4, 14, 0.0F));
		t1.cubeList.add(new ModelBox(t1, 0, 39, -3.5F, -3.5F, -12.0F, 6, 3, 4, 0.0F));

		t4 = new ModelRenderer(this);
		t4.setRotationPoint(-0.5F, 22.0F, 4.5F);
		setRotationAngle(t4, 0.5236F, 0.0F, 0.0F);
		t4.cubeList.add(new ModelBox(t4, 0, 30, -2.0F, -2.0F, 0.5F, 4, 3, 6, 0.0F));

		t6 = new ModelRenderer(this);
		t6.setRotationPoint(-0.5F, 22.0F, 4.5F);
		setRotationAngle(t6, 1.3963F, 0.0F, 0.0F);
		t6.cubeList.add(new ModelBox(t6, 0, 21, -1.5F, 2.7F, 3.4F, 3, 3, 6, 0.0F));

		t8 = new ModelRenderer(this);
		t8.setRotationPoint(-0.5F, 22.0F, 4.5F);
		setRotationAngle(t8, 1.8326F, 0.0F, 0.0F);
		t8.cubeList.add(new ModelBox(t8, 0, 13, -1.5F, 6.1F, 6.0F, 3, 3, 5, 0.0F));

		t10 = new ModelRenderer(this);
		t10.setRotationPoint(-0.5F, 22.0F, 4.5F);
		setRotationAngle(t10, 2.618F, 0.0F, 0.0F);
		t10.cubeList.add(new ModelBox(t10, 0, 7, -1.0F, 12.1F, 1.5F, 2, 2, 4, 0.0F));

		t12 = new ModelRenderer(this);
		t12.setRotationPoint(-0.5F, 9.1F, 8.0F);
		setRotationAngle(t12, 0.4363F, 0.0F, 0.0F);
		t12.cubeList.add(new ModelBox(t12, 0, 54, -1.0F, -2.1F, -4.6F, 2, 2, 4, 0.0F));
		t12.cubeList.add(new ModelBox(t12, 0, 51, -0.5F, -1.7F, -6.6F, 1, 1, 2, 0.0F));

		t23 = new ModelRenderer(this);
		t23.setRotationPoint(0.0F, 24.0F, 0.0F);
		setRotationAngle(t23, 0.0F, 1.2217F, 0.0F);
		t23.cubeList.add(new ModelBox(t23, 20, 0, 6.5F, -2.5F, -11.0F, 2, 2, 5, 0.0F));

		t24 = new ModelRenderer(this);
		t24.setRotationPoint(0.0F, 24.0F, 0.0F);
		setRotationAngle(t24, 0.0F, -0.1745F, 0.0F);
		t24.cubeList.add(new ModelBox(t24, 23, 7, -9.5F, -2.5F, -12.0F, 2, 2, 3, 0.0F));
		t24.cubeList.add(new ModelBox(t24, 21, 12, -9.5F, -3.0F, -16.0F, 2, 3, 4, 0.0F));

		t25 = new ModelRenderer(this);
		t25.setRotationPoint(0.0F, 24.0F, 0.0F);
		setRotationAngle(t25, 0.0F, -1.2217F, 0.0F);
		t25.cubeList.add(new ModelBox(t25, 20, 0, -8.5F, -2.5F, -10.0F, 2, 2, 5, 0.0F));

		t26 = new ModelRenderer(this);
		t26.setRotationPoint(0.0F, 24.0F, 0.0F);
		setRotationAngle(t26, 0.0F, 0.1745F, 0.0F);
		t26.cubeList.add(new ModelBox(t26, 23, 7, 6.5F, -2.5F, -12.0F, 2, 2, 3, 0.0F));
		t26.cubeList.add(new ModelBox(t26, 21, 12, 6.5F, -3.0F, -16.0F, 2, 3, 4, 0.0F));

		patte1 = new ModelRenderer(this);
		patte1.setRotationPoint(4.0F, 22.0F, 4.0F);
		setRotationAngle(patte1, 0.0F, -0.2618F, 0.4363F);
		patte1.cubeList.add(new ModelBox(patte1, 0, 0, -1.255F, -0.8421F, -1.1847F, 8, 2, 2, 0.0F));

		patte2 = new ModelRenderer(this);
		patte2.setRotationPoint(2.0F, 22.0F, 1.0F);
		setRotationAngle(patte2, 0.0F, -0.2618F, 0.4363F);
		patte2.cubeList.add(new ModelBox(patte2, 0, 0, 0.2723F, -1.6874F, -1.7561F, 8, 2, 2, 0.0F));

		patte3 = new ModelRenderer(this);
		patte3.setRotationPoint(-3.0F, 24.0F, 4.0F);
		setRotationAngle(patte3, 0.0F, 0.2618F, -0.4363F);
		patte3.cubeList.add(new ModelBox(patte3, 0, 0, -6.804F, -3.0774F, -1.2005F, 8, 2, 2, 0.0F));

		patte4 = new ModelRenderer(this);
		patte4.setRotationPoint(-3.0F, 22.0F, 1.0F);
		setRotationAngle(patte4, 0.0F, 0.2618F, -0.4363F);
		patte4.cubeList.add(new ModelBox(patte4, 0, 0, -8.3969F, -1.2648F, -1.5215F, 8, 2, 2, 0.0F));

		patte5 = new ModelRenderer(this);
		patte5.setRotationPoint(4.0F, 23.0F, -2.0F);
		setRotationAngle(patte5, 0.0F, 0.2618F, 0.4363F);
		patte5.cubeList.add(new ModelBox(patte5, 0, 0, -0.8126F, -1.6548F, -1.0F, 8, 2, 2, 0.0F));

		patte6 = new ModelRenderer(this);
		patte6.setRotationPoint(3.0F, 23.0F, -5.0F);
		setRotationAngle(patte6, 0.0F, 0.2618F, 0.4363F);
		patte6.cubeList.add(new ModelBox(patte6, 0, 0, -0.7136F, -2.0774F, -0.8677F, 8, 2, 2, 0.0F));

		patte7 = new ModelRenderer(this);
		patte7.setRotationPoint(-4.0F, 23.0F, -2.0F);
		setRotationAngle(patte7, 0.0F, -0.2618F, -0.4363F);
		patte7.cubeList.add(new ModelBox(patte7, 0, 0, -8.1874F, -1.6548F, -1.0F, 8, 2, 2, 0.0F));

		patte8 = new ModelRenderer(this);
		patte8.setRotationPoint(-4.0F, 23.0F, -2.0F);
		setRotationAngle(patte8, 0.0F, -0.2618F, -0.4363F);
		patte8.cubeList.add(new ModelBox(patte8, 0, 0, -8.1874F, -1.6548F, -4.0F, 8, 2, 2, 0.0F));
	}

	@Override
	public void render(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
		//this.setRotationAngles(f, f1, f2, f3, f4, f5, entity);
		t1.render(f5);
		t4.render(f5);
		t6.render(f5);
		t8.render(f5);
		t10.render(f5);
		t12.render(f5);
		t23.render(f5);
		t24.render(f5);
		t25.render(f5);
		t26.render(f5);
		patte1.render(f5);
		patte2.render(f5);
		patte3.render(f5);
		patte4.render(f5);
		patte5.render(f5);
		patte6.render(f5);
		patte7.render(f5);
		patte8.render(f5);
	}

	public void setRotationAngle(ModelRenderer modelRenderer, float x, float y, float z) {
		modelRenderer.rotateAngleX = x;
		modelRenderer.rotateAngleY = y;
		modelRenderer.rotateAngleZ = z;
	}

	public void setRotationAngles(float p_78087_1_, float p_78087_2_, float p_78087_3_, float p_78087_4_, float p_78087_5_, float p_78087_6_, Entity p_78087_7_)  {
		/*
		this.t1.rotateAngleY = p_78087_4_ / (180F / (float)Math.PI);
		this.t1.rotateAngleX = p_78087_5_ / (180F / (float)Math.PI);
		float var8 = ((float)Math.PI / 4F);
		this.patte1.rotateAngleZ = -var8;
		this.patte2.rotateAngleZ = var8;
		this.patte3.rotateAngleZ = -var8 * 0.74F;
		this.patte4.rotateAngleZ = var8 * 0.74F;
		this.patte5.rotateAngleZ = -var8 * 0.74F;
		this.patte6.rotateAngleZ = var8 * 0.74F;
		this.patte7.rotateAngleZ = -var8;
		this.patte8.rotateAngleZ = var8;
		float var9 = -0.0F;
		float var10 = 0.3926991F;
		this.patte1.rotateAngleY = var10 * 2.0F + var9;
		this.patte2.rotateAngleY = -var10 * 2.0F - var9;
		this.patte3.rotateAngleY = var10 * 1.0F + var9;
		this.patte4.rotateAngleY = -var10 * 1.0F - var9;
		this.patte5.rotateAngleY = -var10 * 1.0F + var9;
		this.patte6.rotateAngleY = var10 * 1.0F - var9;
		this.patte7.rotateAngleY = -var10 * 2.0F + var9;
		this.patte8.rotateAngleY = var10 * 2.0F - var9;
		float var11 = -(MathHelper.cos(p_78087_1_ * 0.6662F * 2.0F + 0.0F) * 0.4F) * p_78087_2_;
		float var12 = -(MathHelper.cos(p_78087_1_ * 0.6662F * 2.0F + (float)Math.PI) * 0.4F) * p_78087_2_;
		float var13 = -(MathHelper.cos(p_78087_1_ * 0.6662F * 2.0F + ((float)Math.PI / 2F)) * 0.4F) * p_78087_2_;
		float var14 = -(MathHelper.cos(p_78087_1_ * 0.6662F * 2.0F + ((float)Math.PI * 3F / 2F)) * 0.4F) * p_78087_2_;
		float var15 = Math.abs(MathHelper.sin(p_78087_1_ * 0.6662F + 0.0F) * 0.4F) * p_78087_2_;
		float var16 = Math.abs(MathHelper.sin(p_78087_1_ * 0.6662F + (float)Math.PI) * 0.4F) * p_78087_2_;
		float var17 = Math.abs(MathHelper.sin(p_78087_1_ * 0.6662F + ((float)Math.PI / 2F)) * 0.4F) * p_78087_2_;
		float var18 = Math.abs(MathHelper.sin(p_78087_1_ * 0.6662F + ((float)Math.PI * 3F / 2F)) * 0.4F) * p_78087_2_;
		this.patte1.rotateAngleY += var11;
		this.patte2.rotateAngleY += -var11;
		this.patte3.rotateAngleY += var12;
		this.patte4.rotateAngleY += -var12;
		this.patte5.rotateAngleY += var13;
		this.patte6.rotateAngleY += -var13;
		this.patte7.rotateAngleY += var14;
		this.patte8.rotateAngleY += -var14;
		this.patte1.rotateAngleZ += var15;
		this.patte2.rotateAngleZ += -var15;
		this.patte3.rotateAngleZ += var16;
		this.patte4.rotateAngleZ += -var16;
		this.patte5.rotateAngleZ += var17;
		this.patte6.rotateAngleZ += -var17;
		this.patte7.rotateAngleZ += var18;
		this.patte8.rotateAngleZ += -var18;
		 */
	}
}