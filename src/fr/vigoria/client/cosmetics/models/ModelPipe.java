package fr.vigoria.client.cosmetics.models;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBox;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;

public class ModelPipe extends ModelBase {

    ModelRenderer bipedHead;
    ModelRenderer bone;
    ModelRenderer bone2;


    public ModelPipe()
    {

        textureWidth = 64;
        textureHeight = 64;

        bipedHead = new ModelRenderer(this);
        bipedHead.setRotationPoint(0.0F, 0.0F, 0.0F);
        bipedHead.cubeList.add(new ModelBox(bipedHead, 0, 58, -1.5F, -3.15F, -12.0F, 3, 3, 3, -0.2F, false));

        bone = new ModelRenderer(this);
        bone.setRotationPoint(0.5F, -4.5F, -5.5F);
        bipedHead.addChild(bone);
        bone.cubeList.add(new ModelBox(bone, 0, 50, -1.0F, 1.5F, -0.5F, 1, 1, 2, 0.0F, false));

        bone2 = new ModelRenderer(this);
        bone2.setRotationPoint(0.0F, 0.35F, -1.2F);
        bone.addChild(bone2);
        setRotation(bone2, 0.3927F, 0.0F, 0.0F);
        bone2.cubeList.add(new ModelBox(bone2, 0, 53, -1.0F, 1.3478F, -3.7654F, 1, 1, 4, 0.1F, false));

        setRotation(bipedHead, 0.0F, (float) Math.toRadians(10.0F), 0.0F);

    }

    public void render(Entity entity, float f, float f1, float f2, float f3, float f4, float f5)
    {
        super.render(entity, f, f1, f2, f3, f4, f5);
        setRotationAngles(f, f1, f2, f3, f4, f5, entity);
        this.bipedHead.render(f5);
    }

    private void setRotation(ModelRenderer model, float x, float y, float z)
    {
        model.rotateAngleX = x;
        model.rotateAngleY = y;
        model.rotateAngleZ = z;
    }

    public void setRotationAngles(float f, float f1, float f2, float f3, float f4, float f5, Entity entity)
    {
        super.setRotationAngles(f, f1, f2, f3, f4, f5, entity);
    }
}

