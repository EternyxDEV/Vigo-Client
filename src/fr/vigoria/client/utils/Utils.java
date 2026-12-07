package fr.vigoria.client.utils;

import java.awt.Desktop;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.math.BigInteger;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;
import java.security.MessageDigest;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;
import java.util.Random;

import net.minecraft.client.gui.FontRenderer;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL12;

import com.google.common.collect.Lists;

import fr.vigoria.client.resources.Resource;
import lombok.Getter;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.ResourceLocation;

import javax.swing.*;

public class Utils {

	public static final Integer UNDEFINED_VALUE = -1;
	public static String LINE = color("&8&m------------------------");
	public static Minecraft minecraft = Minecraft.getMinecraft();
	private static DecimalFormat formatter = (DecimalFormat) NumberFormat.getInstance(Locale.US);
	private static @Getter int mouseX, mouseY;
	
	public static void setMousePositions(int posX, int posY) {
		mouseX = posX;
		mouseY = posY;
	}

	public static String toStringOnOff(boolean value) {
		return color(value ? "&aOui" : "&cNon");
	}

    public static String formattingMoney(double money) {
        if (money < 1000) {
             return String.format("%.2f", money);
        } else if (money < 1000000) {
             return String.format("%.2fK", money / 1000);
        } else if (money < 1000000000) {
             return String.format("%.2fM", money / 1000000);
        } else if (money < 1000000000000L) {
             return String.format("%.2fG", money / 1000000000);
        } else {
             return String.format("%.2fT", money / 1000000000000L);
        }
   }
	
	public static void setGlColor(int color) {
		float alpha = (float) (color >> 24 & 255) / 255.0F;
		setGlColor(color, alpha);
	}

	public static void setGlColor(int color, float transparency) {
		float red = (float) (color >> 16 & 255) / 255.0F;
		float blue = (float) (color >> 8 & 255) / 255.0F;
		float green = (float) (color & 255) / 255.0F;
		GL11.glColor4f(red, blue, green, transparency);
	}

	public static String color(String textToTranslate) {
		char[] b = textToTranslate.toCharArray();
		for (int i = 0; i < b.length - 1; i++) {
			if (b[i] == '&' && "0123456789AaBbCcDdEeFfKkLlMmNnOoRr".indexOf(b[i + 1]) > -1) {
				b[i] = '\u00a7';
				b[i + 1] = Character.toLowerCase(b[i + 1]);
			}
		}
		return new String(b);
	}

	public static String ellipsis(final String text, int length) {
		length += Math.ceil(text.replaceAll("[^iIl]", "").length() / 2.0d);

		if (text.length() > length) {
			return text.substring(0, length - 3) + "...";
		}

		return text;
	}

	public static String formatValue(double amount) {
		DecimalFormatSymbols symbols = formatter.getDecimalFormatSymbols();
		symbols.setGroupingSeparator(',');
		formatter.setDecimalFormatSymbols(symbols);
		return formatter.format(amount);
	}

	// Permet d'envoyer un message au nom du joueur
	public static void sendChatMessage(String message) {
		minecraft.thePlayer.sendChatMessage(message);
	}

	public static boolean isEmpty(String value) {
		return value.contains(" ") || value.isEmpty();
	}

	public static void closeCurrentScreen() {
		minecraft.displayGuiScreen((GuiScreen) null);
	}

	public static void displayScreen(GuiScreen screen) {
		minecraft.displayGuiScreen(screen);
	}
	    
	public static int getStringWidth(String value) {
		return minecraft.fontRenderer.getStringWidth(Utils.color(value));
	}

	public static void displayString(String value, int posX, int posY) {
		 minecraft.fontRenderer.drawStringWithShadow(color(value), posX, posY, Colors.GRAY.getDarkValue());
	}

	public static boolean verifyLauncherToken(String token, String username) {
		int size = token.length();
		if(size < 48) {
			return false;
		}
		String generated = md5(username);
		if(!token.contains(generated)) {
			return false;
		}
		//String firstSection = token.substring(0, 6);
		//String lastSection = token.substring(38, size);
		String hash = token.substring(6, 38);
        return !hash.equalsIgnoreCase(generated);
    }

	public static String md5(String text) {
		String hashtext = null;
		try {
			String plaintext = text;
			MessageDigest m = MessageDigest.getInstance("MD5");
			m.reset();
			m.update(plaintext.getBytes());
			byte[] digest = m.digest();
			BigInteger bigInt = new BigInteger(1,digest);
			hashtext = bigInt.toString(16);
			// Now we need to zero pad it if you actually want the full 32 chars.
			while(hashtext.length() < 32 ){
				hashtext = "0"+hashtext;
			}
		} catch (Exception e1) {
			JOptionPane.showMessageDialog(null,e1.getClass().getName() + ": " + e1.getMessage());
		}
		return hashtext;
	}

