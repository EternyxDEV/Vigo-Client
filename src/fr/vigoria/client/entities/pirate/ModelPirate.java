package fr.vigoria.client.entities.pirate;

import net.minecraft.client.model.ModelBiped;
import net.minecraft.client.model.ModelBox;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.MathHelper;

public class ModelPirate extends ModelBiped {

    private final ModelRenderer head;
    private final ModelRenderer body;
    private final ModelRenderer leftArm;
    private final ModelRenderer rightArm;
    private final ModelRenderer bone;
    private final ModelRenderer leftLeg;
    private final ModelRenderer rightLeg;

    public ModelPirate() {
        textureWidth = 64;
        textureHeight = 64;

        head = new ModelRenderer(this);
        head.setRotationPoint(0.0F, 0.0F, 0.0F);
        head.cubeList.add(new ModelBox(head, 0, 0, -4.0F, -8.0F, -4.0F, 8, 8, 8, 0.0F));
        head.cubeList.add(new ModelBox(head, 0, 32, -5.0F, -9.0F, -5.0F, 10, 2, 10, 0.0F));
        head.cubeList.add(new ModelBox(head, 0, 51, -2.0F, -11.0F, -6.0F, 4, 3, 10, 0.0F));
        head.cubeList.add(new ModelBox(head, 0, 45, -4.95F, -10.0F, 3.1F, 10, 2, 2, 0.0F));
        head.cubeList.add(new ModelBox(head, 31, 53, 3.05F, -10.0F, -3.9F, 2, 1, 7, 0.0F));
        head.cubeList.add(new ModelBox(head, 31, 53, -4.95F, -10.0F, -3.9F, 2, 1, 7, 0.0F));



        body = new ModelRenderer(this);
        body.setRotationPoint(0.0F, 0.0F, 0.0F);
        body.cubeList.add(new ModelBox(body, 16, 16, -4.0F, 0.0F, -2.0F, 8, 12, 4, 0.0F));

        leftArm = new ModelRenderer(this);
        leftArm.setRotationPoint(-5.0F, 2.0F, 0.0F);
        leftArm.cubeList.add(new ModelBox(leftArm, 40, 16, -3.0F, -2.0F, -2.0F, 4, 12, 4, 0.0F));

        rightArm = new ModelRenderer(this);
        rightArm.setRotationPoint(5.0F, 2.0F, 0.0F);
        rightArm.cubeList.add(new ModelBox(rightArm, 40, 16, -1.0F, -2.0F, -2.0F, 4, 12, 4, 0.0F));
        rightArm.cubeList.add(new ModelBox(rightArm, 35, 0, 0.0F, 7.9F, -4.0F, 2, 2, 7, 0.0F));
        rightArm.cubeList.add(new ModelBox(rightArm, 39, 32, 1.0F, 9.9F, -4.0F, 0, 2, 7, 0.0F));
        rightArm.cubeList.add(new ModelBox(rightArm, 46, 0, 0.0F, 6.4F, -5.0F, 2, 5, 2, 0.0F));
        rightArm.cubeList.add(new ModelBox(rightArm, 40, 32, 1.0F, 6.1F, -16.0F, 0, 5, 11, 0.0F));

        bone = new ModelRenderer(this);
        bone.setRotationPoint(1.0F, 9.6F, -10.0F);
        //setRotationAngle(bone, -0.2618F, 0.0F, 0.0F);
        rightArm.addChild(bone);

        leftLeg = new ModelRenderer(this);
        leftLeg.setRotationPoint(-1.9F, 12.0F, 0.0F);
        leftLeg.cubeList.add(new ModelBox(leftLeg, 0, 16, -2.0F, 0.0F, -2.0F, 4, 12, 4, 0.0F));

        rightLeg = new ModelRenderer(this);
        rightLeg.setRotationPoint(1.9F, 12.0F, 0.0F);
        rightLeg.cubeList.add(new ModelBox(rightLeg, 0, 16, -2.0F, 0.0F, -2.0F, 4, 12, 4, 0.0F));
    }

    @Override
    public void render(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
        setRotationAngles(f, f1, f2, f3, f4, f5, entity);

        head.renderWithRotation(f5);
        body.renderWithRotation(f5);
        leftArm.renderWithRotation(f5);
        rightArm.renderWithRotation(f5);
        leftLeg.renderWithRotation(f5);
        rightLeg.renderWithRotation(f5);
    }

