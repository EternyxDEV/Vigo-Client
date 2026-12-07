package fr.vigoria.client.elements;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL12;

import fr.vigoria.client.battlepass.reward.RewardFree;
import fr.vigoria.client.battlepass.types.BattleRarety;
import fr.vigoria.client.battlepass.types.RewardType;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.ResourceLocation;

public class RewardButton extends GuiButton {
    private ResourceLocation defaultTexture;
    private ResourceLocation hoveredTexture;
    private ResourceLocation locked = new ResourceLocation("minecraft", "textures/vigoria/battlepass/icones/lock_reward.png");
    private RewardFree item;
    private boolean isPremium, isLocked;

    public RewardButton(int id, int x, int y, int width, int height, RewardFree item, String defaultTexture, boolean isPremium, boolean isLocked, boolean playerPremium) {
        super(id, x, y, width, height, "");
        this.id = id;
        this.defaultTexture = new ResourceLocation("minecraft", "textures/vigoria/battlepass/icones/" + defaultTexture);
        this.hoveredTexture = new ResourceLocation("minecraft", "textures/vigoria/battlepass/icones/" + defaultTexture);
        this.item = item;
        this.isPremium = isPremium;
        this.isLocked = isLocked;
        if (!playerPremium){
            this.isLocked = true;
        }

    }


    public void drawButton(Minecraft minecraft, int mouseX, int mouseY) {
        boolean isHovered = (mouseX >= this.field_146128_h) && (mouseY >= this.field_146129_i) && (mouseX < this.field_146128_h + field_146120_f) && (mouseY < this.field_146129_i + field_146121_g);

        GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
        GL11.glDisable(2929);
        GL11.glDisable(3008);
        GL11.glEnable(3042);

        if (isHovered) {
            minecraft.getTextureManager().bindTexture(this.hoveredTexture);
            this.drawImage(this.field_146128_h, this.field_146129_i, 0, 0, field_146120_f - 5, field_146121_g - 5);
            //public void func_146283_a(List p_146283_1_, int p_146283_2_, int p_146283_3_)
            String str = !isPremium ? "§8Gratuit" : "§6Premium";
            
            drawHoveringText(Arrays.asList(new String[]{
                                    getType(this.item.getType()),
                                    getName("§e" + this.item.getName()),
                                    " ",
                                    "Money: " + this.item.getMoney(),
                                    "Type: " + str,
                                    "Rareté: " + getRarity(this.item.getRarity())
                            }), mouseX + 10, mouseY + 20, Minecraft.getMinecraft().fontRenderer, mouseX, mouseY + 100);
            
        } else {
            minecraft.getTextureManager().bindTexture(this.defaultTexture);
            this.drawImage(this.field_146128_h, this.field_146129_i, 0, 0, field_146120_f - 5, field_146121_g - 5);
        }

        GL11.glEnable(3042);
        GL11.glEnable(3008);
        GL11.glEnable(2929);
        
        GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
        GL11.glDisable(2929);
        GL11.glDisable(3008);
        GL11.glEnable(3042);
        
        if(isHovered) {
        if (isLocked) {
            minecraft.getTextureManager().bindTexture(this.locked);
            this.drawImage((this.field_146128_h + field_146120_f) - 12, this.field_146129_i - 4, 0, 0, 9, 9);
        	}
        } else {
            if (isLocked) {
                minecraft.getTextureManager().bindTexture(this.locked);
                this.drawImage((this.field_146128_h + field_146120_f) - 12, this.field_146129_i - 3, 0, 0, 9, 9);
            }	
        }
        
        GL11.glEnable(3042);
        GL11.glEnable(3008);
        GL11.glEnable(2929);
    }

    public void setText(String text) {
        this.displayString = text;
    }

    public void drawImage(int x, int y, int u, int v, int width, int height) {
        int uSize = width;
        int vSize = height;
        float scaledX = 1.0f / (float) uSize;
        float scaledY = 1.0f / (float) vSize;
        Tessellator tessellator = Tessellator.instance;
        tessellator.startDrawingQuads();
        tessellator.addVertexWithUV(x + 0, y + height, zLevel, (float) (u + 0) * scaledX, (float) (v + height) * scaledY);
        tessellator.addVertexWithUV(x + width, y + height, zLevel, (float) (u + width) * scaledX, (float) (v + height) * scaledY);
        tessellator.addVertexWithUV(x + width, y + 0, zLevel, (float) (u + width) * scaledX, (float) (v + 0) * scaledY);
        tessellator.addVertexWithUV(x + 0, y + 0, zLevel, (float) (u + 0) * scaledX, (float) (v + 0) * scaledY);
        tessellator.draw();
    }