	public static void displayStringScaled(String value, int posX, int posY) {
		float scale = 0.75f;
		boolean unicodeFlag = minecraft.fontRenderer.getUnicodeFlag();
		minecraft.fontRenderer.setUnicodeFlag(true);
		GL11.glScalef(scale, scale, 1.0f);
		minecraft.fontRenderer.setUnicodeFlag(unicodeFlag);
		minecraft.fontRenderer.drawStringWithShadow(color(value), posX, posY, Colors.GRAY.getDarkValue());
	}

	public static void createBrowserConnection(String address) {
		URI connection = URI.create(address);
		try {
			Desktop.getDesktop().browse(connection);
		} catch (IOException exception) {
			exception.printStackTrace();
		}
	}
	
	public String getContent(String url) {
		try {
			URL website = new URL(url);
			HttpURLConnection connection = (HttpURLConnection) website.openConnection();
			BufferedReader reader = new BufferedReader(new InputStreamReader(connection.getInputStream()));
			String retu = reader.readLine();
			reader.close();
			return retu;
		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}
	
	public static List<String> truncateText(String text, int maxLength) {
		String[] split = text.split(" ");
		List<String> result = Lists.newArrayListWithCapacity(split.length);
		String sentence = "";

		for (String word : split) {
			if (((sentence.length() + word.length()) + 1) >= maxLength) {
				result.add(sentence);
				sentence = "";
			}
			sentence += word + " ";
		}
		result.add(sentence);
		return result;
	}
	
	public static List<String> truncateText(List<String> lines, int maxLength) {
		List<String> finalLines = Lists.newArrayList();
		for(String line : lines) {
			List<String> multipliedLines = truncateText(line, maxLength);
			finalLines.addAll(multipliedLines);
		}
		return finalLines;
	}

	public static int getListWidth(List<String> lines) {
		int width = 0;
		for(String line : lines) {
			int lineWidth = getStringWidth(line);
			if(lineWidth > width) {
				width = lineWidth;
			}
		}
		return width;
	}

	public static int randomInt(int min, int max) {
		Random random = new Random();
		int range = max - min + 1;
        return random.nextInt(range) + min;
	}
	public static void setTexture(ResourceLocation resource) {
		minecraft.getTextureManager().bindTexture(resource);
	}

	public static void displayIcon(Resource resource, int posX, int posY, int width, int height) {
		displayIcon(Colors.WHITE.getLightValue(), resource, posX, posY, width, height);
	}

	public static void displayIcon(int color, Resource resource, int posX, int posY, int width, int height) {
		displayIcon(color, resource.getResource(), posX, posY, width, height);
	}

    /*public static void displayLogo(int posX, int posY, int width, int height) {
    	displayIcon(Colors.WHITE.getDarkValue(), Resource.LOGO, posX, posY, width, height);
    }*/

	public static void displayIcon(ResourceLocation resource, int posX, int posY, int width, int height) {
		displayIcon(Colors.WHITE.getLightValue(), resource, posX, posY, width, height);
	}

	public static void displayIcon(int color, ResourceLocation resource, int posX, int posY, int width, int height) {
		setGlColor(color);
		GL11.glEnable(GL11.GL_ALPHA_TEST);
		GL11.glEnable(GL11.GL_BLEND);
		GL11.glDisable(GL11.GL_DEPTH_TEST);
		OpenGlHelper.glBlendFunc(770, 771, 1, 0);
		setTexture(resource);
		displayImageSized(posX, posY, 0, 0, width, height);
		GL11.glDisable(GL11.GL_BLEND);
	}

	public static void displayImageSized(float posX, float posY, int u, int v, float width, float height) {
		float scaledX = 1.0F / width;
		float scaledY = 1.0F / height;
		Tessellator tessellator = Tessellator.instance;
		tessellator.startDrawingQuads();
		tessellator.addVertexWithUV(posX, posY + height, 0, u * scaledX, (v + height) * scaledY);
		tessellator.addVertexWithUV(posX + width, posY + height, 0, (u + width) * scaledX, (v + height) * scaledY);
		tessellator.addVertexWithUV(posX + width, posY, 0, (u + width) * scaledX, v * scaledY);
		tessellator.addVertexWithUV(posX, posY, 0, u * scaledX, v * scaledY);
		tessellator.draw();
	}
	
	public static void displayGradientColor(int posX, int posY, int width, int height, int firstColor, int secondColor) {
		float firstAlpha = (float) (firstColor >> 24 & 255) / 255.0F;
		float firstRed = (float) (firstColor >> 16 & 255) / 255.0F;
		float firstBlue = (float) (firstColor >> 8 & 255) / 255.0F;
		float firstGreen = (float) (firstColor & 255) / 255.0F;
		float secondAlpha = (float) (secondColor >> 24 & 255) / 255.0F;
		float secondRed = (float) (secondColor >> 16 & 255) / 255.0F;
		float secondBlue = (float) (secondColor >> 8 & 255) / 255.0F;
		float secondGreen = (float) (secondColor & 255) / 255.0F;
		GL11.glDisable(GL11.GL_TEXTURE_2D);
		GL11.glEnable(GL11.GL_BLEND);
		GL11.glDisable(GL11.GL_ALPHA_TEST);
		OpenGlHelper.glBlendFunc(770, 771, 1, 0);
		GL11.glShadeModel(GL11.GL_SMOOTH);
		Tessellator tessellator = Tessellator.instance;
		tessellator.startDrawingQuads();
		tessellator.setColorRGBA_F(firstRed, firstBlue, firstGreen, firstAlpha);
		tessellator.addVertex((double) width, (double) posY, (double) 0);
		tessellator.addVertex((double) posX, (double) posY, (double) 0);
		tessellator.setColorRGBA_F(secondRed, secondBlue, secondGreen, secondAlpha);
		tessellator.addVertex((double) posX, (double) height, (double) 0);
		tessellator.addVertex((double) width, (double) height, (double) 0);
		tessellator.draw();
		GL11.glShadeModel(GL11.GL_FLAT);
		GL11.glDisable(GL11.GL_BLEND);
		GL11.glEnable(GL11.GL_ALPHA_TEST);
		GL11.glEnable(GL11.GL_TEXTURE_2D);
	}

	public static void renderLivingEntity(int argX, int argY, int scale, EntityLivingBase par5EntityLivingBase) {
		GL11.glEnable(GL11.GL_DEPTH_TEST);
		GL11.glEnable(GL11.GL_COLOR_MATERIAL);
		GL11.glPushMatrix();
		GL11.glTranslatef((float) argX, (float) argY, 50.0F);
		GL11.glScalef((float) (-scale), (float) scale, (float) scale);
		GL11.glRotatef(180.0F, 0.0F, 0.0F, 1.0F);
		float f2 = par5EntityLivingBase.renderYawOffset;
		float f3 = par5EntityLivingBase.rotationYaw;
		float f4 = par5EntityLivingBase.rotationPitch;
		float f5 = par5EntityLivingBase.prevRotationYawHead;
		float f6 = par5EntityLivingBase.rotationYawHead;
		GL11.glRotatef(135.0F, 0.0F, 1.0F, 0.0F);
		RenderHelper.enableStandardItemLighting();
		GL11.glRotatef(-135.0F, 0.0F, 1.0F, 0.0F);
        GL11.glRotatef(1.0f, 1.0F, 0.0F, 0.0F);
		par5EntityLivingBase.renderYawOffset = 0.0F;
		par5EntityLivingBase.rotationYaw = 0.0F;
		par5EntityLivingBase.rotationPitch = 0.0F;
		par5EntityLivingBase.rotationYawHead = par5EntityLivingBase.rotationYaw;
		par5EntityLivingBase.prevRotationYawHead = par5EntityLivingBase.rotationYaw;
		GL11.glTranslatef(0.0F, par5EntityLivingBase.yOffset, 0.0F);
		RenderManager.instance.playerViewY = 180.0F;
		RenderManager.instance.renderEntityWithPosYaw(par5EntityLivingBase, 0.0D, 0.0D, 0.0D, 0.0F, 1.0F);
		par5EntityLivingBase.renderYawOffset = f2;
		par5EntityLivingBase.rotationYaw = f3;
		par5EntityLivingBase.rotationPitch = f4;
		par5EntityLivingBase.prevRotationYawHead = f5;
		par5EntityLivingBase.rotationYawHead = f6;
		GL11.glPopMatrix();
		RenderHelper.disableStandardItemLighting();
		GL11.glDisable(GL12.GL_RESCALE_NORMAL);
		OpenGlHelper.setActiveTexture(OpenGlHelper.lightmapTexUnit);
		GL11.glDisable(GL11.GL_TEXTURE_2D);
		OpenGlHelper.setActiveTexture(OpenGlHelper.defaultTexUnit);
	}
}
