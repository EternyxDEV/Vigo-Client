package fr.vigoria.client.blocks.models;

import fr.vigoria.client.blocks.tileentity.TileEntityDecrafteur;
import fr.vigoria.client.blocks.tileentity.TileEntityFermanteur;
import fr.vigoria.client.resources.Resource;
import fr.vigoria.client.utils.Utils;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.tileentity.TileEntity;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL12;

/** Renders the custom 3D meshes used by the decrafteur and fermenter. */
public class RendererMachineModels extends TileEntitySpecialRenderer {
    private static RendererMachineModels instance;
    private final ModelDecrafteur decrafteurModel = new ModelDecrafteur();
    private final ModelFermenteur fermenterModel = new ModelFermenteur();

    public static RendererMachineModels getInstance() {
        if (instance == null) {
            instance = new RendererMachineModels();
        }
        return instance;
    }

    public void renderDecrafteur(int meta, double x, double y, double z) {
        renderModel(Resource.DECRAFTEUR, decrafteurModel, meta, x, y, z, 1.0F, 1.0F, 1.0F);
    }

    public void renderFermenteur(int meta, double x, double y, double z) {
        renderModel(Resource.FERMENTEUR, fermenterModel, meta, x, y, z, 1.0F, 1.0F, 1.0F);
    }

    private void renderModel(Resource texture, net.minecraft.client.model.ModelBase model, int meta,
                             double x, double y, double z, float scaleX, float scaleY, float scaleZ) {
        GL11.glPushMatrix();
        GL11.glEnable(GL12.GL_RESCALE_NORMAL);
        GL11.glTranslatef((float)x + 0.5F, (float)y + 1.5F, (float)z + 0.5F);
        float rotation = meta == 3 ? 180.0F : (meta == 4 ? 90.0F : (meta == 5 ? -90.0F : 0.0F));
        GL11.glRotatef(rotation, 0.0F, 1.0F, 0.0F);
        GL11.glRotatef(180.0F, 0.0F, 0.0F, 1.0F);
        GL11.glScalef(scaleX, scaleY, scaleZ);
        Utils.setTexture(texture.getResource());
        model.render((Entity)null, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0625F);
        GL11.glPopMatrix();
    }

    @Override
    public void renderTileEntityAt(TileEntity tile, double x, double y, double z, float partialTicks) {
        int meta = tile.hasWorldObj() ? tile.getBlockMetadata() : 0;
        if (tile instanceof TileEntityDecrafteur) {
            renderDecrafteur(meta, x, y, z);
        } else if (tile instanceof TileEntityFermanteur) {
            renderFermenteur(meta, x, y, z);
        }
    }
}