    private String getRarity(int rarityInt) {
        String str = "";
        for (BattleRarety rarity : BattleRarety.values()) {
            if (rarity.value == rarityInt) {
                str = rarity.getRaretyColor() + rarity.raretyName;
            }
        }
        return str;
    }

    private String getType(int typeInt) {
        String str = "";
        for (RewardType type : RewardType.values()) {
            if (type.value == typeInt) {
                str = type.categoryColor + "§l" + type.categoryName;
            }
        }
        return str;
    }

    private String getName(String str){
        str = str
                .replace("&0", EnumChatFormatting.BLACK + "").replace("&1", EnumChatFormatting.DARK_BLUE + "")
                .replace("&2", EnumChatFormatting.DARK_GREEN + "").replace("&3", EnumChatFormatting.DARK_AQUA + "")
                .replace("&4", EnumChatFormatting.DARK_RED + "").replace("&5", EnumChatFormatting.DARK_PURPLE + "")
                .replace("&6", EnumChatFormatting.GOLD + "").replace("&7", EnumChatFormatting.GRAY + "")
                .replace("&8", EnumChatFormatting.DARK_GRAY + "").replace("&9", EnumChatFormatting.BLUE + "")
                .replace("&a", EnumChatFormatting.GREEN + "").replace("&b", EnumChatFormatting.AQUA + "")
                .replace("&c", EnumChatFormatting.RED + "").replace("&d", EnumChatFormatting.LIGHT_PURPLE + "")
                .replace("&e", EnumChatFormatting.YELLOW + "").replace("&f", EnumChatFormatting.WHITE + "")
                .replace("&k", EnumChatFormatting.OBFUSCATED + "").replace("&l", EnumChatFormatting.BOLD + "")
                .replace("&m", EnumChatFormatting.STRIKETHROUGH + "").replace("&n", EnumChatFormatting.UNDERLINE + "")
                .replace("&o", EnumChatFormatting.ITALIC + "").replace("&r", EnumChatFormatting.RESET + "");
        return str;
    }


    public void func_146283_a(List p_146283_1_, int p_146283_2_, int p_146283_3_) {
        if (!p_146283_1_.isEmpty()) {
            GL11.glDisable(GL12.GL_RESCALE_NORMAL);

            GL11.glDisable(GL11.GL_DEPTH_TEST);
            int var4 = 0;
            Iterator var5 = p_146283_1_.iterator();

            while (var5.hasNext()) {
                String var6 = (String) var5.next();
                int var7 = Minecraft.getMinecraft().currentScreen.fontRendererObj.getStringWidth(var6);

                if (var7 > var4) {
                    var4 = var7;
                }
            }

            int var14 = p_146283_2_ + 12;
            int var15 = p_146283_3_ - 12;
            int var8 = 8;

            if (p_146283_1_.size() > 1) {
                var8 += 2 + (p_146283_1_.size() - 1) * 10;
            }

            if (var14 + var4 > Minecraft.getMinecraft().currentScreen.width) {
                var14 -= 28 + var4;
            }

            if (var15 + var8 + 6 > Minecraft.getMinecraft().currentScreen.height) {
                var15 = Minecraft.getMinecraft().currentScreen.height - var8 - 6;
            }

            this.zLevel = 300.0F;
            Minecraft.getMinecraft().currentScreen.itemRender.zLevel = 300.0F;
            int var9 = -267386864;
            int var10 = -143570;
            //DRAW LIGHT BLUE LINE ITEM
            this.drawGradientRect(var14 - 4, var15 - 5, var14 + var4 + 3, var15 + var8 + 3, var10, var10);
            //BACKGROUND
            this.drawGradientRect(var14 - 3, var15 - 3, var14 + var4 + 3, var15 + var8 + 3, var10, var10);
            this.drawGradientRect(var14 - 3, var15 - 4, var14 + var4 + 3, var15 + var8 + 4, var9, var9);
            this.drawGradientRect(var14 - 4, var15 - 4, var14 - 3, var15 + var8 + 4, var9, var9);

            for (int var12 = 0; var12 < p_146283_1_.size(); ++var12) {
                String var13 = (String) p_146283_1_.get(var12);
                Minecraft.getMinecraft().currentScreen.fontRendererObj.drawStringWithShadow(var13, var14, var15, -1);

                if (var12 == 0) {
                    var15 += 2;
                }

                var15 += 10;
            }

            this.zLevel = 0.0F;
            Minecraft.getMinecraft().currentScreen.itemRender.zLevel = 0.0F;

            GL11.glEnable(GL11.GL_DEPTH_TEST);

            GL11.glEnable(GL12.GL_RESCALE_NORMAL);
        }
    }
}