package fr.vigoria.client.blocks.crates.vigornite;

import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.tileentity.TileEntity;

import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL12;

import fr.vigoria.client.resources.Resource;
import fr.vigoria.client.utils.Utils;

public class RendererCrateVigornite extends TileEntitySpecialRenderer {

    private static RendererCrateVigornite instance;
    private final ModelCrateVigornite model;

    public RendererCrateVigornite() {
        this.model = new ModelCrateVigornite();
    }

    public void render(int meta, double posX, double posY, double posZ) {
        GL11.glPushMatrix();
        GL11.glEnable(GL12.GL_RESCALE_NORMAL);
        GL11.glTranslatef((float)posX + 0.5F, (float)posY + 1.90F, (float)posZ + 0.5F);
        float rotation = 0;
        if (meta == 2) {
            rotation = 0;
        }
        if (meta == 3) {
            rotation = 180;
        }
        if (meta == 4) {
            rotation = 90;
        }
        if (meta == 5) {
            rotation = -90;
        }
        GL11.glRotatef((float)rotation, 0.0F, 1.0F, 0.0F);
        GL11.glRotatef(180.0F, 0.0F, 0.0F, 1.0F);
        GL11.glScalef(1.35F, 1.3F, 1.1F);
        Utils.setTexture(Resource.VIGORNITE_CHEST.getResource());
        this.model.render((Entity)null, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0625F);
        GL11.glPopMatrix();
    }

    public void renderTileEntityAt(TileEntityCrateVigornite entity, double posX, double posY, double posZ, float updateTicks) {
        int meta = 0;
        if (entity.hasWorldObj()) {
            meta = entity.getBlockMetadata();
        }
        this.render(meta, posX, posY, posZ);
    }

    public void renderTileEntityAt(TileEntity p_147500_1_, double p_147500_2_, double p_147500_4_, double p_147500_6_, float p_147500_8_) {
        this.renderTileEntityAt((TileEntityCrateVigornite) p_147500_1_, p_147500_2_, p_147500_4_, p_147500_6_, p_147500_8_);
    }

    public static RendererCrateVigornite getInstance() {
        if(instance == null) {
            instance = new RendererCrateVigornite();
        }
        return instance;
    }
}