    @Override
    public void setLivingAnimations(EntityLivingBase p_78086_1_, float p_78086_2_, float p_78086_3_, float p_78086_4_)
    {
        //this.aimedBow = ((EntitySkeleton)p_78086_1_).getSkeletonType() == 1;
        super.setLivingAnimations(p_78086_1_, p_78086_2_, p_78086_3_, p_78086_4_);
    }
    @Override
    public void setRotationAngles(float p_78087_1_, float p_78087_2_, float p_78087_3_, float p_78087_4_, float p_78087_5_, float p_78087_6_, Entity p_78087_7_)
    {
        //super.setRotationAngles(p_78087_1_, p_78087_2_, p_78087_3_, p_78087_4_, p_78087_5_, p_78087_6_, p_78087_7_);

        this.head.rotateAngleY = p_78087_4_ / (180F / (float)Math.PI);
        this.head.rotateAngleX = p_78087_5_ / (180F / (float)Math.PI);
        //this.tete1.rotateAngleY = p_78087_4_ / (180F / (float)Math.PI);
        //this.tete1.rotateAngleX = p_78087_5_ / (180F / (float)Math.PI);

        this.rightArm.rotateAngleX = MathHelper.cos(p_78087_1_ * 0.6662F + (float)Math.PI) * 2.0F * p_78087_2_ * 0.5F;
        this.leftArm.rotateAngleX = MathHelper.cos(p_78087_1_ * 0.6662F) * 2.0F * p_78087_2_ * 0.5F;
        this.rightArm.rotateAngleZ = 0.0F;
        this.leftArm.rotateAngleZ = 0.0F;
        this.rightLeg.rotateAngleX = MathHelper.cos(p_78087_1_ * 0.6662F) * 1.4F * p_78087_2_;
        this.leftLeg.rotateAngleX = MathHelper.cos(p_78087_1_ * 0.6662F + (float)Math.PI) * 1.4F * p_78087_2_;
        this.rightLeg.rotateAngleY = 0.0F;
        this.leftLeg.rotateAngleY = 0.0F;

        this.rightArm.rotateAngleZ += MathHelper.cos(p_78087_3_ * 0.09F) * 0.05F + 0.05F;
        this.leftArm.rotateAngleZ -= MathHelper.cos(p_78087_3_ * 0.09F) * 0.05F + 0.05F;
        this.rightArm.rotateAngleX += MathHelper.sin(p_78087_3_ * 0.067F) * 0.05F;
        this.leftArm.rotateAngleX -= MathHelper.sin(p_78087_3_ * 0.067F) * 0.05F;

	       /*float var8 = MathHelper.sin(this.onGround * (float)Math.PI);
	       float var9 = MathHelper.sin((1.0F - (1.0F - this.onGround) * (1.0F - this.onGround)) * (float)Math.PI);
	       this.brasdroite.rotateAngleZ = 0.0F;
	       this.brasgauche.rotateAngleZ = 0.0F;
	       this.brasdroite.rotateAngleY = -(0.1F - var8 * 0.6F);
	       this.brasgauche.rotateAngleY = 0.1F - var8 * 0.6F;
	       this.brasdroite.rotateAngleX = -((float)Math.PI / 2F);
	       this.brasgauche.rotateAngleX = -((float)Math.PI / 2F);
	       this.brasdroite.rotateAngleX -= var8 * 1.2F - var9 * 0.4F;
	       this.brasgauche.rotateAngleX -= var8 * 1.2F - var9 * 0.4F;
	       this.brasdroite.rotateAngleZ += MathHelper.cos(p_78087_3_ * 0.09F) * 0.05F + 0.05F;
	       this.brasgauche.rotateAngleZ -= MathHelper.cos(p_78087_3_ * 0.09F) * 0.05F + 0.05F;
	       this.brasdroite.rotateAngleX += MathHelper.sin(p_78087_3_ * 0.067F) * 0.05F;
	       this.brasgauche.rotateAngleX -= MathHelper.sin(p_78087_3_ * 0.067F) * 0.05F;*/
    }
}