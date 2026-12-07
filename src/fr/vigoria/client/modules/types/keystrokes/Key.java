package fr.vigoria.client.modules.types.keystrokes;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.settings.KeyBinding;
import org.lwjgl.input.Keyboard;

public class Key {

   private final Minecraft mc = Minecraft.getMinecraft();
   private final KeyBinding key;
   private final int xOffset;
   private final int yOffset;
   private boolean wasPressed = true;
   private long lastPress = 0L;
   private int color = 255;
   private double textBrightness = 1.0D;

   public Key(KeyBinding key, int xOffset, int yOffset) {
      this.key = key;
      this.xOffset = xOffset;
      this.yOffset = yOffset;
   }

   public void renderKey(int x, int y, int textColor) {
      boolean pressed = this.key.getIsKeyPressed();
      int keyCode = this.key.getKeyCode();
      if(keyCode < 0) {
    	  keyCode = 0;
      }
      String name = Keyboard.getKeyName(keyCode);
      if(pressed != this.wasPressed) {
         this.wasPressed = pressed;
         this.lastPress = System.currentTimeMillis();
      }

      if(pressed) {
         this.color = Math.min(255, (int)(2L * (System.currentTimeMillis() - this.lastPress)));
         this.textBrightness = Math.max(0.0D, 1.0D - (double)(System.currentTimeMillis() - this.lastPress) / 20.0D);
      } else {
         this.color = Math.max(0, 255 - (int)(2L * (System.currentTimeMillis() - this.lastPress)));
         this.textBrightness = Math.min(1.0D, (double)(System.currentTimeMillis() - this.lastPress) / 20.0D);
      }

      Gui.drawRect(x + this.xOffset, y + this.yOffset, x + this.xOffset + 22, y + this.yOffset + 22, 2013265920 + (this.color << 16) + (this.color << 8) + this.color);
      int red = textColor >> 16 & 255;
      int green = textColor >> 8 & 255;
      int blue = textColor & 255;
      this.mc.fontRenderer.drawString(name, x + this.xOffset + 8, y + this.yOffset + 8, -16777216 + ((int)((double)red * this.textBrightness) << 16) + ((int)((double)green * this.textBrightness) << 8) + (int)((double)blue * this.textBrightness));
   }
}
