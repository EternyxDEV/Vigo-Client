package fr.vigoria.client.guis.old.buttons;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;
import java.util.List;

public class GuiTexturedButton extends GuiButton {

    /*
     *  FIELDS
     */

    protected String texture;
    private List<String> description;

    /*
     *  CONSTRUCTOR
     */

    public GuiTexturedButton(int id, int x, int y, int width, int height, String texture, List<String> description) {

        super(id, x, y, width, height, "");
        this.texture = texture;
        this.description = description;
    }

    /*
     *  METHODS
     */

    @Override
    public void drawButton(Minecraft mc, int mouseX, int mouseY) {

        if(this.field_146125_m) {

            this.field_146123_n = mouseX >= this.field_146128_h && mouseY >= this.field_146129_i && mouseX < this.field_146128_h + this.field_146120_f && mouseY < this.field_146129_i + this.field_146121_g;
            
            if(texture == "main")
            	return;
            
            GL11.glEnable(GL11.GL_BLEND);
            GL11.glColor4f(1F, 1F, 1F, 1F);
            mc.getTextureManager().bindTexture(new ResourceLocation("textures/gui/" + this.texture + ".png"));
            this.func_146110_a(this.field_146128_h, this.field_146129_i, 0, 0, this.field_146120_f, this.field_146121_g, this.field_146120_f, this.field_146121_g);

        }
    }

    public List<String> getDescription() {

        return this.description;
    }
}
