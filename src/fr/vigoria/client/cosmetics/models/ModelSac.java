package fr.vigoria.client.cosmetics.models;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBox;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;

public class ModelSac extends ModelBase {

    ModelRenderer bipedBody;


    public ModelSac()
    {
        textureWidth = 64;
        textureHeight = 64;
        bipedBody = new ModelRenderer(this);
        bipedBody.setRotationPoint(0.0F, 0.0F, 0.0F);
        bipedBody.cubeList.add(new ModelBox(bipedBody, 0, 42, -4.0F, 2.0F, 2.0F, 8, 10, 4, 0.0F, false));
        bipedBody.cubeList.add(new ModelBox(bipedBody, 0, 20, -3.0F, 9.0F, 6.0F, 6, 3, 1, 0.0F, false));
        bipedBody.cubeList.add(new ModelBox(bipedBody, 0, 13, -4.0F, 3.0F, 6.0F, 8, 3, 1, 0.0F, false));
        bipedBody.cubeList.add(new ModelBox(bipedBody, 0, 17, -1.0F, 6.0F, 5.6F, 2, 1, 1, 0.0F, false));
        bipedBody.cubeList.add(new ModelBox(bipedBody, 0, 6, 4.0F, 3.5F, 2.5F, 1, 4, 3, 0.0F, false));
        bipedBody.cubeList.add(new ModelBox(bipedBody, 0, 6, -5.0F, 3.5F, 2.5F, 1, 4, 3, 0.0F, true));
        bipedBody.cubeList.add(new ModelBox(bipedBody, 0, 0, 4.0F, 8.5F, 2.5F, 1, 3, 3, 0.0F, false));
        bipedBody.cubeList.add(new ModelBox(bipedBody, 0, 0, -5.0F, 8.5F, 2.5F, 1, 3, 3, 0.0F, true));
        bipedBody.cubeList.add(new ModelBox(bipedBody, 0, 56, -6.0F, -1.0F, 2.5F, 12, 4, 4, 0.0F, false));

    }

    public void render(Entity entity, float f, float f1, float f2, float f3, float f4, float f5)
    {
        super.render(entity, f, f1, f2, f3, f4, f5);
        setRotationAngles(f, f1, f2, f3, f4, f5, entity);
        this.bipedBody.render(f5);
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

