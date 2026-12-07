package fr.vigoria.client.guis.old.added;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.util.ResourceLocation;

import org.lwjgl.opengl.GL11;

public class GuiTexturedButton
  extends GuiButton
{
  ResourceLocation texture;
  ResourceLocation textureHover;
  ResourceLocation textureDisabled;
  protected float e;
  
  public GuiTexturedButton(int id, int x, int y, int width, int height, ResourceLocation texture, ResourceLocation textureHover, ResourceLocation textureDisabled)
  {
    super(id, x, y, width, height, "");
    
    this.texture = texture;
    this.textureHover = textureHover;
    this.textureDisabled = textureDisabled;
  }
  
  public void drawButton(Minecraft mc, int mouseX, int mouseY)
  {
    if (this.field_146125_m)
    {
      this.field_146123_n = ((mouseX >= this.field_146128_h) && (mouseY >= this.field_146129_i) && 
        (mouseX < this.field_146128_h + this.field_146120_f) && 
        (mouseY < this.field_146129_i + this.field_146121_g));
      
      GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
      
      GL11.glEnable(3042);
      OpenGlHelper.glBlendFunc(770, 771, 1, 0);
      GL11.glBlendFunc(770, 771);
      ResourceLocation texture;
      if (!this.enabled)
      {
        texture = this.textureDisabled;
      }
      else
      {
        if (this.field_146123_n) {
          texture = this.textureHover;
        } else {
          texture = this.texture;
        }
      }
      mc.getTextureManager().bindTexture(texture);
      
      drawTexturedModalRectButton(this.field_146128_h, this.field_146129_i, 0, 0, 150, 40);
      
      mouseDragged(mc, mouseX, mouseY);
    }
  }
  
  public void drawTexturedModalRectButton(int x, int y, int u, int v, int width, int height)
  {
    Tessellator tessellator = Tessellator.instance;
    tessellator.startDrawingQuads();
    GL11.glTexParameteri(3553, 10241, 9729);
    GL11.glTexParameteri(3553, 10240, 9729);
    tessellator.setColorRGBA_F(1.0F, 1.0F, 1.0F, 1.0F);
    tessellator.addVertexWithUV(x, y, this.zLevel, 0.0D, 0.0D);
    tessellator.addVertexWithUV(x, y + 40, this.zLevel, 0.0D, 1.0D);
    tessellator.addVertexWithUV(x + 150, y + 40, this.zLevel, 1.0D, 1.0D);
    tessellator.addVertexWithUV(x + 150, y, this.zLevel, 1.0D, 0.0D);
    tessellator.draw();
  }
}
