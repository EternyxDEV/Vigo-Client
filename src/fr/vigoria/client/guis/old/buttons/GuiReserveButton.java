package fr.vigoria.client.guis.old.buttons;

import org.lwjgl.opengl.GL11;

import fr.vigoria.client.reserve.ReserveItem;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.RenderItem;

public class GuiReserveButton extends GuiTexturedButton {

    /*
     *  FIELDS
     */

    private ReserveItem item;

    /*
     *  CONSTRUCTOR
     */

    public GuiReserveButton(int id, int x, int y, ReserveItem item) {

        super(id, x, y, 75, 25, "slot", null);

        this.item = item;
    }

    /*
     *  METHODS
     */

    @Override
    public void drawButton(Minecraft mc, int mouseX, int mouseY) {

        super.drawButton(mc, mouseX, mouseY);

        GL11.glEnable(GL11.GL_BLEND);
        GL11.glEnable(GL11.GL_LIGHTING);
        GL11.glEnable(GL11.GL_DEPTH_TEST);
        new RenderItem().renderItemAndEffectIntoGUI(mc.fontRenderer, mc.getTextureManager(), this.item.getItem(), this.field_146128_h + 3, this.field_146129_i + 4);
        GL11.glDisable(GL11.GL_DEPTH_TEST);
        GL11.glDisable(GL11.GL_LIGHTING);
        GL11.glDisable(GL11.GL_BLEND);

        this.drawCenteredString(mc.fontRenderer, "§fx" + this.item.getCount(), this.field_146128_h + 45, this.field_146129_i + 8, 0);
    }

    public ReserveItem getItem() {

        return this.item;
    }
}
