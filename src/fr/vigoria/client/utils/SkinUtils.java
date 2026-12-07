package fr.vigoria.client.utils;

import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.client.renderer.IImageBuffer;
import net.minecraft.client.renderer.ImageBufferDownload;
import net.minecraft.client.renderer.ThreadDownloadImageData;
import net.minecraft.client.renderer.texture.ITextureObject;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.util.ResourceLocation;
import org.apache.commons.io.FilenameUtils;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;

public class SkinUtils {

    public static void downloadSkin(final AbstractClientPlayer player) {
        String username = player.getNameClear();
        if (username != null && !username.isEmpty()) {
            String skinUrl = "https://vigoria.fr/api/skin-api/skins/" + username;
            String mptHash = FilenameUtils.getBaseName(skinUrl);
            final ResourceLocation resourceSkin = new ResourceLocation("skins/" + mptHash);
            TextureManager textureManager = Utils.minecraft.getTextureManager();
            ITextureObject tex = textureManager.getTexture(resourceSkin);
            if (tex != null && tex instanceof ThreadDownloadImageData) {
                ThreadDownloadImageData thePlayer = (ThreadDownloadImageData) tex;
                if (thePlayer.imageFound != null) {
                    if (thePlayer.imageFound.booleanValue()) {
                        player.setLocationSkin(resourceSkin);
                    }
                    return;
                }
            }
            IImageBuffer iib = new IImageBuffer() {
                public ImageBufferDownload ibd = new ImageBufferDownload();

                public BufferedImage parseUserSkin(BufferedImage var1) {
                    return ibd.parseUserSkin(var1);
                }

                public void func_152634_a() {
                    player.setLocationSkin(resourceSkin);
                }
            };
            ThreadDownloadImageData textureSkin = new ThreadDownloadImageData((File) null, skinUrl, (ResourceLocation) null, iib);

            textureSkin.pipeline = true;
            textureManager.loadTexture(resourceSkin, textureSkin);
        }
    }

    public static void downloadHead(final AbstractClientPlayer player) {
        String username = player.getNameClear();
        if (username != null && !username.isEmpty()) {
            String headUrl = "https://vigoria.fr/api/skin-api/avatars/face/" + username;
            String mptHash = FilenameUtils.getBaseName(headUrl);
            final ResourceLocation resourceHead = new ResourceLocation("heads/" + mptHash);
            TextureManager textureManager = Utils.minecraft.getTextureManager();
            ITextureObject tex = textureManager.getTexture(resourceHead);

            if (tex != null && tex instanceof ThreadDownloadImageData)
            {
                ThreadDownloadImageData thePlayer = (ThreadDownloadImageData)tex;

                if (thePlayer.imageFound != null)
                {
                    if (thePlayer.imageFound.booleanValue())
                    {
                        player.setLocationHead(resourceHead);
                    }
                    return;
                }
            }

            IImageBuffer iib = new IImageBuffer()
            {
                public ImageBufferDownload ibd = new ImageBufferDownload();
                public BufferedImage parseUserSkin(BufferedImage var1)
                {
                    return parseHead(var1);
                }
                public void func_152634_a()
                {
                    player.setLocationHead(resourceHead);
                }
            };
            ThreadDownloadImageData textureHead = new ThreadDownloadImageData((File)null, headUrl, (ResourceLocation)null, iib);
            textureHead.pipeline = true;
            textureManager.loadTexture(resourceHead, textureHead);
        }
    }

    public static BufferedImage parseHead(BufferedImage img) {
        int imageWidth = 64;
        int imageHeight = 64;
        int srcWidth = img.getWidth();

        for (int srcHeight = img.getHeight(); imageWidth < srcWidth || imageHeight < srcHeight; imageHeight *= 2) {
            imageWidth *= 2;
        }

        BufferedImage imgNew = new BufferedImage(imageWidth, imageHeight, 2);
        Graphics g = imgNew.getGraphics();
        g.drawImage(img, 0, 0, null);
        g.dispose();
        return imgNew;
    }


}