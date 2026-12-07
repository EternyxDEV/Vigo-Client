package fr.vigoria.client.SacBombe;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBox;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;

public class ModelSacBombe extends ModelBase {
    private final ModelRenderer bone;

    public ModelSacBombe() {
        textureWidth = 128;
        textureHeight = 128;

        bone = new ModelRenderer(this);
        bone.setRotationPoint(0.0F, 23.0F, 0.0F);
        bone.cubeList.add(new ModelBox(bone, 0, 14, -6.0F, -4.0F, -7.0F, 12, 1, 13, 0.0F, false));
        bone.cubeList.add(new ModelBox(bone, 0, 28, -6.5F, -4.5F, -5.0F, 13, 6, 6, 0.0F, false));
        bone.cubeList.add(new ModelBox(bone, 43, 34, -1.5F, -3.0F, -9.0F, 3, 3, 10, 0.02F, false));
        bone.cubeList.add(new ModelBox(bone, 10, 44, -5.5F, -1.5F, -13.0F, 10, 0, 6, 0.0F, false));
        bone.cubeList.add(new ModelBox(bone, 40, 18, 2.5F, -3.0F, -9.0F, 3, 3, 10, 0.02F, false));
        bone.cubeList.add(new ModelBox(bone, 0, 40, -5.5F, -3.0F, -9.0F, 3, 3, 10, 0.02F, false));
        bone.cubeList.add(new ModelBox(bone, 0, 0, -6.0F, 0.0F, -7.0F, 12, 1, 13, 0.0F, false));
        bone.cubeList.add(new ModelBox(bone, 36, 47, -5.0F, -3.0F, 5.0F, 10, 3, 1, 0.0F, false));
        bone.cubeList.add(new ModelBox(bone, 37, 1, 5.0F, -3.0F, -7.0F, 1, 3, 13, 0.0F, false));
        bone.cubeList.add(new ModelBox(bone, 25, 28, -6.0F, -3.0F, -7.0F, 1, 3, 13, 0.0F, false));
    }

    @Override
    public void render(Entity entity, float f, float f1, float f2, float f3, float f4, float f5) {
        bone.render(f5);
    }

    public void renderModel(float f5) {
        bone.render(f5);
    }

    public void setRotationAngle(ModelRenderer modelRenderer, float x, float y, float z) {
        modelRenderer.rotateAngleX = x;
        modelRenderer.rotateAngleY = y;
        modelRenderer.rotateAngleZ = z;
    }
}