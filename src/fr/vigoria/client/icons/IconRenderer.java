package fr.vigoria.client.icons;

import com.google.common.collect.Lists;

import fr.vigoria.client.utils.Colors;
import fr.vigoria.client.utils.Utils;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.util.Tuple;
import org.lwjgl.opengl.GL11;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Pattern;

public class IconRenderer {

    private static final StringBuilder STRING_BUILDER = new StringBuilder();
    private static final Integer STRING_BUILDER_CAPACITY = 20;
    public static final char EMOTE_DELIMITER = ':';

    /**
     * Permet de récupérer une icone à partir d'un texte
     */
    public static IconRegistry getIcon(String content, int index) {
        int length = content.length();
        if (index >= length) {
            return null;
        }
        //Si il s'agit d'un début d'icone alors on cherche à la compléter
        char charAtIndex = content.charAt(index);
        if(charAtIndex == EMOTE_DELIMITER && index + 1 < length) {
            STRING_BUILDER.setLength(0);
            STRING_BUILDER.append(charAtIndex);
            //Alors on passe dans tout les élements qui suivent
            //jusqu'à tomber sur la fin de l'icone
            boolean completed = false;
            for(int count = index + 1; count < length; count++) {
                if(count >= (index + STRING_BUILDER_CAPACITY)) {
                    break;
                }
                charAtIndex = content.charAt(count);

                if(isValidChar(charAtIndex)) {
                    STRING_BUILDER.append(charAtIndex);
                    if(charAtIndex == EMOTE_DELIMITER) {
                        completed = true;
                        break;
                    }
                }
            }
            //Si on complète l'icone alors on essaye de la trouver
            if(completed) {
                return Arrays.stream(IconRegistry.values())
                        .filter(icon -> icon.getCode().equalsIgnoreCase(STRING_BUILDER.toString()))
                        .findFirst()
                        .orElse(null);
            }
            return null;
        }
        return null;
    }

    public static ChatEmoji getEmoji(String content, int index) {
        if (content == null || index < 0 || index >= content.length() || content.charAt(index) != EMOTE_DELIMITER) return null;
        int end = content.indexOf(EMOTE_DELIMITER, index + 1);
        if (end < 0 || end - index > 16) return null;
        return ChatEmoji.fromCode(content.substring(index, end + 1));
    }

    /**
     * Permet de récupérer la largeur d'une icone
     */
    public static int getEmoteWidth(String text) {
        int width = 0;
        for (int count = 0; count < text.length(); ++count) {
            IconRegistry icon = getIcon(text, count);
            if(icon != null) {
                width += icon.getWidth();
                width -= Utils.minecraft.fontRenderer.getDefaultStringWidth(icon.getCode());
            } else {
                ChatEmoji emoji = getEmoji(text, count);
                if (emoji != null) {
                    width += ChatEmoji.DISPLAY_SIZE;
                    width -= Utils.minecraft.fontRenderer.getDefaultStringWidth(emoji.getCode());
                }
            }
        }
        return width;
    }

    /**
     * Permet de savoir si un caractère est autorisé dans le nom d'une icone
     */
    public static boolean isValidChar(char ch) {
        String digitRegex = "\\d"; // Pour les chiffres
        String hyphenRegex = "-"; // Pour le tiret
        String underscoreRegex = "_"; // Pour le tiret bas
        String letterRegex = "[a-zA-Z]"; // Pour les lettres en minuscule ou majuscule
        if(ch == EMOTE_DELIMITER) {
            return true;
        } else if (Pattern.matches(digitRegex, String.valueOf(ch))) {
          return true;
        } else if (String.valueOf(ch).equals(hyphenRegex)) {
            return true;
        } else if (String.valueOf(ch).equals(underscoreRegex)) {
            return true;
        } else return Pattern.matches(letterRegex, String.valueOf(ch));
    }

    /**
     * Permet d'afficher une icone
     */
    public static void renderIcon(IconRegistry icon, int posX, int posY, int width, int height, float alpha) {
        GL11.glPushMatrix();
        Utils.setGlColor(Colors.WHITE.getLightValue(), alpha);
        GL11.glEnable(GL11.GL_BLEND);
        OpenGlHelper.glBlendFunc(770, 771, 1, 0);
        Utils.setTexture(icon.getResourceLocation());
        Utils.displayImageSized(posX, posY - 1, 0, 0, width, height);
        Utils.setGlColor(Colors.WHITE.getLightValue(), alpha);
        GL11.glDisable(GL11.GL_BLEND);
        GL11.glPopMatrix();
    }

    public static void renderEmoji(ChatEmoji emoji, int posX, int posY, int width, int height, float alpha) {
        if (emoji == null) return;
        GL11.glPushMatrix();
        GL11.glColor4f(1.0F, 1.0F, 1.0F, alpha);
        GL11.glEnable(GL11.GL_BLEND);
        OpenGlHelper.glBlendFunc(770, 771, 1, 0);
        Minecraft.getMinecraft().getTextureManager().bindTexture(emoji.getAtlas());
        float u0 = emoji.getU() / 512.0F;
        float v0 = emoji.getV() / 512.0F;
        float u1 = (emoji.getU() + ChatEmoji.CELL_SIZE) / 512.0F;
        float v1 = (emoji.getV() + ChatEmoji.CELL_SIZE) / 512.0F;
        Tessellator tessellator = Tessellator.instance;
        tessellator.startDrawingQuads();
        tessellator.addVertexWithUV(posX, posY + height, 0.0D, u0, v1);
        tessellator.addVertexWithUV(posX + width, posY + height, 0.0D, u1, v1);
        tessellator.addVertexWithUV(posX + width, posY, 0.0D, u1, v0);
        tessellator.addVertexWithUV(posX, posY, 0.0D, u0, v0);
        tessellator.draw();
        GL11.glDisable(GL11.GL_BLEND);
        GL11.glPopMatrix();
    }
}
